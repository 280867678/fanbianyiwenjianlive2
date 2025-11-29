package com.efs.sdk.p318pa.p319a;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.p318pa.PAANRListener;
import java.util.Map;
import java.util.Set;

/* renamed from: com.efs.sdk.pa.a.a */
/* loaded from: classes.dex */
public final class C4259a {

    /* renamed from: a */
    volatile boolean f15653a;

    /* renamed from: b */
    final Handler f15654b;

    /* renamed from: c */
    final Thread f15655c;

    /* renamed from: d */
    long f15656d;

    /* renamed from: e */
    long f15657e;

    /* renamed from: f */
    boolean f15658f;

    /* renamed from: g */
    Handler f15659g;

    /* renamed from: h */
    PAANRListener f15660h;

    /* renamed from: i */
    long f15661i;

    /* renamed from: j */
    long f15662j;

    /* renamed from: k */
    final long f15663k;

    /* renamed from: l */
    boolean f15664l;

    /* renamed from: m */
    final Runnable f15665m;

    /* renamed from: n */
    final Runnable f15666n;

    /* renamed from: o */
    private HandlerThread f15667o;

    /* renamed from: p */
    private Application f15668p;

    public C4259a(Application application, long j) {
        this(application, j, true);
    }

    public C4259a(Application application, long j, boolean z) {
        this.f15653a = true;
        this.f15657e = 4L;
        this.f15658f = true;
        this.f15661i = 0L;
        this.f15665m = new Runnable() { // from class: com.efs.sdk.pa.a.a.1
            /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
                if (com.efs.sdk.p318pa.p319a.C4259a.m13358a(r1) != false) goto L24;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                PAANRListener pAANRListener;
                if (C4259a.this.f15658f) {
                    return;
                }
                long uptimeMillis = SystemClock.uptimeMillis();
                C4259a c4259a = C4259a.this;
                long j2 = uptimeMillis - c4259a.f15662j;
                if (j2 > c4259a.f15663k && (pAANRListener = c4259a.f15660h) != null) {
                    pAANRListener.unexcept(Long.valueOf(j2));
                }
                if (C4259a.this.f15653a) {
                    C4259a c4259a2 = C4259a.this;
                    c4259a2.f15661i = 0L;
                    c4259a2.f15653a = false;
                    C4259a c4259a3 = C4259a.this;
                    c4259a3.f15654b.postAtFrontOfQueue(c4259a3.f15666n);
                } else {
                    C4259a c4259a4 = C4259a.this;
                    c4259a4.f15661i++;
                    if (!c4259a4.f15653a) {
                        C4259a c4259a5 = C4259a.this;
                        long j3 = c4259a5.f15661i;
                        long j4 = c4259a5.f15657e;
                        if (j3 >= j4 && j3 == j4) {
                            StringBuilder sb = new StringBuilder();
                            if (c4259a5.f15664l) {
                                sb.append(C4259a.m13357a(c4259a5.f15655c));
                            }
                            if (c4259a5.f15660h != null && sb.length() > 0) {
                                c4259a5.f15660h.anrStack(sb.toString());
                            }
                        }
                    }
                }
                C4259a.this.f15662j = SystemClock.uptimeMillis();
                C4259a c4259a6 = C4259a.this;
                c4259a6.f15659g.postDelayed(c4259a6.f15665m, c4259a6.f15656d);
            }
        };
        this.f15666n = new Runnable() { // from class: com.efs.sdk.pa.a.a.2
            @Override // java.lang.Runnable
            public final void run() {
                C4259a.this.f15653a = true;
            }
        };
        this.f15663k = j;
        this.f15668p = application;
        this.f15664l = z;
        long j2 = (((float) j) * 0.8f) / this.f15657e;
        this.f15656d = j2;
        if (j2 < 100) {
            this.f15656d = 100L;
            this.f15657e = j / 100;
        }
        Log.i("Matrix.AnrTracer", "anrTrace, final mAnrBeatTime:" + this.f15656d + ", mAnrBeatRate:" + this.f15656d);
        this.f15655c = Looper.getMainLooper().getThread();
        this.f15654b = new Handler(Looper.getMainLooper());
        HandlerThread handlerThread = new HandlerThread("ANR HANDLER THREAD");
        this.f15667o = handlerThread;
        handlerThread.start();
        this.f15659g = new Handler(this.f15667o.getLooper());
    }

    /* renamed from: a */
    static String m13357a(Thread thread) {
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = thread.getStackTrace();
        sb.append(thread.getName());
        sb.append(" ");
        sb.append(thread.getPriority());
        sb.append(" ");
        sb.append(thread.getState());
        sb.append("\n");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String stackTraceElement2 = stackTraceElement.toString();
            sb.append("  at  ");
            sb.append(stackTraceElement2);
            sb.append('\n');
        }
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: a */
    static boolean m13358a(StringBuilder sb) {
        Set<Map.Entry<Thread, StackTraceElement[]>> entrySet = Thread.getAllStackTraces().entrySet();
        if (entrySet.size() == 0) {
            return false;
        }
        boolean z = false;
        for (Map.Entry<Thread, StackTraceElement[]> entry : entrySet) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (key.getId() == Looper.getMainLooper().getThread().getId()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(key.getName());
                sb2.append(" ");
                sb2.append(key.getPriority());
                sb2.append(" ");
                sb2.append(key.getState());
                sb2.append("\n");
                for (StackTraceElement stackTraceElement : value) {
                    String stackTraceElement2 = stackTraceElement.toString();
                    sb2.append("  at  ");
                    sb2.append(stackTraceElement2);
                    sb2.append('\n');
                }
                sb2.append("\n");
                sb.insert(0, (CharSequence) sb2);
                z = true;
            } else {
                sb.append(key.getName());
                sb.append(" ");
                sb.append(key.getPriority());
                sb.append(" ");
                sb.append(key.getState());
                sb.append("\n");
                for (StackTraceElement stackTraceElement3 : value) {
                    String stackTraceElement4 = stackTraceElement3.toString();
                    sb.append("  at  ");
                    sb.append(stackTraceElement4);
                    sb.append('\n');
                }
                sb.append("\n");
            }
        }
        if (!z) {
            sb.insert(0, m13357a(Looper.getMainLooper().getThread()));
        }
        return true;
    }
}
