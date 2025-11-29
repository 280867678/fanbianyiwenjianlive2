package androidx.core.location;

import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import androidx.core.location.GnssStatusCompat;
import androidx.core.util.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class LocationManagerCompat {

    /* renamed from: a */
    public static final SimpleArrayMap<Object, Object> f3347a = new SimpleArrayMap<>();

    /* renamed from: androidx.core.location.LocationManagerCompat$1 */
    /* loaded from: classes.dex */
    public class CallableC02571 implements Callable<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ LocationManager f3348a;

        /* renamed from: b */
        public final /* synthetic */ GpsStatusTransport f3349b;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            return Boolean.valueOf(this.f3348a.addGpsStatusListener(this.f3349b));
        }
    }

    /* loaded from: classes.dex */
    private static class Api28Impl {
    }

    /* loaded from: classes.dex */
    private static class GnssStatusTransport extends GnssStatus.Callback {

        /* renamed from: a */
        public final GnssStatusCompat.Callback f3350a;

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i) {
            this.f3350a.m39906a(i);
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            this.f3350a.m39905a(GnssStatusCompat.m39909a(gnssStatus));
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            this.f3350a.m39907a();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            this.f3350a.m39904b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class GpsStatusTransport implements GpsStatus.Listener {

        /* renamed from: a */
        public final LocationManager f3351a;

        /* renamed from: b */
        public final GnssStatusCompat.Callback f3352b;
        @Nullable

        /* renamed from: c */
        public volatile Executor f3353c;

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i) {
            GpsStatus gpsStatus;
            final Executor executor = this.f3353c;
            if (executor != null) {
                if (i == 1) {
                    executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.GpsStatusTransport.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (GpsStatusTransport.this.f3353c == executor) {
                                GpsStatusTransport.this.f3352b.m39907a();
                            }
                        }
                    });
                } else if (i == 2) {
                    executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.GpsStatusTransport.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (GpsStatusTransport.this.f3353c == executor) {
                                GpsStatusTransport.this.f3352b.m39904b();
                            }
                        }
                    });
                } else if (i == 3) {
                    GpsStatus gpsStatus2 = this.f3351a.getGpsStatus(null);
                    if (gpsStatus2 != null) {
                        final int timeToFirstFix = gpsStatus2.getTimeToFirstFix();
                        executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.GpsStatusTransport.3
                            @Override // java.lang.Runnable
                            public void run() {
                                if (GpsStatusTransport.this.f3353c == executor) {
                                    GpsStatusTransport.this.f3352b.m39906a(timeToFirstFix);
                                }
                            }
                        });
                    }
                } else if (i == 4 && (gpsStatus = this.f3351a.getGpsStatus(null)) != null) {
                    final GnssStatusCompat a = GnssStatusCompat.m39908a(gpsStatus);
                    executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.GpsStatusTransport.4
                        @Override // java.lang.Runnable
                        public void run() {
                            if (GpsStatusTransport.this.f3353c == executor) {
                                GpsStatusTransport.this.f3352b.m39905a(a);
                            }
                        }
                    });
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private static class InlineHandlerExecutor implements Executor {

        /* renamed from: a */
        public final Handler f3360a;

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            if (Looper.myLooper() == this.f3360a.getLooper()) {
                runnable.run();
                return;
            }
            Handler handler = this.f3360a;
            Preconditions.m39784a(runnable);
            if (!handler.post(runnable)) {
                throw new RejectedExecutionException(this.f3360a + " is shutting down");
            }
        }
    }

    /* loaded from: classes.dex */
    private static class PreRGnssStatusTransport extends GnssStatus.Callback {

        /* renamed from: a */
        public final GnssStatusCompat.Callback f3361a;
        @Nullable

        /* renamed from: b */
        public volatile Executor f3362b;

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(final int i) {
            final Executor executor = this.f3362b;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PreRGnssStatusTransport.this.f3362b == executor) {
                            PreRGnssStatusTransport.this.f3361a.m39906a(i);
                        }
                    }
                });
            }
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(final GnssStatus gnssStatus) {
            final Executor executor = this.f3362b;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PreRGnssStatusTransport.this.f3362b == executor) {
                            PreRGnssStatusTransport.this.f3361a.m39905a(GnssStatusCompat.m39909a(gnssStatus));
                        }
                    }
                });
            }
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            final Executor executor = this.f3362b;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PreRGnssStatusTransport.this.f3362b == executor) {
                            PreRGnssStatusTransport.this.f3361a.m39907a();
                        }
                    }
                });
            }
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            final Executor executor = this.f3362b;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: androidx.core.location.LocationManagerCompat.PreRGnssStatusTransport.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PreRGnssStatusTransport.this.f3362b == executor) {
                            PreRGnssStatusTransport.this.f3361a.m39904b();
                        }
                    }
                });
            }
        }
    }
}
