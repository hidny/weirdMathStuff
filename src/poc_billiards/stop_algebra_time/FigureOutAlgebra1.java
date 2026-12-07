package poc_billiards.stop_algebra_time;

import java.util.ArrayList;

import poc_billiards.stop_algebra_time.basic_algo.CheckIfSetOfBoxesHasCircuitSolution1;
import poc_billiards.stop_algebra_time.obj.FlatBoxDimAndDisplacement;

public class FigureOutAlgebra1 {

	public static final int NUM_BOX_TARGET = 4;
	
	public static void main(String args[]) {
		
		System.out.println("Start");
		
		// The area 30 flat rectangle will translate into the area 540 (30 * 3^2 * 2) solution provided by Silverstein bros.
		//for(int area=2; area<=30; area++) {
		for(int area=30; area<=30; area++) {
			findSolutions(area);
			
		}

	}
	
	
	public static void findSolutions(int area ) {
		long divs[] = UtilityFunctions.UtilityFunctions.getAllDivisors(area);
		
		
		ArrayList<Long> validEvenDims = new ArrayList<Long>();
		
		for(int k=0; k<divs.length; k++) {
			long quotient = area / divs[k];
			if(divs[k] % 2 == 0 && quotient % 2 == 1) {
				
				if(UtilityFunctions.UtilityFunctions.getGCD(quotient, divs[k]) == 1) {
					
					// TODO: Solve for when gcd(length, width) = 1, and widen the stripe later.
					// For the area 532 solution, the flat flat area is 540, and the gcd 1 area is just 60 (or 30 on one flat side)!
					validEvenDims.add(divs[k]);
				}
			}
		}
		
		if(validEvenDims.size() >= NUM_BOX_TARGET) {
			
			findSolutionsGivenDims(area, validEvenDims);
		}
		
	}
	
	
	public static void findSolutionsGivenDims(int area, ArrayList<Long> validEvenDims) {
		
		if(validEvenDims.size() < NUM_BOX_TARGET) {
			return;
		}
		
		ArrayList<FlatBoxDimAndDisplacement> listValid = new ArrayList<FlatBoxDimAndDisplacement>();
		
		for(int j=0; j<validEvenDims.size(); j++) {
			
			System.out.println(validEvenDims.get(j) + " x " + (area / validEvenDims.get(j)));
			
			listValid.add( new FlatBoxDimAndDisplacement(
					(int)(area / validEvenDims.get(j)), 
					(int)(validEvenDims.get(j).intValue())  )
				);
		}
		
		System.out.println();
		System.out.println();
		
		
		boolean combo[] = new boolean[validEvenDims.size()];
		for(int i=0; i<NUM_BOX_TARGET; i++) {
			combo[i] = true;
		}
		
		int debugCountCombo = 0;
		
		while(combo != null) {
			
			ArrayList<FlatBoxDimAndDisplacement> comboToTry = new ArrayList<FlatBoxDimAndDisplacement>();

			for(int i=0; i<combo.length; i++) {
				if(combo[i]) {
					comboToTry.add(listValid.get(i));
				}
			}
			
			CheckIfSetOfBoxesHasCircuitSolution1.findSolution(comboToTry);
			
			combo = UtilityFunctions.UtilityFunctions.getNextCombination(combo);
			
			debugCountCombo++;
		}
		
		System.out.println("Debug: number of combinations checked for finding nets covering " + NUM_BOX_TARGET
				+ " boxes of area " + area + ": " + debugCountCombo);
		
	}
	
}
