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

    /* renamed from: b  reason: collision with root package name */
    public static final int f646b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f647c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f648d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    private static final int k = 8;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 4;
    public static final int o = 8;
    public static final int p = 16;
    public static final int q = 32;
    public static final int r = 64;
    public static final int s = 128;
    public static final int t = 256;
    public static final int u = 511;

    /* renamed from: a  reason: collision with root package name */
    private b f649a;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface MetricType {
    }

    /* loaded from: classes.dex */
    private static class b {
        b() {
        }

        public void a(Activity activity) {
        }

        public SparseIntArray[] a() {
            return null;
        }

        public SparseIntArray[] b() {
            return null;
        }

        public SparseIntArray[] b(Activity activity) {
            return null;
        }

        public SparseIntArray[] c() {
            return null;
        }
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    public void a(@NonNull Activity activity) {
        this.f649a.a(activity);
    }

    @Nullable
    public SparseIntArray[] b(@NonNull Activity activity) {
        return this.f649a.b(activity);
    }

    @Nullable
    public SparseIntArray[] c() {
        return this.f649a.c();
    }

    public FrameMetricsAggregator(int i2) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f649a = new a(i2);
        } else {
            this.f649a = new b();
        }
    }

    @Nullable
    public SparseIntArray[] a() {
        return this.f649a.a();
    }

    @Nullable
    public SparseIntArray[] b() {
        return this.f649a.b();
    }

    @RequiresApi(24)
    /* loaded from: classes.dex */
    private static class a extends b {
        private static final int e = 1000000;
        private static final int f = 500000;
        private static HandlerThread g;
        private static Handler h;

        /* renamed from: a  reason: collision with root package name */
        int f650a;

        /* renamed from: b  reason: collision with root package name */
        SparseIntArray[] f651b = new SparseIntArray[9];

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<WeakReference<Activity>> f652c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f653d = new Window$OnFrameMetricsAvailableListenerC0013a();

        /* renamed from: androidx.core.app.FrameMetricsAggregator$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class Window$OnFrameMetricsAvailableListenerC0013a implements Window.OnFrameMetricsAvailableListener {
            Window$OnFrameMetricsAvailableListenerC0013a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                a aVar = a.this;
                if ((aVar.f650a & 1) != 0) {
                    aVar.a(aVar.f651b[0], frameMetrics.getMetric(8));
                }
                a aVar2 = a.this;
                if ((aVar2.f650a & 2) != 0) {
                    aVar2.a(aVar2.f651b[1], frameMetrics.getMetric(1));
                }
                a aVar3 = a.this;
                if ((aVar3.f650a & 4) != 0) {
                    aVar3.a(aVar3.f651b[2], frameMetrics.getMetric(3));
                }
                a aVar4 = a.this;
                if ((aVar4.f650a & 8) != 0) {
                    aVar4.a(aVar4.f651b[3], frameMetrics.getMetric(4));
                }
                a aVar5 = a.this;
                if ((aVar5.f650a & 16) != 0) {
                    aVar5.a(aVar5.f651b[4], frameMetrics.getMetric(5));
                }
                a aVar6 = a.this;
                if ((aVar6.f650a & 64) != 0) {
                    aVar6.a(aVar6.f651b[6], frameMetrics.getMetric(7));
                }
                a aVar7 = a.this;
                if ((aVar7.f650a & 32) != 0) {
                    aVar7.a(aVar7.f651b[5], frameMetrics.getMetric(6));
                }
                a aVar8 = a.this;
                if ((aVar8.f650a & 128) != 0) {
                    aVar8.a(aVar8.f651b[7], frameMetrics.getMetric(0));
                }
                a aVar9 = a.this;
                if ((aVar9.f650a & 256) != 0) {
                    aVar9.a(aVar9.f651b[8], frameMetrics.getMetric(2));
                }
            }
        }

        a(int i) {
            this.f650a = i;
        }

        void a(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] b(Activity activity) {
            Iterator<WeakReference<Activity>> it = this.f652c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<Activity> next = it.next();
                if (next.get() == activity) {
                    this.f652c.remove(next);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f653d);
            return this.f651b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] c() {
            for (int size = this.f652c.size() - 1; size >= 0; size--) {
                WeakReference<Activity> weakReference = this.f652c.get(size);
                Activity activity = weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.f653d);
                    this.f652c.remove(size);
                }
            }
            return this.f651b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public void a(Activity activity) {
            if (g == null) {
                g = new HandlerThread("FrameMetricsAggregator");
                g.start();
                h = new Handler(g.getLooper());
            }
            for (int i = 0; i <= 8; i++) {
                SparseIntArray[] sparseIntArrayArr = this.f651b;
                if (sparseIntArrayArr[i] == null && (this.f650a & (1 << i)) != 0) {
                    sparseIntArrayArr[i] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f653d, h);
            this.f652c.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] b() {
            SparseIntArray[] sparseIntArrayArr = this.f651b;
            this.f651b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.b
        public SparseIntArray[] a() {
            return this.f651b;
        }
    }
}
