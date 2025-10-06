package API.Codando.springboot.dto;

public class StatisticsResponse {
    private double sum;
    private double avg;
    private double max;
    private double min;
    private long count;

    public StatisticsResponse(double sum, double avg, double max, double min, long count) {
        this.sum = sum;
        this.avg = avg;
        this.max = max;
        this.min = min;
        this.count = count;
    }


}