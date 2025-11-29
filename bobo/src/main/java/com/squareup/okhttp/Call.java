package com.squareup.okhttp;

import com.liulishuo.okdownload.core.Util;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.internal.NamedRunnable;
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

    Call(OkHttpClient okHttpClient, Dispatcher dispatcher2, Request request2) {
        this.client = okHttpClient;
        this.dispatcher = dispatcher2;
        this.request = request2;
    }

    public Response execute() throws IOException {
        synchronized (this) {
            if (!this.executed) {
                this.executed = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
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
            if (!this.executed) {
                this.executed = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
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

    /* access modifiers changed from: package-private */
    public final class AsyncCall extends NamedRunnable {
        private final Callback responseCallback;

        private AsyncCall(Callback callback) {
            super("OkHttp %s", Call.this.request.urlString());
            this.responseCallback = callback;
        }

        /* access modifiers changed from: package-private */
        public String host() {
            return Call.this.request.url().getHost();
        }

        /* access modifiers changed from: package-private */
        public Request request() {
            return Call.this.request;
        }

        /* access modifiers changed from: package-private */
        public Object tag() {
            return Call.this.request.tag();
        }

        /* access modifiers changed from: package-private */
        public Call get() {
            return Call.this;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0037 A[SYNTHETIC, Splitter:B:12:0x0037] */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x004c  */
        @Override // com.squareup.okhttp.internal.NamedRunnable
        public void execute() {
            IOException e;
            boolean z = true;
            try {
                Response response = Call.this.getResponse();
                if (Call.this.canceled) {
                    try {
                        this.responseCallback.onFailure(Call.this.request, new IOException("Canceled"));
                    } catch (IOException e2) {
                        e = e2;
                        if (z) {
                        }
                    }
                } else {
                    Call.this.engine.releaseConnection();
                    this.responseCallback.onResponse(response);
                }
            } catch (IOException e3) {
                e = e3;
                z = false;
                if (z) {
                    try {
                        this.responseCallback.onFailure(Call.this.request, e);
                        Call.this.dispatcher.finished(this);
                    } catch (Throwable th) {
                        Call.this.dispatcher.finished(this);
                        throw th;
                    }
                } else {
                    throw new RuntimeException(e);
                }
            }
            Call.this.dispatcher.finished(this);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006e A[SYNTHETIC, Splitter:B:18:0x006e] */
    private Response getResponse() throws IOException {
        RetryableSink retryableSink;
        RequestBody body = this.request.body();
        if (body != null) {
            Request.Builder newBuilder = this.request.newBuilder();
            MediaType contentType = body.contentType();
            if (contentType != null) {
                newBuilder.header("Content-Type", contentType.toString());
            }
            long contentLength = body.contentLength();
            if (contentLength != -1) {
                newBuilder.header("Content-Length", Long.toString(contentLength));
                newBuilder.removeHeader(Util.TRANSFER_ENCODING);
            } else {
                newBuilder.header(Util.TRANSFER_ENCODING, Util.VALUE_CHUNKED);
                newBuilder.removeHeader("Content-Length");
            }
            this.request = newBuilder.build();
        } else if (HttpMethod.hasRequestBody(this.request.method())) {
            retryableSink = com.squareup.okhttp.internal.Util.emptySink();
            this.engine = new HttpEngine(this.client, this.request, false, null, null, retryableSink, null);
            while (!this.canceled) {
                try {
                    this.engine.sendRequest();
                    if (this.request.body() != null) {
                        this.request.body().writeTo(this.engine.getBufferedRequestBody());
                    }
                    this.engine.readResponse();
                    Response response = this.engine.getResponse();
                    Request followUpRequest = this.engine.followUpRequest();
                    if (followUpRequest == null) {
                        this.engine.releaseConnection();
                        return response.newBuilder().body(new RealResponseBody(response, this.engine.getResponseBody())).build();
                    }
                    if (this.engine.getResponse().isRedirect()) {
                        int i = this.redirectionCount + 1;
                        this.redirectionCount = i;
                        if (i > 20) {
                            throw new ProtocolException("Too many redirects: " + this.redirectionCount);
                        }
                    }
                    if (!this.engine.sameConnection(followUpRequest.url())) {
                        this.engine.releaseConnection();
                    }
                    Connection close = this.engine.close();
                    this.request = followUpRequest;
                    this.engine = new HttpEngine(this.client, this.request, false, close, null, null, response);
                } catch (IOException e) {
                    HttpEngine recover = this.engine.recover(e, null);
                    if (recover != null) {
                        this.engine = recover;
                    } else {
                        throw e;
                    }
                }
            }
            return null;
        }
        retryableSink = null;
        this.engine = new HttpEngine(this.client, this.request, false, null, null, retryableSink, null);
        while (!this.canceled) {
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static class RealResponseBody extends ResponseBody {
        private final Response response;
        private final BufferedSource source;

        RealResponseBody(Response response2, BufferedSource bufferedSource) {
            this.response = response2;
            this.source = bufferedSource;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public MediaType contentType() {
            String header = this.response.header("Content-Type");
            if (header != null) {
                return MediaType.parse(header);
            }
            return null;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public long contentLength() {
            return OkHeaders.contentLength(this.response);
        }

        @Override // com.squareup.okhttp.ResponseBody
        public BufferedSource source() {
            return this.source;
        }
    }
}
