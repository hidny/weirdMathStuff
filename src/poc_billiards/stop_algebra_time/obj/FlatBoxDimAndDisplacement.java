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
	// Location of edge of strip along the trail from bottom left.
	
	private int LocationOfEdgeOfStrip;

	private int dimH;
	private int dimW;
	
	private int bottomLeftToTopLeft;
	public HashSet<Integer> cornerLocationsBottom;
	public HashSet<Integer> cornerLocationsTop;
	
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
		return  mod( - this.LocationOfEdgeOfStrip, this.getStripLength());
	}
	

	//    Go from input: x along the strip starting from top left
	//        to output: y along to strip starting from bottom left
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
	


	public int getIndexNeighbourTopLeftTrail(int startIndex) {
		
		// Alt and equiv equation: mod(2 * topLeftIndex - startIndex , this.getStripLength());
		
		int topLeftIndex = this.getTopLeftCornerIndex();
		
		int distTopLeft = startIndex - topLeftIndex;
		
		return mod(topLeftIndex - distTopLeft, this.getStripLength());
		
	}
	

	public int getIndexNeighbourBottomLeftTrail(int startIndex) {
		
		// Alt and equiv equation: mod(2 * bottomLeftIndex - startIndex , this.getStripLength());
		// It's similar to getIndexNeighbourTopLeftTrail, but I'm not going to bother
		// moving 3 lines of code to make it non-redundant.

		int bottomLeftIndex = this.getBottomLeftCornerIndex();
		
		int distBottomLeft = startIndex - bottomLeftIndex;
		
		return mod(bottomLeftIndex - distBottomLeft, this.getStripLength());
		
	}
	
	public static int mod(int number, int mod) {
		
		int ret = number % mod;
		
		if(ret < 0) {
			return ret + mod;
		} else {
			return ret;
		}
	}
	
	public boolean isIndexOnCorner(int indexFromBottomLeft, boolean isBottomIsStrip) {
		
		if(isBottomIsStrip) {
			return mod(indexFromBottomLeft - this.getBottomLeftCornerIndex(), getStripLength()/2) == 0;

		} else {
			return mod(indexFromBottomLeft - this.getTopLeftCornerIndex(), getStripLength()/2) == 0;
		}
	}
}