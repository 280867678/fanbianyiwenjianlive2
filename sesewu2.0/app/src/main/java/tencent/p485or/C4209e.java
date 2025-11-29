package tencent.p485or;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import tencent.p300is.AtomicThrowable;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5236i;
import tencent.p583s1.outline;
import tencent.p640tr.Disposable;
import tencent.p640tr.RunnableDisposable;
import tencent.p764xr.C6840a;

/* renamed from: tencent.or.e */
/* loaded from: classes.dex */
public final class C4209e {

    /* renamed from: a */
    public static int f16593a;

    /* renamed from: b */
    public static int f16594b;

    /* renamed from: c */
    public static float f16595c;

    /* renamed from: a */
    public static long m5278a(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            j3 = RecyclerView.FOREVER_NS;
            if (j2 == RecyclerView.FOREVER_NS) {
                return RecyclerView.FOREVER_NS;
            }
            long j4 = j2 + j;
            if (j4 >= 0) {
                j3 = j4;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j2;
    }

    /* renamed from: b */
    public static int m5277b(float f) {
        return (int) ((f * f16595c) + 0.5f);
    }

    /* renamed from: c */
    public static Disposable m5276c() {
        return new RunnableDisposable(C6840a.f25594a);
    }

    /* renamed from: d */
    public static void m5275d(Context context) {
        if (context != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f16593a = displayMetrics.widthPixels;
            f16594b = displayMetrics.heightPixels;
            f16595c = displayMetrics.density;
        }
    }

    /* renamed from: e */
    public static void m5274e(AbstractC5236i<?> iVar, AtomicInteger atomicInteger, AtomicThrowable bVar) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable b = bVar.m8070b();
            if (b != null) {
                iVar.mo25a(b);
            } else {
                iVar.mo24b();
            }
        }
    }

    /* renamed from: f */
    public static long m5273f(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == RecyclerView.FOREVER_NS) {
                return RecyclerView.FOREVER_NS;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                RxJavaPlugins.m7678m(new IllegalStateException(outline.m3665A("More produced than requested: ", j3)));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    /* renamed from: g */
    public static int m5272g(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }

    /* renamed from: h */
    public static void m5271h(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
