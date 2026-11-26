class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalCost=0, totalGas=0, total=0, start=0;

        for(int i=0;i<gas.length;i++) {

            totalGas+=gas[i];
            totalCost+=cost[i];
            total+= gas[i] - cost[i];

            if(total<0) {
                total=0;
                start=i+1;
            }
        }
        return totalGas < totalCost? -1 : start;
    }
}
