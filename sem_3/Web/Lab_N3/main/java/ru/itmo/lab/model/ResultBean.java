package ru.itmo.lab.model;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ResultBean implements Serializable
{
    private static final long serialVersionUID = 1L;
    private final List<PointResult> history = new CopyOnWriteArrayList<>();

    public ResultBean() {}

    public void addResult( PointResult result )
    {
        if( result != null )
        {
            history.add(0, result);
        }
    }

    public void clear()
    {
        history.clear();
    }

    public List<PointResult> getResults()
    {
        return history;
    }

}
