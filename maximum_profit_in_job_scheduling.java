public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
    int n = startTime.length;
    Job[] jobs = new Job[n];
    for (int i = 0; i < n; i++) {
        jobs[i] = new Job(startTime[i], endTime[i], profit[i]);
    }

    Arrays.sort(jobs, (a, b) -> a.endTime - b.endTime);

    int[] dp = new int[n];
    dp[0] = jobs[0].profit;

    for (int i = 1; i < n; i++) {
        int profitInclude = jobs[i].profit;
        int latestNonConflict = findLatestNonConflict(jobs, i);
        if (latestNonConflict != -1) {
            profitInclude += dp[latestNonConflict];
        }

        dp[i] = Math.max(profitInclude, dp[i - 1]);
    }

    return dp[n - 1];
}

private int findLatestNonConflict(Job[] jobs, int index) {
    int left = 0, right = index - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (jobs[mid].endTime <= jobs[index].startTime) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    return right;
}

class Job {
    int startTime, endTime, profit;

    Job(int start, int end, int p) {
        this.startTime = start;
        this.endTime = end;
        this.profit = p;
    }
}
