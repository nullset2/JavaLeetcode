Given a 2d grid of nonnegative integers. 0+s represent water and positive integers represent land. Connected positive integers represents an island. The peak is the highest integer value on the island.

Find the average peak height across all the islands.


0 0 0
0 1 0
0 0 0
Avg Peak Height: 1

0 3 1 0
0 1 0 0
Avg Peak Height: 3

1 4 0 0 0
0 0 0 0 1
1 2 1 1 1
2 0 1 3 1
1 0 0 0 0
Avg Peak Height: 3.5

- can fit in memory
- N => size of grid (arbitrary)

n * m matrix => not 0? look uplr, not diagonal

N
M => constants for bounds

public double findAveragePeakHeight(long[][] input){
    long max = Long.MIN_VALUE;
    List<Long> peaks = new ArrayList<>();
    for(int i = 0; i < input[0].length; i++){
        for(int j = 0; j < input[i][0].length; j++){
            if(input[i][j] > 0)
                peaks.add(explore(input, i, j, max));
        }
    }
    
    return peaks.stream().collect(Collectors.toSum()).map(sum -> return sum / peaks.length());
}

public long explore(long[][] input, int i, int j, long maxSoFar){

    if(input[i][j] > maxSoFar && input[i][j] > 0)
        maxSoFar = input[i][j];
        
    //look left
    if(input[i][j-1] > 0 && j-1 > 0){
       return explore(input, i, j-1, maxSoFar);
    } else if (input[i-1][j] > 0 && i-1 > 0){
       return explore(input, i-1, j, maxSoFar)
    } else if (input[i][j+1] > 0 && j+1 < M ){
       return explore(input, i, j+1, maxSoFar);
    } else if (input[i+1][j] > 0 && i+1 < N){
       return explore(input, i+1, j, maxSoFar);
    }
    
    return maxSoFar;
    
}
