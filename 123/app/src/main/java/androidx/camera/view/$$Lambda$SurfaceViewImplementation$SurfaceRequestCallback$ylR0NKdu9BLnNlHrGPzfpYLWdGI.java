package androidx.camera.view;

import android.util.Log;
import androidx.camera.core.SurfaceRequest;
import androidx.core.util.Consumer;

/* compiled from: lambda */
/* renamed from: androidx.camera.view.-$$Lambda$SurfaceViewImplementation$SurfaceRequestCallback$ylR0NKdu9BLnNlHrGPzfpYLWdGI  reason: invalid class name */
/* loaded from: classes.dex */
public final /* synthetic */ class $$Lambda$SurfaceViewImplementation$SurfaceRequestCallback$ylR0NKdu9BLnNlHrGPzfpYLWdGI implements Consumer {
    public static final /* synthetic */ $$Lambda$SurfaceViewImplementation$SurfaceRequestCallback$ylR0NKdu9BLnNlHrGPzfpYLWdGI INSTANCE = new $$Lambda$SurfaceViewImplementation$SurfaceRequestCallback$ylR0NKdu9BLnNlHrGPzfpYLWdGI();

    private /* synthetic */ $$Lambda$SurfaceViewImplementation$SurfaceRequestCallback$ylR0NKdu9BLnNlHrGPzfpYLWdGI() {
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        SurfaceRequest.Result result = (SurfaceRequest.Result) obj;
        Log.d(SurfaceViewImplementation.TAG, "Safe to release surface.");
    }
}
