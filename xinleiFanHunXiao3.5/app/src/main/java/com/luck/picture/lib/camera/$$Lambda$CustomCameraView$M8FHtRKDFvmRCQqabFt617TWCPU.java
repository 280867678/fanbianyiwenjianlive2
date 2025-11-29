package com.luck.picture.lib.camera;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: lambda */
/* renamed from: com.luck.picture.lib.camera.-$$Lambda$CustomCameraView$M8FHtRKDFvmRCQqabFt617TWCPU  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$CustomCameraView$M8FHtRKDFvmRCQqabFt617TWCPU implements LifecycleEventObserver {
    public static final /* synthetic */ $$Lambda$CustomCameraView$M8FHtRKDFvmRCQqabFt617TWCPU INSTANCE = new $$Lambda$CustomCameraView$M8FHtRKDFvmRCQqabFt617TWCPU();

    private /* synthetic */ $$Lambda$CustomCameraView$M8FHtRKDFvmRCQqabFt617TWCPU() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        CustomCameraView.lambda$setBindToLifecycle$3(lifecycleOwner, event);
    }
}
