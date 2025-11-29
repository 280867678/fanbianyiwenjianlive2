package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.FileDescriptor;
import java.io.PrintWriter;

@KeepForSdk
/* loaded from: classes.dex */
public class LifecycleCallback {
    @KeepForSdk

    /* renamed from: a */
    protected final AbstractC2704k f18916a;

    @Keep
    private static AbstractC2704k getChimeraLifecycleFragmentImpl(C2703j jVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    @KeepForSdk
    @MainThread
    /* renamed from: a */
    public void mo19582a(int i, int i2, Intent intent) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: a */
    public void mo19581a(Bundle bundle) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: a */
    public void mo19588a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: b */
    public void mo19578b() {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: b */
    public void mo19577b(Bundle bundle) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: c */
    public void mo19746c() {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: d */
    public void mo15596d() {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: e */
    public void mo19642e() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2704k m19758a(C2703j jVar) {
        if (jVar.m19410a()) {
            return C2691ds.m19503a(jVar.m19406e());
        }
        if (jVar.m19408c()) {
            return zza.m19350a(jVar.m19407d());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2704k m19760a(Activity activity) {
        return m19758a(new C2703j(activity));
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2704k m19759a(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public LifecycleCallback(AbstractC2704k kVar) {
        this.f18916a = kVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public Activity m19761a() {
        return this.f18916a.mo19351a();
    }
}
