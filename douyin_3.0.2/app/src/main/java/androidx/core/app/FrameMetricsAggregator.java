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
    public static final int f2739a = 0;

    /* renamed from: b */
    public static final int f2740b = 1;

    /* renamed from: c */
    public static final int f2741c = 2;

    /* renamed from: d */
    public static final int f2742d = 3;

    /* renamed from: e */
    public static final int f2743e = 4;

    /* renamed from: f */
    public static final int f2744f = 5;

    /* renamed from: g */
    public static final int f2745g = 6;

    /* renamed from: h */
    public static final int f2746h = 7;

    /* renamed from: i */
    public static final int f2747i = 8;

    /* renamed from: j */
    public static final int f2748j = 1;

    /* renamed from: k */
    public static final int f2749k = 2;

    /* renamed from: l */
    public static final int f2750l = 4;

    /* renamed from: m */
    public static final int f2751m = 8;

    /* renamed from: n */
    public static final int f2752n = 16;

    /* renamed from: o */
    public static final int f2753o = 32;

    /* renamed from: p */
    public static final int f2754p = 64;

    /* renamed from: q */
    public static final int f2755q = 128;

    /* renamed from: r */
    public static final int f2756r = 256;

    /* renamed from: s */
    public static final int f2757s = 511;

    /* renamed from: t */
    private static final int f2758t = 8;

    /* renamed from: u */
    private C0335b f2759u;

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
            this.f2759u = new C0333a(i);
        } else {
            this.f2759u = new C0335b();
        }
    }

    /* renamed from: a */
    public void m36502a(@NonNull Activity activity) {
        this.f2759u.mo36496a(activity);
    }

    @Nullable
    /* renamed from: b */
    public SparseIntArray[] m36500b(@NonNull Activity activity) {
        return this.f2759u.mo36494b(activity);
    }

    @Nullable
    /* renamed from: a */
    public SparseIntArray[] m36503a() {
        return this.f2759u.mo36497a();
    }

    @Nullable
    /* renamed from: b */
    public SparseIntArray[] m36501b() {
        return this.f2759u.mo36493c();
    }

    @Nullable
    /* renamed from: c */
    public SparseIntArray[] m36499c() {
        return this.f2759u.mo36495b();
    }

    /* renamed from: androidx.core.app.FrameMetricsAggregator$b */
    /* loaded from: classes.dex */
    private static class C0335b {
        /* renamed from: a */
        public void mo36496a(Activity activity) {
        }

        /* renamed from: a */
        public SparseIntArray[] mo36497a() {
            return null;
        }

        /* renamed from: b */
        public SparseIntArray[] mo36495b() {
            return null;
        }

        /* renamed from: b */
        public SparseIntArray[] mo36494b(Activity activity) {
            return null;
        }

        /* renamed from: c */
        public SparseIntArray[] mo36493c() {
            return null;
        }

        C0335b() {
        }
    }

    @RequiresApi(24)
    /* renamed from: androidx.core.app.FrameMetricsAggregator$a */
    /* loaded from: classes.dex */
    private static class C0333a extends C0335b {

        /* renamed from: d */
        private static final int f2760d = 1000000;

        /* renamed from: e */
        private static final int f2761e = 500000;

        /* renamed from: g */
        private static HandlerThread f2762g;

        /* renamed from: h */
        private static Handler f2763h;

        /* renamed from: a */
        int f2764a;

        /* renamed from: b */
        SparseIntArray[] f2765b = new SparseIntArray[9];

        /* renamed from: f */
        private ArrayList<WeakReference<Activity>> f2767f = new ArrayList<>();

        /* renamed from: c */
        Window.OnFrameMetricsAvailableListener f2766c = new Window.OnFrameMetricsAvailableListener() { // from class: androidx.core.app.FrameMetricsAggregator.a.1
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                if ((C0333a.this.f2764a & 1) != 0) {
                    C0333a aVar = C0333a.this;
                    aVar.m36498a(aVar.f2765b[0], frameMetrics.getMetric(8));
                }
                if ((C0333a.this.f2764a & 2) != 0) {
                    C0333a aVar2 = C0333a.this;
                    aVar2.m36498a(aVar2.f2765b[1], frameMetrics.getMetric(1));
                }
                if ((C0333a.this.f2764a & 4) != 0) {
                    C0333a aVar3 = C0333a.this;
                    aVar3.m36498a(aVar3.f2765b[2], frameMetrics.getMetric(3));
                }
                if ((C0333a.this.f2764a & 8) != 0) {
                    C0333a aVar4 = C0333a.this;
                    aVar4.m36498a(aVar4.f2765b[3], frameMetrics.getMetric(4));
                }
                if ((C0333a.this.f2764a & 16) != 0) {
                    C0333a aVar5 = C0333a.this;
                    aVar5.m36498a(aVar5.f2765b[4], frameMetrics.getMetric(5));
                }
                if ((C0333a.this.f2764a & 64) != 0) {
                    C0333a aVar6 = C0333a.this;
                    aVar6.m36498a(aVar6.f2765b[6], frameMetrics.getMetric(7));
                }
                if ((C0333a.this.f2764a & 32) != 0) {
                    C0333a aVar7 = C0333a.this;
                    aVar7.m36498a(aVar7.f2765b[5], frameMetrics.getMetric(6));
                }
                if ((C0333a.this.f2764a & 128) != 0) {
                    C0333a aVar8 = C0333a.this;
                    aVar8.m36498a(aVar8.f2765b[7], frameMetrics.getMetric(0));
                }
                if ((C0333a.this.f2764a & 256) != 0) {
                    C0333a aVar9 = C0333a.this;
                    aVar9.m36498a(aVar9.f2765b[8], frameMetrics.getMetric(2));
                }
            }
        };

        C0333a(int i) {
            this.f2764a = i;
        }

        /* renamed from: a */
        void m36498a(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0335b
        /* renamed from: a */
        public void mo36496a(Activity activity) {
            if (f2762g == null) {
                f2762g = new HandlerThread("FrameMetricsAggregator");
                f2762g.start();
                f2763h = new Handler(f2762g.getLooper());
            }
            for (int i = 0; i <= 8; i++) {
                SparseIntArray[] sparseIntArrayArr = this.f2765b;
                if (sparseIntArrayArr[i] == null && (this.f2764a & (1 << i)) != 0) {
                    sparseIntArrayArr[i] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f2766c, f2763h);
            this.f2767f.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0335b
        /* renamed from: b */
        public SparseIntArray[] mo36494b(Activity activity) {
            Iterator<WeakReference<Activity>> it = this.f2767f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<Activity> next = it.next();
                if (next.get() == activity) {
                    this.f2767f.remove(next);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f2766c);
            return this.f2765b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0335b
        /* renamed from: a */
        public SparseIntArray[] mo36497a() {
            for (int size = this.f2767f.size() - 1; size >= 0; size--) {
                WeakReference<Activity> weakReference = this.f2767f.get(size);
                Activity activity = weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.f2766c);
                    this.f2767f.remove(size);
                }
            }
            return this.f2765b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0335b
        /* renamed from: b */
        public SparseIntArray[] mo36495b() {
            return this.f2765b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C0335b
        /* renamed from: c */
        public SparseIntArray[] mo36493c() {
            SparseIntArray[] sparseIntArrayArr = this.f2765b;
            this.f2765b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }
    }
}
