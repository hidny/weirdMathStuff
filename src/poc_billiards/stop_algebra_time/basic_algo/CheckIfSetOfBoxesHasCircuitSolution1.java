package poc_billiards.stop_algebra_time.basic_algo;

import java.util.ArrayList;
import java.util.HashSet;

import poc_billiards.stop_algebra_time.obj.FlatBoxDimAndDisplacement;

public class CheckIfSetOfBoxesHasCircuitSolution1 {

	public static void findSolution(ArrayList <FlatBoxDimAndDisplacement> listOfBoxes) {
		
		findSolutionWhileBuildingCvalues(listOfBoxes, 0);
	}
	
	private static void findSolutionWhileBuildingCvalues(ArrayList <FlatBoxDimAndDisplacement> listOfBoxes, int index) {
		
		FlatBoxDimAndDisplacement cur =  null;
		if(index < listOfBoxes.size()) {
			cur = listOfBoxes.get(index);
		}
		
		if(index == 0) {
			
			// Set c0 = 0
			// (I believe that c0 could be anything and the rest of the c values could adjust with it, so set it to 0.)
			// I recently tested and confirmed that it's true for area 30!
			// c0=0 gives 16 solutions, while c0=(0 to 29) gives 16 *30 = 480 solutions! (area 30 flat side covering 4 boxes)
			
			cur.setLocationOfEdgeOfStrip(0);
			
			findSolutionWhileBuildingCvalues(listOfBoxes, index + 1);
			
		} else if(index < listOfBoxes.size()) {
		
			int trailLength = cur.getStripLength();
			
			for(int i=0; i<trailLength; i++) {

				cur.setLocationOfEdgeOfStrip(i);
			
				ArrayList <FlatBoxDimAndDisplacement> listOfBoxesSubset = new ArrayList <FlatBoxDimAndDisplacement>();
				
				for(int j=0; j<=index; j++) {
					listOfBoxesSubset.add(listOfBoxes.get(j));
				}
				
				//Check for interim solution here before continuing:
				if(isSolutionWithCValues(listOfBoxesSubset, false)) {
					
					findSolutionWhileBuildingCvalues(listOfBoxes, index + 1);
				}
			}
			
		} else {

			if(isSolutionWithCValues(listOfBoxes, true)) {
				System.out.println("Done Found solution for list size of " + listOfBoxes.size() + "!");
				System.out.println("--------------------");
				
			}
			
		}
		
	}
	
	
	//TODO: return an object containing all the notch and tab info in the future...
	
	private static boolean isSolutionWithCValues(ArrayList <FlatBoxDimAndDisplacement> listOfBoxes, boolean verbose) {

		HashSet <Integer> topNotches = new HashSet <Integer>();
		HashSet <Integer> topTabs = new HashSet <Integer>();
		HashSet <Integer> bottomNotches = new HashSet <Integer>();
		HashSet <Integer> bottomTabs = new HashSet <Integer>();
		
		setNotchesOnCorners(listOfBoxes, topNotches, bottomNotches);

		
		int curCountNotches = countNotches(topNotches, bottomNotches);
		int prevCountNotches = curCountNotches;

		do {

			prevCountNotches = curCountNotches;
			
			addTabsBasedOnNotches(listOfBoxes, topNotches, topTabs, bottomNotches, bottomTabs);
			
			addNotchesBasedOnTabs(listOfBoxes, topNotches, topTabs, bottomNotches, bottomTabs);
			
			if(hasNotchAndTabSamePlace(topNotches, topTabs, bottomNotches, bottomTabs)) {
				return false;
			}
			
			curCountNotches = countNotches(topNotches, bottomNotches);
			
		} while(prevCountNotches < curCountNotches);
		
		
		if(verbose) {
			
			System.out.println("-------------");
			System.out.println("Start of solution:");
			
			for(int i=0; i<listOfBoxes.size(); i++) {
				FlatBoxDimAndDisplacement cur = listOfBoxes.get(i);
				System.out.println(cur.getDesc());
			}
			
			System.out.println("Top Notches:");
			printNotchOrTabList(topNotches, true);
			System.out.println("Top Tabs:");
			printNotchOrTabList(topTabs, true);
			
			System.out.println("Bottom Notches:");
			printNotchOrTabList(bottomNotches, false);
			System.out.println("Bottom tabs:");
			printNotchOrTabList(bottomTabs, false);
			
			System.out.println();
			System.out.println("Trail length: " + listOfBoxes.get(0).getStripLength());
		}
		
		return true;
	}
	

	public static boolean hasNotchAndTabSamePlace(
			HashSet <Integer> topNotches,
			HashSet <Integer> topTabs,
			HashSet <Integer> bottomNotches,
			HashSet <Integer> bottomTabs
		) {
	
		// Top of strip
		Object array[] = topNotches.toArray();
		for(int i=0; i<array.length; i++) {
			if(topTabs.contains(array[i])) {
				return true;
			}
		}
		

		// Bottom of strip
		array = bottomNotches.toArray();
		for(int i=0; i<array.length; i++) {
			if(bottomTabs.contains(array[i])) {
				return true;
			}
		}
		
		return false;
	}
	
	// If the count stabilizes after a whole iteration, we found a solution!  (we're good)
	public static int countNotches(HashSet <Integer> topNotches, HashSet <Integer> bottomNotches) {
		
		return topNotches.size() + bottomNotches.size();
	}
	
	

	public static void printNotchOrTabList(HashSet <Integer> notchOrTab, boolean isTop) {
		Object array[] = notchOrTab.toArray();
		
		sortArray(array);
		
		String ret = "";
		for(int i=0; i<array.length; i++) {
			if(i < array.length - 1) {
				ret += array[i] + ", ";
			} else {
				ret += array[i] + ".";
			}
		}
		System.out.println(ret);
		
		// Printing modified numbers in an attempt to match the solution that the Silverstein bros gave.
		// It has to be scaled up and the number on the top need to be increased
		// because the 'polyominized' strip is thicker than the area 30 solution...

		System.out.println("Alt:");
		ret = "";
		for(int i=0; i<array.length; i++) {
			int numToUse = -1;
			
			if(isTop) {
				// Top of strip has to have a "+12 addition" because if you want them to align vertically with bottom,
				// it needs 12 extra units along the stripe to catch up diagonally.
				numToUse = 15 * Integer.parseInt((String)array[i].toString()) + 12;
			} else {
				numToUse = 15 * Integer.parseInt((String)array[i].toString());
			}
			
			if(i < array.length - 1) {
				ret += numToUse + ", ";
			} else {
				ret += numToUse;
			}
		}
		System.out.println(ret);
		System.out.println();
	}
	
	

	public static void setNotchesOnCorners(ArrayList <FlatBoxDimAndDisplacement> listOfBoxes, HashSet <Integer> topNotches, HashSet <Integer> bottomNotches) {
		
		for(int i=0; i<listOfBoxes.size(); i++) {
			
			FlatBoxDimAndDisplacement cur = listOfBoxes.get(i);
			
			Object array[] = cur.cornerLocationsBottom.toArray();
			
			for(int j=0; j<array.length; j++) {
				bottomNotches.add((Integer)array[j]);
			}
			

			array = cur.cornerLocationsTop.toArray();
			
			for(int j=0; j<array.length; j++) {
				topNotches.add((Integer)array[j]);
			}
		}
		
		
	}

	
	public static void addNotchesBasedOnTabs(
			ArrayList <FlatBoxDimAndDisplacement> listOfBoxes, 
			HashSet <Integer> topNotches,
			HashSet <Integer> topTabs,
			HashSet <Integer> bottomNotches,
			HashSet <Integer> bottomTabs
		) {
		
		Object array[] = topTabs.toArray();
		for(int i=0; i<array.length; i++) {
			
			int cur = (Integer)array[i];
			for(int j=0; j<listOfBoxes.size(); j++) {
				int matchingOnStrip = listOfBoxes.get(j).getIndexNeighbourTopLeftTrail(cur);
				
				topNotches.add(matchingOnStrip);
			}
		}
		
		
		array = bottomTabs.toArray();
		for(int i=0; i<array.length; i++) {
			
			int cur = (Integer)array[i];
			for(int j=0; j<listOfBoxes.size(); j++) {
				int matchingOnStrip = listOfBoxes.get(j).getIndexNeighbourBottomLeftTrail(cur);
				
				bottomNotches.add(matchingOnStrip);
			}
		}
				
	}
	
	
	public static void addTabsBasedOnNotches(
			ArrayList <FlatBoxDimAndDisplacement> listOfBoxes, 
			HashSet <Integer> topNotches,
			HashSet <Integer> topTabs,
			HashSet <Integer> bottomNotches,
			HashSet <Integer> bottomTabs
		) {
		
		Object array[] = topNotches.toArray();
		for(int i=0; i<array.length; i++) {
			
			
			int cur = (Integer)array[i];
			for(int j=0; j<listOfBoxes.size(); j++) {

				int matchingOnStrip = listOfBoxes.get(j).getIndexNeighbourTopLeftTrail(cur);

				if(listOfBoxes.get(j).isIndexOnCorner(cur, false) ) {
					// Skip the top left and bottom right corners!

				} else {
					topTabs.add(matchingOnStrip);
				}
			}
		}
		
		array = bottomNotches.toArray();
		for(int i=0; i<array.length; i++) {
			
			int cur = (Integer)array[i];
			for(int j=0; j<listOfBoxes.size(); j++) {

				int matchingOnStrip = listOfBoxes.get(j).getIndexNeighbourBottomLeftTrail(cur);
				
				if(listOfBoxes.get(j).isIndexOnCorner(cur, true)  ) {
					// Skip the bottom left and top right corners!
					
				} else {
					bottomTabs.add(matchingOnStrip);
				}
			}
		}
		
	}
	
	//TODO: make put this in a util function or something...
	public static void sortArray(Object array[]) {
		
		for(int i=0; i<array.length; i++) {
			
			int curSwap = i;
			int bestVal = (Integer)array[i];
			
			for(int j=i+1; j<array.length; j++) {

				int curVal = (Integer)array[j];
				
				if(curVal < bestVal) {
					bestVal = curVal;
					curSwap = j;
					
				}
				
			}
			
			Object tmp = array[i];
			array[i] = array[curSwap];
			array[curSwap] = tmp;
		}
	}
	
}
