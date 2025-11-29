package com.efs.sdk.net.p311a.p312a;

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
public final class C4148e extends FilterOutputStream {

    /* renamed from: b */
    private static final ExecutorService f15406b = Executors.newCachedThreadPool();

    /* renamed from: a */
    private final Future<Void> f15407a;

    /* renamed from: com.efs.sdk.net.a.a.e$a */
    /* loaded from: classes.dex */
    static class CallableC4149a implements Callable<Void> {

        /* renamed from: a */
        private final InputStream f15408a;

        /* renamed from: b */
        private final OutputStream f15409b;

        public CallableC4149a(InputStream inputStream, OutputStream outputStream) {
            this.f15408a = inputStream;
            this.f15409b = outputStream;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(this.f15408a);
            try {
                C4157i.m17997a(gZIPInputStream, this.f15409b, new byte[1024]);
                gZIPInputStream.close();
                this.f15409b.close();
                return null;
            } catch (Throwable th) {
                gZIPInputStream.close();
                this.f15409b.close();
                throw th;
            }
        }
    }

    private C4148e(OutputStream outputStream, Future<Void> future) {
        super(outputStream);
        this.f15407a = future;
    }

    /* renamed from: a */
    public static C4148e m17975a(OutputStream outputStream) {
        PipedInputStream pipedInputStream = new PipedInputStream();
        return new C4148e(new PipedOutputStream(pipedInputStream), f15406b.submit(new CallableC4149a(pipedInputStream, outputStream)));
    }

    /* renamed from: a */
    private static <T> T m17976a(Future<T> future) {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                C4147d.m17974a(cause, IOException.class);
                C4147d.m17974a(cause, Error.class);
                C4147d.m17974a(cause, RuntimeException.class);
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
                m17976a(this.f15407a);
            } catch (IOException unused) {
            }
        }
    }
}
