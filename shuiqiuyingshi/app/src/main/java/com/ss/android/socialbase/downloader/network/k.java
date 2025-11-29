package com.ss.android.socialbase.downloader.network;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: NetTrafficManager.java */
/* loaded from: classes6.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4868a = "k";

    /* renamed from: b  reason: collision with root package name */
    private final d f4869b;
    private volatile boolean c;
    private final AtomicReference<l> d;
    private AtomicReference<l> e;
    private final ArrayList<b> f;
    private int g;

    /* compiled from: NetTrafficManager.java */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final k f4871a = new k(null);
    }

    /* compiled from: NetTrafficManager.java */
    /* loaded from: classes6.dex */
    public interface b {
        void a(l lVar);
    }

    /* synthetic */ k(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static k a() {
        return a.f4871a;
    }

    private k() {
        this.f4869b = new d(0.05d);
        this.c = false;
        this.d = new AtomicReference<>(l.UNKNOWN);
        this.f = new ArrayList<>();
    }

    public synchronized void a(long j, long j2) {
        l b2;
        double d = ((j * 1.0d) / j2) * 8.0d;
        if (j2 == 0 || d < 3.0d) {
            return;
        }
        try {
            this.f4869b.a(d);
            b2 = b();
        } catch (Throwable unused) {
        }
        if (this.c) {
            this.g++;
            if (b2 != this.e.get()) {
                this.c = false;
                this.g = 1;
            }
            if (this.g >= 5.0d && c()) {
                this.c = false;
                this.g = 1;
                this.d.set(this.e.get());
                d();
            }
            return;
        }
        if (this.d.get() != b2) {
            this.c = true;
            this.e = new AtomicReference<>(b2);
        }
    }

    private boolean c() {
        if (this.f4869b == null) {
            return false;
        }
        try {
            int i = AnonymousClass1.f4870a[this.d.get().ordinal()];
            double d = 2000.0d;
            double d2 = 550.0d;
            if (i == 1) {
                d2 = 0.0d;
                d = 150.0d;
            } else if (i == 2) {
                d = 550.0d;
                d2 = 150.0d;
            } else if (i != 3) {
                if (i != 4) {
                    return true;
                }
                d = 3.4028234663852886E38d;
                d2 = 2000.0d;
            }
            double a2 = this.f4869b.a();
            if (a2 > d) {
                if (a2 > d * 1.25d) {
                    return true;
                }
            } else if (a2 < d2 * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NetTrafficManager.java */
    /* renamed from: com.ss.android.socialbase.downloader.network.k$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4870a;

        static {
            int[] iArr = new int[l.values().length];
            f4870a = iArr;
            try {
                iArr[l.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4870a[l.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4870a[l.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4870a[l.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public synchronized l b() {
        d dVar = this.f4869b;
        if (dVar == null) {
            return l.UNKNOWN;
        }
        return a(dVar.a());
    }

    private l a(double d) {
        if (d < 0.0d) {
            return l.UNKNOWN;
        }
        if (d < 150.0d) {
            return l.POOR;
        }
        if (d < 550.0d) {
            return l.MODERATE;
        }
        if (d < 2000.0d) {
            return l.GOOD;
        }
        return l.EXCELLENT;
    }

    private void d() {
        try {
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                this.f.get(i).a(this.d.get());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
