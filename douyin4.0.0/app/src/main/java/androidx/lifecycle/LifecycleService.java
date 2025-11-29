package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class LifecycleService extends Service implements LifecycleOwner {

    /* renamed from: a */
    private final ServiceLifecycleDispatcher f6946a = new ServiceLifecycleDispatcher(this);

    @Override // android.app.Service
    @CallSuper
    public void onCreate() {
        this.f6946a.m37124a();
        super.onCreate();
    }

    @Override // android.app.Service
    @Nullable
    @CallSuper
    public IBinder onBind(@NonNull Intent intent) {
        this.f6946a.m37122b();
        return null;
    }

    @Override // android.app.Service
    @CallSuper
    public void onStart(@NonNull Intent intent, int i) {
        this.f6946a.m37121c();
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    @CallSuper
    public int onStartCommand(@NonNull Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    @CallSuper
    public void onDestroy() {
        this.f6946a.m37120d();
        super.onDestroy();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f6946a.m37119e();
    }
}
