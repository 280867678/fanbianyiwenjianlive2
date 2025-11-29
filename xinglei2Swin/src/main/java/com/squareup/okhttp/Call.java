package com.squareup.okhttp;

import com.squareup.okhttp.Request.Builder;
import com.squareup.okhttp.internal.NamedRunnable;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.http.HttpEngine;
import com.squareup.okhttp.internal.http.HttpMethod;
import com.squareup.okhttp.internal.http.OkHeaders;
import com.squareup.okhttp.internal.http.RetryableSink;
import java.io.IOException;
import java.net.ProtocolException;
import okio.BufferedSource;

public final class Call {
    volatile boolean canceled;
    private final OkHttpClient client;
    private final Dispatcher dispatcher;
    HttpEngine engine;
    private boolean executed;
    private int redirectionCount;
    private Request request;

    final class AsyncCall extends NamedRunnable {
        private final Callback responseCallback;

        private AsyncCall(Callback callback) {
            super("OkHttp %s", r3.request.urlString());
            this.responseCallback = callback;
        }

        String host() {
            return Call.this.request.url().getHost();
        }

        Request request() {
            return Call.this.request;
        }

        Object tag() {
            return Call.this.request.tag();
        }

        Call get() {
            return Call.this;
        }

        protected void execute() {
            Throwable e;
            Object obj = 1;
            try {
                Response access$200 = Call.this.getResponse();
                if (Call.this.canceled) {
                    try {
                        this.responseCallback.onFailure(Call.this.request, new IOException("Canceled"));
                    } catch (IOException e2) {
                        e = e2;
                        if (obj != null) {
                            throw new RuntimeException(e);
                        }
                        try {
                            this.responseCallback.onFailure(Call.this.request, e);
                            Call.this.dispatcher.finished(this);
                        } catch (Throwable th) {
                            Call.this.dispatcher.finished(this);
                        }
                    }
                } else {
                    Call.this.engine.releaseConnection();
                    this.responseCallback.onResponse(access$200);
                }
            } catch (Throwable e3) {
                e = e3;
                obj = null;
                if (obj != null) {
                    this.responseCallback.onFailure(Call.this.request, e);
                    Call.this.dispatcher.finished(this);
                }
                throw new RuntimeException(e);
            }
            Call.this.dispatcher.finished(this);
        }
    }

    private static class RealResponseBody extends ResponseBody {
        private final Response response;
        private final BufferedSource source;

        RealResponseBody(Response response, BufferedSource bufferedSource) {
            this.response = response;
            this.source = bufferedSource;
        }

        public MediaType contentType() {
            String header = this.response.header("Content-Type");
            return header != null ? MediaType.parse(header) : null;
        }

        public long contentLength() {
            return OkHeaders.contentLength(this.response);
        }

        public BufferedSource source() {
            return this.source;
        }
    }

    Call(OkHttpClient okHttpClient, Dispatcher dispatcher, Request request) {
        this.client = okHttpClient;
        this.dispatcher = dispatcher;
        this.request = request;
    }

    public Response execute() throws IOException {
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already Executed");
            }
            this.executed = true;
        }
        Response response = getResponse();
        this.engine.releaseConnection();
        if (response != null) {
            return response;
        }
        throw new IOException("Canceled");
    }

    public void enqueue(Callback callback) {
        synchronized (this) {
            if (this.executed) {
                throw new IllegalStateException("Already Executed");
            }
            this.executed = true;
        }
        this.dispatcher.enqueue(new AsyncCall(callback));
    }

    public void cancel() {
        this.canceled = true;
        HttpEngine httpEngine = this.engine;
        if (httpEngine != null) {
            httpEngine.disconnect();
        }
    }

    private Response getResponse() throws IOException {
        RetryableSink emptySink;
        Response response;
        Request followUpRequest;
        int i;
        RequestBody body = this.request.body();
        if (body != null) {
            Builder newBuilder = this.request.newBuilder();
            MediaType contentType = body.contentType();
            if (contentType != null) {
                newBuilder.header("Content-Type", contentType.toString());
            }
            long contentLength = body.contentLength();
            String str = "Content-Length";
            String str2 = "Transfer-Encoding";
            if (contentLength != -1) {
                newBuilder.header(str, Long.toString(contentLength));
                newBuilder.removeHeader(str2);
            } else {
                newBuilder.header(str2, "chunked");
                newBuilder.removeHeader(str);
            }
            this.request = newBuilder.build();
        } else if (HttpMethod.hasRequestBody(this.request.method())) {
            emptySink = Util.emptySink();
            this.engine = new HttpEngine(this.client, this.request, false, null, null, emptySink, null);
            while (!this.canceled) {
                try {
                    this.engine.sendRequest();
                    if (this.request.body() != null) {
                        this.request.body().writeTo(this.engine.getBufferedRequestBody());
                    }
                    this.engine.readResponse();
                    response = this.engine.getResponse();
                    followUpRequest = this.engine.followUpRequest();
                    if (followUpRequest != null) {
                        this.engine.releaseConnection();
                        return response.newBuilder().body(new RealResponseBody(response, this.engine.getResponseBody())).build();
                    }
                    if (this.engine.getResponse().isRedirect()) {
                        i = this.redirectionCount + 1;
                        this.redirectionCount = i;
                        if (i <= 20) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Too many redirects: ");
                            stringBuilder.append(this.redirectionCount);
                            throw new ProtocolException(stringBuilder.toString());
                        }
                    }
                    if (!this.engine.sameConnection(followUpRequest.url())) {
                        this.engine.releaseConnection();
                    }
                    Connection close = this.engine.close();
                    this.request = followUpRequest;
                    this.engine = new HttpEngine(this.client, this.request, false, close, null, null, response);
                } catch (IOException e) {
                    r2 = this.engine.recover(e, null);
                    HttpEngine recover;
                    if (recover != null) {
                        this.engine = recover;
                    } else {
                        throw e;
                    }
                }
            }
            return null;
        }
        emptySink = null;
        this.engine = new HttpEngine(this.client, this.request, false, null, null, emptySink, null);
        while (!this.canceled) {
            this.engine.sendRequest();
            if (this.request.body() != null) {
                this.request.body().writeTo(this.engine.getBufferedRequestBody());
            }
            this.engine.readResponse();
            response = this.engine.getResponse();
            followUpRequest = this.engine.followUpRequest();
            if (followUpRequest != null) {
                if (this.engine.getResponse().isRedirect()) {
                    i = this.redirectionCount + 1;
                    this.redirectionCount = i;
                    if (i <= 20) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Too many redirects: ");
                        stringBuilder2.append(this.redirectionCount);
                        throw new ProtocolException(stringBuilder2.toString());
                    }
                }
                if (this.engine.sameConnection(followUpRequest.url())) {
                    this.engine.releaseConnection();
                }
                Connection close2 = this.engine.close();
                this.request = followUpRequest;
                this.engine = new HttpEngine(this.client, this.request, false, close2, null, null, response);
            } else {
                this.engine.releaseConnection();
                return response.newBuilder().body(new RealResponseBody(response, this.engine.getResponseBody())).build();
            }
        }
        return null;
    }
}
