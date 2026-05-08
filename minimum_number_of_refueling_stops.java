public int minRefuelStops(int target, int startFuel, int[][] stations) {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
    int fuel = startFuel;
    int stops = 0;
    int i = 0;

    while (fuel < target) {
        while (i < stations.length && stations[i][0] <= fuel) {
            maxHeap.add(stations[i][1]);
            i++;
        }

        if (maxHeap.isEmpty())
            return -1;

        fuel += maxHeap.poll();
        stops++;
    }

    return stops;
}
