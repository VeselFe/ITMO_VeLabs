package ru.itmo.lab.model;

import java.io.Serializable;

public class PointResult implements Serializable
{
    private static final long serialVersionUID = 1L;

    private final double x;
    private final double y;
    private final double r;
    private final String creationTime;
    private final boolean success;
    private final long executionTimeNs;

    public PointResult( Point point, boolean success, long executionTimeNs )
    {
        x = point.getX();
        y = point.getY();
        r = point.getR();
        this.success = success;
        this.executionTimeNs = executionTimeNs;
        creationTime = java.time.Instant.now().toString();
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getR() { return r; }
    public String getCreationTime() { return creationTime; }
    public long getExecutionTime() { return executionTimeNs; }
    public boolean isSuccess() { return success; }
}
