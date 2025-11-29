package com.efs.sdk.net.p315a.p316a;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.zip.GZIPInputStream;

/* renamed from: com.efs.sdk.net.a.a.e */
/* loaded from: classes.dex */
public final class C4243e extends FilterOutputStream {

    /* renamed from: b */
    private static final ExecutorService f15591b = Executors.newCachedThreadPool();

    /* renamed from: a */
    private final Future<Void> f15592a;

    /* renamed from: com.efs.sdk.net.a.a.e$a */
    /* loaded from: classes.dex */
    static class CallableC4244a implements Callable<Void> {

        /* renamed from: a */
        private final InputStream f15593a;

        /* renamed from: b */
        private final OutputStream f15594b;

        public CallableC4244a(InputStream inputStream, OutputStream outputStream) {
            this.f15593a = inputStream;
            this.f15594b = outputStream;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(this.f15593a);
            try {
                C4252i.m13360a(gZIPInputStream, this.f15594b, new byte[1024]);
                gZIPInputStream.close();
                this.f15594b.close();
                return null;
            } catch (Throwable th) {
                gZIPInputStream.close();
                this.f15594b.close();
                throw th;
            }
        }
    }

    private C4243e(OutputStream outputStream, Future<Void> future) {
        super(outputStream);
        this.f15592a = future;
    }

    /* renamed from: a */
    public static C4243e m13377a(OutputStream outputStream) {
        PipedInputStream pipedInputStream = new PipedInputStream();
        return new C4243e(new PipedOutputStream(pipedInputStream), f15591b.submit(new CallableC4244a(pipedInputStream, outputStream)));
    }

    /* renamed from: a */
    private static <T> T m13376a(Future<T> future) {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                C4242d.m13378a(cause, IOException.class);
                C4242d.m13378a(cause, Error.class);
                C4242d.m13378a(cause, RuntimeException.class);
                throw new RuntimeException(cause);
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
            try {
            } catch (IOException e) {
                throw e;
            }
        } finally {
            try {
                m13376a(this.f15592a);
            } catch (IOException unused) {
            }
        }
    }
}
