class Job {
    int deadline;
    int profit;
    
    Job(int deadline, int profit) {
        this.deadline=deadline;
        this.profit=profit;
    }
}
class Solution {
    public int find(int[] parent, int x) {
        
        if(parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
        
        int n=deadline.length;
        
        Job[] jobs=new Job[n];
        int maxDeadline=0;
        
        for(int i=0;i<n;i++) {
            jobs[i]=new Job(deadline[i], profit[i]);
            maxDeadline=Math.max(maxDeadline, deadline[i]);
        }
        
        Arrays.sort(jobs, (a,b) -> b.profit - a.profit);
        
        int[] parent=new int[maxDeadline+1];
        for(int i=0;i<=maxDeadline;i++) {
            parent[i]=i;
        }
        
        int cntJobs=0, totalProfit=0;
        
        for(Job job : jobs) {
            int availableSlot = find(parent, job.deadline);
            
            if(availableSlot > 0) {
                cntJobs++;
                totalProfit+=job.profit;
                
                parent[availableSlot] = find(parent, availableSlot - 1);
            }
        }
        
        ArrayList<Integer> result=new ArrayList<>();
        result.add(cntJobs);
        result.add(totalProfit);
        return result;
    }
}
