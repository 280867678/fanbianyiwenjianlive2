package androidx.camera.view;

import android.util.Log;
import androidx.camera.core.SurfaceRequest;
import androidx.core.util.Consumer;

/* compiled from: lambda */
/* renamed from: androidx.camera.view.-$$Lambda$SurfaceViewImplementation$SurfaceRequestCallback$ylR0NKdu9BLnNlHrGPzfpYLWdGI */
/* loaded from: classes.dex */
public final /* synthetic */ class C0252x1db1c65e implements Consumer {
    public static final /* synthetic */ C0252x1db1c65e INSTANCE = new C0252x1db1c65e();

    private /* synthetic */ C0252x1db1c65e() {
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        SurfaceRequest.Result result = (SurfaceRequest.Result) obj;
        Log.d(SurfaceViewImplementation.TAG, "Safe to release surface.");
    }
}
