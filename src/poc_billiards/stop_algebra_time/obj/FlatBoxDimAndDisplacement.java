package poc_billiards.stop_algebra_time.obj;

import java.util.ArrayList;
import java.util.HashSet;

import UtilityFunctions.UtilityFunctions;
import poc_billiards.stop_algebra_time.chineseRemainderTheorem.CRTTuple;
import poc_billiards.stop_algebra_time.chineseRemainderTheorem.ChineseRemainderTheoremSolverBigInt;

public class FlatBoxDimAndDisplacement {

	
	public static void main(String args[]) {
		
		System.out.println(getDistFrombottomLeftToTopLeftSlow(3, 2));
		
		System.out.println(getDistFrombottomLeftToTopLeftSlow(5, 6));
		
	}
	
	//TODO: make these private later 
	//Location of edge of strip along the trail from bottom left.
	
	private int LocationOfEdgeOfStrip;

	private int dimH;
	private int dimW;
	
	private int bottomLeftToTopLeft;
	private HashSet<Integer> cornerLocationsBottom;
	private HashSet<Integer> cornerLocationsTop;
	
	public FlatBoxDimAndDisplacement(int H, int W) {
		
		if(UtilityFunctions.getGCD(H, W) > 1 || H % 2 != 1 || W % 2 != 0) {
			System.out.println("ERROR setting FlatBoxDimAndDisplacement  " + H + " , " + W);
			System.exit(1);
		}
		
		this.dimH = H;
		this.dimW = W;

		this.bottomLeftToTopLeft = getDistFrombottomLeftToTopLeftSlow(H, W);
		
		System.out.println("bottom left to top left: " + H + " x " + W + ": " + this.bottomLeftToTopLeft);
		System.out.println();
		
		this.LocationOfEdgeOfStrip = 0;
		
		
	}
	
	public String getDesc() {
		return this.dimH + " x " + this.dimW + " where C = " + this.LocationOfEdgeOfStrip + " and (bottom left to top left = " + this.bottomLeftToTopLeft + ")";
	}

	public int getStripLength() {
		return getTrailLength();
	}
	
	public int getTrailLength() {
		return this.dimH * this.dimW;
	}

	public int getLocationOfEdgeOfStrip() {
		return LocationOfEdgeOfStrip;
	}


	public void setLocationOfEdgeOfStrip(int c) {
		this.LocationOfEdgeOfStrip = c;
		setCornerLocations();
	}
	

	private int getBottomLeftCornerIndex() {
		return  mod(this.getStripLength() - this.LocationOfEdgeOfStrip, this.getStripLength());
	}
	

	//    Go from input: x along the strip starting from top left
	//    to output: y along to strip starting from bottom left
	private int getTopLeftCornerIndex() {
		return mod(getBottomLeftCornerIndex() + this.bottomLeftToTopLeft, this.getStripLength());
	}

	
	public void setCornerLocations() {
		
		cornerLocationsBottom = new HashSet<Integer>();
		cornerLocationsTop = new HashSet<Integer>();
		
		//bottom left corner:
		int bottomLeftCorner = getBottomLeftCornerIndex();
		cornerLocationsBottom.add(bottomLeftCorner);
		
		//top right corner:
		cornerLocationsBottom.add(mod(this.getStripLength()/2 + bottomLeftCorner, this.getStripLength()));

		//top left corner:
		int topLeftCorner =  getTopLeftCornerIndex();
		cornerLocationsTop.add(mod(topLeftCorner, this.getStripLength()));
		
		//bottom right corner:
		cornerLocationsTop.add(mod(this.getStripLength()/2 + topLeftCorner, this.getStripLength()));

	}

	

	//PRE: gcd(W, H) = 1
	// Set in stone for now:
	// x displacement: 2
	// y displacement: 1
	// 2x = 0 (mod 2W)	
	// => x = 0 mod W (w is even)
	// x = H-1 mod 2H
	
	public static int getDistFrombottomLeftToTopLeftSlow(int H, int W) {
		
		if(UtilityFunctions.getGCD(W, H) != 1) {
			System.out.println("ERROR: gcd for getXFrombottomLeftToTopLeftSlow should be 1!");
			
		}
		
		//DONE: solve Chinese Remainder Theorem! (you already have the relevant code!)
		// See: getXFrombottomLeftToTopLeftFast
		
		boolean testArray[][] = new boolean[(int)(2 * H)][(int)(2 * W)];
		
		if(H % 2 != 1 || W % 2 != 0) {
			System.out.println("Error: it should be odd x even 222 dim:" + H + " , " + W);
			System.exit(1);
		}
		
		int ret1 = 0;
		int xCoord = 0;
		int yCoord = 0;
		
		while(true) {
			
			testArray[yCoord][xCoord] = true;
			//System.out.println(xCoord + ", " + yCoord);
			if(xCoord == 0 && yCoord == H - 1) {
				break;
			}
			
			ret1++;
			
			xCoord = (xCoord + 2) % (2*W);
			yCoord = (yCoord + 1) % (2*H);
			
		}
		
		int tmp = 0;
		//Sanity printing:
		/*for(int i=testArray.length - 1; i >= 0; i--) {
			for(int j=0; j<testArray[0].length; j++) {
				if(testArray[i][j]) {
					System.out.print("#");
					tmp++;
				} else {
					System.out.print("_");
				}
			}
			System.out.println();
		}
		System.out.println();
		System.out.println();
		*/
		
		int ret2 = getXFrombottomLeftToTopLeftFast(H, W);
		
		System.out.println("Ret1: " + ret1 + "  vs  ret2: " + ret2);
		
		if(ret1 != ret2) {
			System.out.println("Doh!");
			System.exit(1);
		}
		
		return ret1;
	}
	
	
	//PRE: 1) gcd(W, H) = 1 (make it have a gcd > 1 later)
	//     2) W is even and H is odd.
	public static int getXFrombottomLeftToTopLeftFast(int H, int W) {
		

		if(UtilityFunctions.getGCD(W, H) != 1) {
			System.out.println("ERROR: gcd for getXFrombottomLeftToTopLeftFast should be 1!");
			
		}
		
		if(H % 2 != 1 || W % 2 != 0) {
			System.out.println("ERROR in getXFrombottomLeftToTopLeftFast (H W)");
		}
		ArrayList<CRTTuple> listEq = new ArrayList<CRTTuple>();
		
		//Solution by pen and paper:
		//listEq.add( new CRTTuple(0, W) );
		//listEq.add( new CRTTuple(H-1, 2*H) );
		
		listEq.add( new CRTTuple(0, W) );
		
		//By pen and paper, x = H-1 (mod 2H), but its evenness is already covered by "x = 0 (mod W)",
		// so set it to "x = H-1 (mod H)" (Chinese Remainder theorem requires coprime mods)
		listEq.add( new CRTTuple((H-1), H) );
		
		return ChineseRemainderTheoremSolverBigInt.solve(listEq)[0].intValue();
	}
	

	public static void findSolution(ArrayList <FlatBoxDimAndDisplacement> listOfBoxes) {
		
		findSolutionWhileBuildingCvalues(listOfBoxes, 0);
	}
	
	private static void findSolutionWhileBuildingCvalues(ArrayList <FlatBoxDimAndDisplacement> listOfBoxes, int index) {
		
		FlatBoxDimAndDisplacement cur =  null;
		if(index < listOfBoxes.size()) {
			cur = listOfBoxes.get(index);
		}
		
		//TODO: this code should be there, and it shouldn't matter,
		// but it does!
		
		/*if(index == 0) {
			//c0 = 0 (I believe that c0 could be anything. and the rest of the c values could adjust to it)
			// TODO 
			cur.setLocationOfEdgeOfStrip(0);
			
			findSolutionWhileBuildingCvalues(listOfBoxes, index + 1);
			
		} else if(index < listOfBoxes.size()) {
		 */
		//END TODO this code should be there
		
		if(index <listOfBoxes.size()) {
			int trailLength = cur.getStripLength();
			
			for(int i=0; i<trailLength; i++) {
				cur.setLocationOfEdgeOfStrip(i);
				//System.out.println("i = " + i);
			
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

		//System.out.println("Try 3: " + listOfBoxes.get(1).LocationOfEdgeOfStrip);
		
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

	public static void printNotchOrTabList(HashSet <Integer> notchOrTab, boolean isTop) {
		Object array[] = notchOrTab.toArray();
		String ret = "";
		for(int i=0; i<array.length; i++) {
			if(i < array.length - 1) {
				ret += array[i] + ", ";
			} else {
				ret += array[i] + ".";
			}
		}
		System.out.println(ret);
		System.out.println("Alt:");
		ret = "";
		for(int i=0; i<array.length; i++) {
			int numToUse = -1;
			
			if(isTop) {
				//Top of strip has to have +12 add because if you want them to align vertically with bottom,
				// it needs 12 units to catch up diagonally.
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
	
		
	//Do a hashSet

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
	
	
	public static int getIndexNeighbourTopLeftTrail(FlatBoxDimAndDisplacement box, int startIndex) {
		
		int topLeftIndex = box.getTopLeftCornerIndex();
		
		return mod(0 - (startIndex - topLeftIndex) , box.getStripLength());
		
	}
	

	public static int getIndexNeighbourBottomLeftTrail(FlatBoxDimAndDisplacement box, int startIndex) {
		
		int bottomLeftIndex = box.getBottomLeftCornerIndex();
		
		return mod(0 - (startIndex - bottomLeftIndex) , box.getStripLength());
		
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
				int matchingOnStrip = getIndexNeighbourTopLeftTrail(listOfBoxes.get(j), cur);
				
				topNotches.add(matchingOnStrip);
			}
		}
		
		
		array = bottomTabs.toArray();
		for(int i=0; i<array.length; i++) {
			int cur = (Integer)array[i];
			for(int j=0; j<listOfBoxes.size(); j++) {
				int matchingOnStrip = getIndexNeighbourBottomLeftTrail(listOfBoxes.get(j), cur);
				
				bottomNotches.add(matchingOnStrip);
			}
		}
		//Top strip
				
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

				int matchingOnStrip = getIndexNeighbourTopLeftTrail(listOfBoxes.get(j), cur);

				//TODO: make helper function for this check (1)
				if(mod(cur - listOfBoxes.get(j).getTopLeftCornerIndex(), listOfBoxes.get(j).getStripLength()/2) == 0 ) {
					//Skip the top left and bottom right corners!
				} else {
					topTabs.add(matchingOnStrip);
				}
			}
		}
		
		array = bottomNotches.toArray();
		for(int i=0; i<array.length; i++) {
			
			int cur = (Integer)array[i];
			for(int j=0; j<listOfBoxes.size(); j++) {

				int matchingOnStrip = getIndexNeighbourBottomLeftTrail(listOfBoxes.get(j), cur);
				
				//TODO: make helper function for this check (2)
				if(mod(cur - listOfBoxes.get(j).getBottomLeftCornerIndex(), listOfBoxes.get(j).getStripLength()/2) == 0 ) {
					
					//Skip the bottom left and top right corners!
				} else {
					bottomTabs.add(matchingOnStrip);
				}
			}
		}
		
	}
	
	public static boolean hasNotchAndTabSamePlace(
			HashSet <Integer> topNotches,
			HashSet <Integer> topTabs,
			HashSet <Integer> bottomNotches,
			HashSet <Integer> bottomTabs
		) {
	
		//Top of strip
		Object array[] = topNotches.toArray();
		for(int i=0; i<array.length; i++) {
			if(topTabs.contains(array[i])) {
				return true;
			}
		}
		

		//Bottom of strip
		array = bottomNotches.toArray();
		for(int i=0; i<array.length; i++) {
			if(bottomTabs.contains(array[i])) {
				return true;
			}
		}
		
		return false;
	}
	
	//if count stabilizes, we're good!
	public static int countNotches(HashSet <Integer> topNotches, HashSet <Integer> bottomNotches) {
		
		return topNotches.size() + bottomNotches.size();
	}
	
	public static int mod(int number, int mod) {
		
		int ret = number % mod;
		
		if(ret < 0) {
			return ret + mod;
		} else {
			return ret;
		}
	}
}