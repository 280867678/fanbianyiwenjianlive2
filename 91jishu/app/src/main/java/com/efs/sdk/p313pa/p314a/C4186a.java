package com.efs.sdk.p313pa.p314a;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.p313pa.PAANRListener;
import java.util.Map;
import java.util.Set;

/* renamed from: com.efs.sdk.pa.a.a */
/* loaded from: classes.dex */
public final class C4186a {

    /* renamed from: a */
    volatile boolean f15480a;

    /* renamed from: b */
    final Handler f15481b;

    /* renamed from: c */
    final Thread f15482c;

    /* renamed from: d */
    long f15483d;

    /* renamed from: e */
    long f15484e;

    /* renamed from: f */
    boolean f15485f;

    /* renamed from: g */
    Handler f15486g;

    /* renamed from: h */
    PAANRListener f15487h;

    /* renamed from: i */
    long f15488i;

    /* renamed from: j */
    long f15489j;

    /* renamed from: k */
    final long f15490k;

    /* renamed from: l */
    boolean f15491l;

    /* renamed from: m */
    final Runnable f15492m;

    /* renamed from: n */
    final Runnable f15493n;

    /* renamed from: o */
    private HandlerThread f15494o;

    /* renamed from: p */
    private Application f15495p;

    public C4186a(Application application, long j) {
        this(application, j, true);
    }

    public C4186a(Application application, long j, boolean z) {
        this.f15480a = true;
        this.f15484e = 4L;
        this.f15485f = true;
        this.f15488i = 0L;
        this.f15492m = new Runnable() { // from class: com.efs.sdk.pa.a.a.1
            /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
                if (com.efs.sdk.p313pa.p314a.C4186a.m12447a(r1) != false) goto L24;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                PAANRListener pAANRListener;
                if (C4186a.this.f15485f) {
                    return;
                }
                long uptimeMillis = SystemClock.uptimeMillis();
                C4186a c4186a = C4186a.this;
                long j2 = uptimeMillis - c4186a.f15489j;
                if (j2 > c4186a.f15490k && (pAANRListener = c4186a.f15487h) != null) {
                    pAANRListener.unexcept(Long.valueOf(j2));
                }
                if (C4186a.this.f15480a) {
                    C4186a c4186a2 = C4186a.this;
                    c4186a2.f15488i = 0L;
                    c4186a2.f15480a = false;
                    C4186a c4186a3 = C4186a.this;
                    c4186a3.f15481b.postAtFrontOfQueue(c4186a3.f15493n);
                } else {
                    C4186a c4186a4 = C4186a.this;
                    c4186a4.f15488i++;
                    if (!c4186a4.f15480a) {
                        C4186a c4186a5 = C4186a.this;
                        long j3 = c4186a5.f15488i;
                        long j4 = c4186a5.f15484e;
                        if (j3 >= j4 && j3 == j4) {
                            StringBuilder sb = new StringBuilder();
                            if (c4186a5.f15491l) {
                                sb.append(C4186a.m12446a(c4186a5.f15482c));
                            }
                            if (c4186a5.f15487h != null && sb.length() > 0) {
                                c4186a5.f15487h.anrStack(sb.toString());
                            }
                        }
                    }
                }
                C4186a.this.f15489j = SystemClock.uptimeMillis();
                C4186a c4186a6 = C4186a.this;
                c4186a6.f15486g.postDelayed(c4186a6.f15492m, c4186a6.f15483d);
            }
        };
        this.f15493n = new Runnable() { // from class: com.efs.sdk.pa.a.a.2
            @Override // java.lang.Runnable
            public final void run() {
                C4186a.this.f15480a = true;
            }
        };
        this.f15490k = j;
        this.f15495p = application;
        this.f15491l = z;
        long j2 = (((float) j) * 0.8f) / this.f15484e;
        this.f15483d = j2;
        if (j2 < 100) {
            this.f15483d = 100L;
            this.f15484e = j / 100;
        }
        Log.i("Matrix.AnrTracer", "anrTrace, final mAnrBeatTime:" + this.f15483d + ", mAnrBeatRate:" + this.f15483d);
        this.f15482c = Looper.getMainLooper().getThread();
        this.f15481b = new Handler(Looper.getMainLooper());
        HandlerThread handlerThread = new HandlerThread("ANR HANDLER THREAD");
        this.f15494o = handlerThread;
        handlerThread.start();
        this.f15486g = new Handler(this.f15494o.getLooper());
    }

    /* renamed from: a */
    static String m12446a(Thread thread) {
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
    static boolean m12447a(StringBuilder sb) {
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
            sb.insert(0, m12446a(Looper.getMainLooper().getThread()));
        }
        return true;
    }
}
