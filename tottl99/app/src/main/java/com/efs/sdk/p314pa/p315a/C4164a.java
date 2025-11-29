package com.efs.sdk.p314pa.p315a;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.p314pa.PAANRListener;
import java.util.Map;
import java.util.Set;

/* renamed from: com.efs.sdk.pa.a.a */
/* loaded from: classes.dex */
public final class C4164a {

    /* renamed from: a */
    volatile boolean f15468a;

    /* renamed from: b */
    final Handler f15469b;

    /* renamed from: c */
    final Thread f15470c;

    /* renamed from: d */
    long f15471d;

    /* renamed from: e */
    long f15472e;

    /* renamed from: f */
    boolean f15473f;

    /* renamed from: g */
    Handler f15474g;

    /* renamed from: h */
    PAANRListener f15475h;

    /* renamed from: i */
    long f15476i;

    /* renamed from: j */
    long f15477j;

    /* renamed from: k */
    final long f15478k;

    /* renamed from: l */
    boolean f15479l;

    /* renamed from: m */
    final Runnable f15480m;

    /* renamed from: n */
    final Runnable f15481n;

    /* renamed from: o */
    private HandlerThread f15482o;

    /* renamed from: p */
    private Application f15483p;

    public C4164a(Application application, long j) {
        this(application, j, true);
    }

    public C4164a(Application application, long j, boolean z) {
        this.f15468a = true;
        this.f15472e = 4L;
        this.f15473f = true;
        this.f15476i = 0L;
        this.f15480m = new Runnable() { // from class: com.efs.sdk.pa.a.a.1
            /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
                if (com.efs.sdk.p314pa.p315a.C4164a.m18000a(r1) != false) goto L24;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                PAANRListener pAANRListener;
                if (C4164a.this.f15473f) {
                    return;
                }
                long uptimeMillis = SystemClock.uptimeMillis();
                C4164a c4164a = C4164a.this;
                long j2 = uptimeMillis - c4164a.f15477j;
                if (j2 > c4164a.f15478k && (pAANRListener = c4164a.f15475h) != null) {
                    pAANRListener.unexcept(Long.valueOf(j2));
                }
                if (C4164a.this.f15468a) {
                    C4164a c4164a2 = C4164a.this;
                    c4164a2.f15476i = 0L;
                    c4164a2.f15468a = false;
                    C4164a c4164a3 = C4164a.this;
                    c4164a3.f15469b.postAtFrontOfQueue(c4164a3.f15481n);
                } else {
                    C4164a c4164a4 = C4164a.this;
                    c4164a4.f15476i++;
                    if (!c4164a4.f15468a) {
                        C4164a c4164a5 = C4164a.this;
                        long j3 = c4164a5.f15476i;
                        long j4 = c4164a5.f15472e;
                        if (j3 >= j4 && j3 == j4) {
                            StringBuilder sb = new StringBuilder();
                            if (c4164a5.f15479l) {
                                sb.append(C4164a.m17999a(c4164a5.f15470c));
                            }
                            if (c4164a5.f15475h != null && sb.length() > 0) {
                                c4164a5.f15475h.anrStack(sb.toString());
                            }
                        }
                    }
                }
                C4164a.this.f15477j = SystemClock.uptimeMillis();
                C4164a c4164a6 = C4164a.this;
                c4164a6.f15474g.postDelayed(c4164a6.f15480m, c4164a6.f15471d);
            }
        };
        this.f15481n = new Runnable() { // from class: com.efs.sdk.pa.a.a.2
            @Override // java.lang.Runnable
            public final void run() {
                C4164a.this.f15468a = true;
            }
        };
        this.f15478k = j;
        this.f15483p = application;
        this.f15479l = z;
        long j2 = (((float) j) * 0.8f) / this.f15472e;
        this.f15471d = j2;
        if (j2 < 100) {
            this.f15471d = 100L;
            this.f15472e = j / 100;
        }
        Log.i("Matrix.AnrTracer", "anrTrace, final mAnrBeatTime:" + this.f15471d + ", mAnrBeatRate:" + this.f15471d);
        this.f15470c = Looper.getMainLooper().getThread();
        this.f15469b = new Handler(Looper.getMainLooper());
        HandlerThread handlerThread = new HandlerThread("ANR HANDLER THREAD");
        this.f15482o = handlerThread;
        handlerThread.start();
        this.f15474g = new Handler(this.f15482o.getLooper());
    }

    /* renamed from: a */
    static String m17999a(Thread thread) {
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
    static boolean m18000a(StringBuilder sb) {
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
            sb.insert(0, m17999a(Looper.getMainLooper().getThread()));
        }
        return true;
    }
}
