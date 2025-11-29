package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FrameMetricsAggregator {

    /* renamed from: a */
    public FrameMetricsBaseImpl f2996a;

    /* loaded from: classes.dex */
    private static class FrameMetricsApi24Impl extends FrameMetricsBaseImpl {

        /* renamed from: a */
        public int f2997a;

        /* renamed from: b */
        public SparseIntArray[] f2998b = new SparseIntArray[9];

        /* renamed from: c */
        public ArrayList<WeakReference<Activity>> f2999c = new ArrayList<>();

        /* renamed from: d */
        public Window.OnFrameMetricsAvailableListener f3000d = new Window.OnFrameMetricsAvailableListener() { // from class: androidx.core.app.FrameMetricsAggregator.FrameMetricsApi24Impl.1
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                FrameMetricsApi24Impl frameMetricsApi24Impl = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl.f2997a & 1) != 0) {
                    frameMetricsApi24Impl.m40317a(frameMetricsApi24Impl.f2998b[0], frameMetrics.getMetric(8));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl2 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl2.f2997a & 2) != 0) {
                    frameMetricsApi24Impl2.m40317a(frameMetricsApi24Impl2.f2998b[1], frameMetrics.getMetric(1));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl3 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl3.f2997a & 4) != 0) {
                    frameMetricsApi24Impl3.m40317a(frameMetricsApi24Impl3.f2998b[2], frameMetrics.getMetric(3));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl4 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl4.f2997a & 8) != 0) {
                    frameMetricsApi24Impl4.m40317a(frameMetricsApi24Impl4.f2998b[3], frameMetrics.getMetric(4));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl5 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl5.f2997a & 16) != 0) {
                    frameMetricsApi24Impl5.m40317a(frameMetricsApi24Impl5.f2998b[4], frameMetrics.getMetric(5));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl6 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl6.f2997a & 64) != 0) {
                    frameMetricsApi24Impl6.m40317a(frameMetricsApi24Impl6.f2998b[6], frameMetrics.getMetric(7));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl7 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl7.f2997a & 32) != 0) {
                    frameMetricsApi24Impl7.m40317a(frameMetricsApi24Impl7.f2998b[5], frameMetrics.getMetric(6));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl8 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl8.f2997a & 128) != 0) {
                    frameMetricsApi24Impl8.m40317a(frameMetricsApi24Impl8.f2998b[7], frameMetrics.getMetric(0));
                }
                FrameMetricsApi24Impl frameMetricsApi24Impl9 = FrameMetricsApi24Impl.this;
                if ((frameMetricsApi24Impl9.f2997a & 256) != 0) {
                    frameMetricsApi24Impl9.m40317a(frameMetricsApi24Impl9.f2998b[8], frameMetrics.getMetric(2));
                }
            }
        };

        public FrameMetricsApi24Impl(int i) {
            this.f2997a = i;
        }

        /* renamed from: a */
        public void m40317a(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private static class FrameMetricsBaseImpl {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MetricType {
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    public FrameMetricsAggregator(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f2996a = new FrameMetricsApi24Impl(i);
        } else {
            this.f2996a = new FrameMetricsBaseImpl();
        }
    }
}
