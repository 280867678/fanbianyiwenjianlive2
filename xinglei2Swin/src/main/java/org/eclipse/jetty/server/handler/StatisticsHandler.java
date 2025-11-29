package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.continuation.Continuation;
import org.eclipse.jetty.continuation.ContinuationListener;
import org.eclipse.jetty.server.AsyncContinuation;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.statistic.CounterStatistic;
import org.eclipse.jetty.util.statistic.SampleStatistic;

public class StatisticsHandler extends HandlerWrapper {
    private final CounterStatistic _dispatchedStats = new CounterStatistic();
    private final SampleStatistic _dispatchedTimeStats = new SampleStatistic();
    private final AtomicInteger _expires = new AtomicInteger();
    private final ContinuationListener _onCompletion = new ContinuationListener() {
        public void onComplete(Continuation continuation) {
            Request baseRequest = ((AsyncContinuation) continuation).getBaseRequest();
            long currentTimeMillis = System.currentTimeMillis() - baseRequest.getTimeStamp();
            StatisticsHandler.this._requestStats.decrement();
            StatisticsHandler.this._requestTimeStats.set(currentTimeMillis);
            StatisticsHandler.this.updateResponse(baseRequest);
            if (continuation.isResumed() == null) {
                StatisticsHandler.this._suspendStats.decrement();
            }
        }

        public void onTimeout(Continuation continuation) {
            StatisticsHandler.this._expires.incrementAndGet();
        }
    };
    private final CounterStatistic _requestStats = new CounterStatistic();
    private final SampleStatistic _requestTimeStats = new SampleStatistic();
    private final AtomicInteger _responses1xx = new AtomicInteger();
    private final AtomicInteger _responses2xx = new AtomicInteger();
    private final AtomicInteger _responses3xx = new AtomicInteger();
    private final AtomicInteger _responses4xx = new AtomicInteger();
    private final AtomicInteger _responses5xx = new AtomicInteger();
    private final AtomicLong _responsesTotalBytes = new AtomicLong();
    private final AtomicInteger _resumes = new AtomicInteger();
    private final AtomicLong _statsStartedAt = new AtomicLong();
    private final CounterStatistic _suspendStats = new CounterStatistic();

    public void statsReset() {
        this._statsStartedAt.set(System.currentTimeMillis());
        this._requestStats.reset();
        this._requestTimeStats.reset();
        this._dispatchedStats.reset();
        this._dispatchedTimeStats.reset();
        this._suspendStats.reset();
        this._resumes.set(0);
        this._expires.set(0);
        this._responses1xx.set(0);
        this._responses2xx.set(0);
        this._responses3xx.set(0);
        this._responses4xx.set(0);
        this._responses5xx.set(0);
        this._responsesTotalBytes.set(0);
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        long timeStamp;
        this._dispatchedStats.increment();
        AsyncContinuation asyncContinuation = request.getAsyncContinuation();
        if (asyncContinuation.isInitial()) {
            this._requestStats.increment();
            timeStamp = request.getTimeStamp();
        } else {
            timeStamp = System.currentTimeMillis();
            this._suspendStats.decrement();
            if (asyncContinuation.isResumed()) {
                this._resumes.incrementAndGet();
            }
        }
        try {
            super.handle(str, request, httpServletRequest, httpServletResponse);
            httpServletRequest = System.currentTimeMillis() - timeStamp;
            this._dispatchedStats.decrement();
            this._dispatchedTimeStats.set(httpServletRequest);
            if (asyncContinuation.isSuspended() != null) {
                if (asyncContinuation.isInitial() != null) {
                    asyncContinuation.addContinuationListener(this._onCompletion);
                }
                this._suspendStats.increment();
            } else if (asyncContinuation.isInitial() != null) {
                this._requestStats.decrement();
                this._requestTimeStats.set(httpServletRequest);
                updateResponse(request);
            }
        } catch (Throwable th) {
            httpServletRequest = System.currentTimeMillis() - timeStamp;
            this._dispatchedStats.decrement();
            this._dispatchedTimeStats.set(httpServletRequest);
            if (asyncContinuation.isSuspended()) {
                if (asyncContinuation.isInitial() != null) {
                    asyncContinuation.addContinuationListener(this._onCompletion);
                }
                this._suspendStats.increment();
            } else if (asyncContinuation.isInitial()) {
                this._requestStats.decrement();
                this._requestTimeStats.set(httpServletRequest);
                updateResponse(request);
            }
        }
    }

    private void updateResponse(Request request) {
        request = request.getResponse();
        int status = request.getStatus() / 100;
        if (status == 1) {
            this._responses1xx.incrementAndGet();
        } else if (status == 2) {
            this._responses2xx.incrementAndGet();
        } else if (status == 3) {
            this._responses3xx.incrementAndGet();
        } else if (status == 4) {
            this._responses4xx.incrementAndGet();
        } else if (status == 5) {
            this._responses5xx.incrementAndGet();
        }
        this._responsesTotalBytes.addAndGet(request.getContentCount());
    }

    protected void doStart() throws Exception {
        super.doStart();
        statsReset();
    }

    public int getRequests() {
        return (int) this._requestStats.getTotal();
    }

    public int getRequestsActive() {
        return (int) this._requestStats.getCurrent();
    }

    public int getRequestsActiveMax() {
        return (int) this._requestStats.getMax();
    }

    public long getRequestTimeMax() {
        return this._requestTimeStats.getMax();
    }

    public long getRequestTimeTotal() {
        return this._requestTimeStats.getTotal();
    }

    public double getRequestTimeMean() {
        return this._requestTimeStats.getMean();
    }

    public double getRequestTimeStdDev() {
        return this._requestTimeStats.getStdDev();
    }

    public int getDispatched() {
        return (int) this._dispatchedStats.getTotal();
    }

    public int getDispatchedActive() {
        return (int) this._dispatchedStats.getCurrent();
    }

    public int getDispatchedActiveMax() {
        return (int) this._dispatchedStats.getMax();
    }

    public long getDispatchedTimeMax() {
        return this._dispatchedTimeStats.getMax();
    }

    public long getDispatchedTimeTotal() {
        return this._dispatchedTimeStats.getTotal();
    }

    public double getDispatchedTimeMean() {
        return this._dispatchedTimeStats.getMean();
    }

    public double getDispatchedTimeStdDev() {
        return this._dispatchedTimeStats.getStdDev();
    }

    public int getSuspends() {
        return (int) this._suspendStats.getTotal();
    }

    public int getSuspendsActive() {
        return (int) this._suspendStats.getCurrent();
    }

    public int getSuspendsActiveMax() {
        return (int) this._suspendStats.getMax();
    }

    public int getResumes() {
        return this._resumes.get();
    }

    public int getExpires() {
        return this._expires.get();
    }

    public int getResponses1xx() {
        return this._responses1xx.get();
    }

    public int getResponses2xx() {
        return this._responses2xx.get();
    }

    public int getResponses3xx() {
        return this._responses3xx.get();
    }

    public int getResponses4xx() {
        return this._responses4xx.get();
    }

    public int getResponses5xx() {
        return this._responses5xx.get();
    }

    public long getStatsOnMs() {
        return System.currentTimeMillis() - this._statsStartedAt.get();
    }

    public long getResponsesBytesTotal() {
        return this._responsesTotalBytes.get();
    }

    public String toStatsHTML() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<h1>Statistics:</h1>\n");
        stringBuilder.append("Statistics gathering started ");
        stringBuilder.append(getStatsOnMs());
        stringBuilder.append("ms ago");
        String str = "<br />\n";
        stringBuilder.append(str);
        stringBuilder.append("<h2>Requests:</h2>\n");
        stringBuilder.append("Total requests: ");
        stringBuilder.append(getRequests());
        stringBuilder.append(str);
        stringBuilder.append("Active requests: ");
        stringBuilder.append(getRequestsActive());
        stringBuilder.append(str);
        stringBuilder.append("Max active requests: ");
        stringBuilder.append(getRequestsActiveMax());
        stringBuilder.append(str);
        stringBuilder.append("Total requests time: ");
        stringBuilder.append(getRequestTimeTotal());
        stringBuilder.append(str);
        stringBuilder.append("Mean request time: ");
        stringBuilder.append(getRequestTimeMean());
        stringBuilder.append(str);
        stringBuilder.append("Max request time: ");
        stringBuilder.append(getRequestTimeMax());
        stringBuilder.append(str);
        stringBuilder.append("Request time standard deviation: ");
        stringBuilder.append(getRequestTimeStdDev());
        stringBuilder.append(str);
        stringBuilder.append("<h2>Dispatches:</h2>\n");
        stringBuilder.append("Total dispatched: ");
        stringBuilder.append(getDispatched());
        stringBuilder.append(str);
        stringBuilder.append("Active dispatched: ");
        stringBuilder.append(getDispatchedActive());
        stringBuilder.append(str);
        stringBuilder.append("Max active dispatched: ");
        stringBuilder.append(getDispatchedActiveMax());
        stringBuilder.append(str);
        stringBuilder.append("Total dispatched time: ");
        stringBuilder.append(getDispatchedTimeTotal());
        stringBuilder.append(str);
        stringBuilder.append("Mean dispatched time: ");
        stringBuilder.append(getDispatchedTimeMean());
        stringBuilder.append(str);
        stringBuilder.append("Max dispatched time: ");
        stringBuilder.append(getDispatchedTimeMax());
        stringBuilder.append(str);
        stringBuilder.append("Dispatched time standard deviation: ");
        stringBuilder.append(getDispatchedTimeStdDev());
        stringBuilder.append(str);
        stringBuilder.append("Total requests suspended: ");
        stringBuilder.append(getSuspends());
        stringBuilder.append(str);
        stringBuilder.append("Total requests expired: ");
        stringBuilder.append(getExpires());
        stringBuilder.append(str);
        stringBuilder.append("Total requests resumed: ");
        stringBuilder.append(getResumes());
        stringBuilder.append(str);
        stringBuilder.append("<h2>Responses:</h2>\n");
        stringBuilder.append("1xx responses: ");
        stringBuilder.append(getResponses1xx());
        stringBuilder.append(str);
        stringBuilder.append("2xx responses: ");
        stringBuilder.append(getResponses2xx());
        stringBuilder.append(str);
        stringBuilder.append("3xx responses: ");
        stringBuilder.append(getResponses3xx());
        stringBuilder.append(str);
        stringBuilder.append("4xx responses: ");
        stringBuilder.append(getResponses4xx());
        stringBuilder.append(str);
        stringBuilder.append("5xx responses: ");
        stringBuilder.append(getResponses5xx());
        stringBuilder.append(str);
        stringBuilder.append("Bytes sent total: ");
        stringBuilder.append(getResponsesBytesTotal());
        stringBuilder.append(str);
        return stringBuilder.toString();
    }
}
