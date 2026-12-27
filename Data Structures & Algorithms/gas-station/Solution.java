class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int total = 0;
        int currTank = 0;
        int start = 0;
       
        for (int i = 0; i < gas.length; i++){
            int current =   gas[i] - cost[i];
            total += current;
            currTank += current;
            if (currTank < 0) {
              start = i+1;
              currTank = 0;
              
            }
            
        }
        
        return total >=0?start : -1;
    }
 
}
