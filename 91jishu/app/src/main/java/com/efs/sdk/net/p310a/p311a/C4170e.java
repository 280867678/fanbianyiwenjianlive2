package com.efs.sdk.net.p310a.p311a;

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
public final class C4170e extends FilterOutputStream {

    /* renamed from: b */
    private static final ExecutorService f15418b = Executors.newCachedThreadPool();

    /* renamed from: a */
    private final Future<Void> f15419a;

    /* renamed from: com.efs.sdk.net.a.a.e$a */
    /* loaded from: classes.dex */
    static class CallableC4171a implements Callable<Void> {

        /* renamed from: a */
        private final InputStream f15420a;

        /* renamed from: b */
        private final OutputStream f15421b;

        public CallableC4171a(InputStream inputStream, OutputStream outputStream) {
            this.f15420a = inputStream;
            this.f15421b = outputStream;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(this.f15420a);
            try {
                C4179i.m12449a(gZIPInputStream, this.f15421b, new byte[1024]);
                gZIPInputStream.close();
                this.f15421b.close();
                return null;
            } catch (Throwable th) {
                gZIPInputStream.close();
                this.f15421b.close();
                throw th;
            }
        }
    }

    private C4170e(OutputStream outputStream, Future<Void> future) {
        super(outputStream);
        this.f15419a = future;
    }

    /* renamed from: a */
    public static C4170e m12466a(OutputStream outputStream) {
        PipedInputStream pipedInputStream = new PipedInputStream();
        return new C4170e(new PipedOutputStream(pipedInputStream), f15418b.submit(new CallableC4171a(pipedInputStream, outputStream)));
    }

    /* renamed from: a */
    private static <T> T m12465a(Future<T> future) {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                C4169d.m12467a(cause, IOException.class);
                C4169d.m12467a(cause, Error.class);
                C4169d.m12467a(cause, RuntimeException.class);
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
                m12465a(this.f15419a);
            } catch (IOException unused) {
            }
        }
    }
}
