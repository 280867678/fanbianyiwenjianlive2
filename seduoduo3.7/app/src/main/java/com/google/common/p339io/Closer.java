package com.google.common.p339io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;
import java.util.logging.Logger;

@Beta
@GwtIncompatible
/* renamed from: com.google.common.io.Closer */
/* loaded from: classes2.dex */
public final class Closer implements Closeable {

    /* renamed from: a */
    public static final Suppressor f26002a;
    @VisibleForTesting

    /* renamed from: b */
    public final Suppressor f26003b;

    /* renamed from: c */
    public final Deque<Closeable> f26004c = new ArrayDeque(4);

    /* renamed from: d */
    public Throwable f26005d;

    @VisibleForTesting
    /* renamed from: com.google.common.io.Closer$LoggingSuppressor */
    /* loaded from: classes2.dex */
    static final class LoggingSuppressor implements Suppressor {

        /* renamed from: a */
        public static final LoggingSuppressor f26006a = new LoggingSuppressor();

        @Override // com.google.common.p339io.Closer.Suppressor
        /* renamed from: a */
        public void mo17268a(Closeable closeable, Throwable th, Throwable th2) {
            Logger logger = Closeables.f26001a;
            Level level = Level.WARNING;
            logger.log(level, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    @VisibleForTesting
    /* renamed from: com.google.common.io.Closer$SuppressingSuppressor */
    /* loaded from: classes2.dex */
    static final class SuppressingSuppressor implements Suppressor {

        /* renamed from: a */
        public static final SuppressingSuppressor f26007a = new SuppressingSuppressor();

        /* renamed from: b */
        public static final Method f26008b = m17270a();

        /* renamed from: a */
        public static Method m17270a() {
            try {
                return Throwable.class.getMethod("addSuppressed", Throwable.class);
            } catch (Throwable unused) {
                return null;
            }
        }

        /* renamed from: b */
        public static boolean m17269b() {
            return f26008b != null;
        }

        @Override // com.google.common.p339io.Closer.Suppressor
        /* renamed from: a */
        public void mo17268a(Closeable closeable, Throwable th, Throwable th2) {
            if (th != th2) {
                try {
                    f26008b.invoke(th, th2);
                } catch (Throwable unused) {
                    LoggingSuppressor.f26006a.mo17268a(closeable, th, th2);
                }
            }
        }
    }

    @VisibleForTesting
    /* renamed from: com.google.common.io.Closer$Suppressor */
    /* loaded from: classes2.dex */
    interface Suppressor {
        /* renamed from: a */
        void mo17268a(Closeable closeable, Throwable th, Throwable th2);
    }

    static {
        f26002a = SuppressingSuppressor.m17269b() ? SuppressingSuppressor.f26007a : LoggingSuppressor.f26006a;
    }

    @VisibleForTesting
    public Closer(Suppressor suppressor) {
        Preconditions.m19035a(suppressor);
        this.f26003b = suppressor;
    }

    /* renamed from: a */
    public static Closer m17273a() {
        return new Closer(f26002a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th = this.f26005d;
        while (!this.f26004c.isEmpty()) {
            Closeable removeFirst = this.f26004c.removeFirst();
            try {
                removeFirst.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.f26003b.mo17268a(removeFirst, th, th2);
                }
            }
        }
        if (this.f26005d == null && th != null) {
            Throwables.m18948b(th, IOException.class);
            throw new AssertionError(th);
        }
    }

    /* renamed from: a */
    public <C extends Closeable> C m17272a(C c) {
        if (c != null) {
            this.f26004c.addFirst(c);
        }
        return c;
    }

    /* renamed from: a */
    public RuntimeException m17271a(Throwable th) throws IOException {
        Preconditions.m19035a(th);
        this.f26005d = th;
        Throwables.m18948b(th, IOException.class);
        throw new RuntimeException(th);
    }
}
