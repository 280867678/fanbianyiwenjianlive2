package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class FrameMetricsAggregator {

    /* renamed from: a */
    public static final int f4067a = 0;

    /* renamed from: b */
    public static final int f4068b = 1;

    /* renamed from: c */
    public static final int f4069c = 2;

    /* renamed from: d */
    public static final int f4070d = 3;

    /* renamed from: e */
    public static final int f4071e = 4;

    /* renamed from: f */
    public static final int f4072f = 5;

    /* renamed from: g */
    public static final int f4073g = 6;

    /* renamed from: h */
    public static final int f4074h = 7;

    /* renamed from: i */
    public static final int f4075i = 8;

    /* renamed from: j */
    public static final int f4076j = 1;

    /* renamed from: k */
    public static final int f4077k = 2;

    /* renamed from: l */
    public static final int f4078l = 4;

    /* renamed from: m */
    public static final int f4079m = 8;

    /* renamed from: n */
    public static final int f4080n = 16;

    /* renamed from: o */
    public static final int f4081o = 32;

    /* renamed from: p */
    public static final int f4082p = 64;

    /* renamed from: q */
    public static final int f4083q = 128;

    /* renamed from: r */
    public static final int f4084r = 256;

    /* renamed from: s */
    public static final int f4085s = 511;

    /* renamed from: t */
    private static final int f4086t = 8;

    /* renamed from: u */
    private C0448b f4087u;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface MetricType {
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    public FrameMetricsAggregator(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f4087u = new C0446a(i);
        } else {
            this.f4087u = new C0448b();
        }
    }

    /* renamed from: a */
    public void m40337a(@NonNull Activity activity) {
        this.f4087u.mo40331a(activity);
    }

    @Nullable
    /* renamed from: b */
    public SparseIntArray[] m40335b(@NonNull Activity activity) {
        return this.f4087u.mo40329b(activity);
    }

    @Nullable
    /* renamed from: a */
    public SparseIntArray[] m40338a() {
        return this.f4087u.mo40332a();
    }

    @Nullable
    /* renamed from: b */
    public SparseIntArray[] m40336b() {
        return this.f4087u.mo40328c();
    }

    @Nullable
    /* renamed from: c */
    public SparseIntArray[] m40334c() {
        return this.f4087u.mo40330b();
    }

    /* renamed from: androidx.core.app.FrameMetricsAggregator$b */
    /* loaded from: classes.dex */
    private static class C0448b {
        /* renamed from: a */
        public void mo40331a(Activity activity) {
        }

        /* renamed from: a */
        public SparseIntArray[] mo40332a() {
            return null;
        }

        /* renamed from: b */
        public SparseIntArray[] mo40330b() {
            return null;
        }

        /* renamed from: b */
        public SparseIntArray[] mo40329b(Activity activity) {
            return null;
        }

        /* renamed from: c */
        public SparseIntArray[] mo40328c() {
            return null;
        }

        C0448b() {
        }
    }

    @RequiresApi(24)
    /* renamed from: androidx.core.app.FrameMetricsAggregator$a */
    /* loaded from: classes.dex */
    private static class C0446a extends C0448b {

        /* renamed from: d */
        private static final int f4088d = 1000000;

        /* renamed from: e */
        private static final int f4089e = 500000;

        /* renamed from: g */
        private static HandlerThread f4090g;

        /* renamed from: h */
        private static Handler f4091h;

        /* renamed from: a */
        int f4092a;

        /* renamed from: b */
        SparseIntArray[] f4093b = new SparseIntArray[9];

        /* renamed from: f */
        private ArrayList<WeakReference<Activity>> f4095f = new ArrayList<>();

        /* renamed from: c */
        Window.OnFrameMetricsAvailableListener f4094c = new Window.OnFrameMetricsAvailableListener() { // from class: androidx.core.app.FrameMetricsAggregator.a.1
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                if ((C0446a.this.f4092a & 1) != 0) {
                    C0446a aVar = C0446a.this;
                    aVar.m40333a(aVar.f4093b[0], frameMetrics.getMetric(8));
                }
                if ((C0446a.this.f4092a & 2) != 0) {
                    C0446a aVar2 = C0446a.this;
                    aVar2.m40333a(aVar2.f4093b[1], frameMetrics.getMetric(1));
                }
                if ((C0446a.this.f4092a & 4) != 0) {
                    C0446a aVar3 = C0446a.this;
                    aVar3.m40333a(aVar3.f4093b[2], frameMetrics.getMetric(3));
                }
                if ((C0446a.this.f4092a & 8) != 0) {
                    C0446a aVar4 = C0446a.this;
                    aVar4.m40333a(aVar4.f4093b[3], frameMetrics.getMetric(4));
                }
                if ((C0446a.this.f4092a & 16) != 0) {
                    C0446a aVar5 = C0446a.this;
                    aVar5.m40333a(aVar5.f4093b[4], frameMetrics.getMetric(5));
                }
                if ((C0446a.this.f4092a & 64) != 0) {
                    C0446a aVar6 = C0446a.this;
                    aVar6.m40333a(aVar6.f4093b[6], frameMetrics.getMetric(7));
                }
                if ((C0446a.this.f4092a & 32) != 0) {
                    C0446a aVar7 = C0446a.this;
                    aVar7.m40333a(aVar7.f4093b[5], frameMetrics.getMetric(6));
                }
                if ((C0446a.this.f4092a & 128) != 0) {
                    C0446a aVar8 = C0446a.this;
                    aVar8.m40333a(aVar8.f4093b[7], frameMetrics.getMetric(0));
                }
                if ((C0446a.this.f4092a & 256) != 0) {
                    C0446a aVar9 = C0446a.this;
                    aVar9.m40333a(aVar9.f4093b[8], frameMetrics.getMetric(2));
                }
            }
        };

        C0446a(int i) {
            this.f4092a = i;
        }

        /* renamed from: a */
        void m40333a(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0448b
        /* renamed from: a */
        public void mo40331a(Activity activity) {
            if (f4090g == null) {
                f4090g = new HandlerThread("FrameMetricsAggregator");
                f4090g.start();
                f4091h = new Handler(f4090g.getLooper());
            }
            for (int i = 0; i <= 8; i++) {
                SparseIntArray[] sparseIntArrayArr = this.f4093b;
                if (sparseIntArrayArr[i] == null && (this.f4092a & (1 << i)) != 0) {
                    sparseIntArrayArr[i] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f4094c, f4091h);
            this.f4095f.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0448b
        /* renamed from: b */
        public SparseIntArray[] mo40329b(Activity activity) {
            Iterator<WeakReference<Activity>> it = this.f4095f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<Activity> next = it.next();
                if (next.get() == activity) {
                    this.f4095f.remove(next);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f4094c);
            return this.f4093b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0448b
        /* renamed from: a */
        public SparseIntArray[] mo40332a() {
            for (int size = this.f4095f.size() - 1; size >= 0; size--) {
                WeakReference<Activity> weakReference = this.f4095f.get(size);
                Activity activity = weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.f4094c);
                    this.f4095f.remove(size);
                }
            }
            return this.f4093b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0448b
        /* renamed from: b */
        public SparseIntArray[] mo40330b() {
            return this.f4093b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0448b
        /* renamed from: c */
        public SparseIntArray[] mo40328c() {
            SparseIntArray[] sparseIntArrayArr = this.f4093b;
            this.f4093b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }
    }
}
