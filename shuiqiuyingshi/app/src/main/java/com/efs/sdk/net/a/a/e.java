package com.efs.sdk.net.a.a;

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

/* loaded from: classes7.dex */
public final class e extends FilterOutputStream {

    /* renamed from: b  reason: collision with root package name */
    private static final ExecutorService f1286b = Executors.newCachedThreadPool();

    /* renamed from: a  reason: collision with root package name */
    private final Future<Void> f1287a;

    public static e a(OutputStream outputStream) {
        PipedInputStream pipedInputStream = new PipedInputStream();
        return new e(new PipedOutputStream(pipedInputStream), f1286b.submit(new a(pipedInputStream, outputStream)));
    }

    private e(OutputStream outputStream, Future<Void> future) {
        super(outputStream);
        this.f1287a = future;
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
                a(this.f1287a);
            } catch (IOException unused) {
            }
        }
    }

    private static <T> T a(Future<T> future) {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                d.a(cause, IOException.class);
                d.a(cause, Error.class);
                d.a(cause, RuntimeException.class);
                throw new RuntimeException(cause);
            }
        }
    }

    /* loaded from: classes7.dex */
    static class a implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f1288a;

        /* renamed from: b  reason: collision with root package name */
        private final OutputStream f1289b;

        public a(InputStream inputStream, OutputStream outputStream) {
            this.f1288a = inputStream;
            this.f1289b = outputStream;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(this.f1288a);
            try {
                i.a(gZIPInputStream, this.f1289b, new byte[1024]);
                gZIPInputStream.close();
                this.f1289b.close();
                return null;
            } catch (Throwable th) {
                gZIPInputStream.close();
                this.f1289b.close();
                throw th;
            }
        }
    }
}
