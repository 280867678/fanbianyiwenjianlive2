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
    protected final AbstractC3067k f20942a;

    @Keep
    private static AbstractC3067k getChimeraLifecycleFragmentImpl(C3066j jVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    @KeepForSdk
    @MainThread
    /* renamed from: a */
    public void mo22167a(int i, int i2, Intent intent) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: a */
    public void mo22166a(Bundle bundle) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: a */
    public void mo22173a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: b */
    public void mo22163b() {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: b */
    public void mo22162b(Bundle bundle) {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: c */
    public void mo22331c() {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: d */
    public void mo18181d() {
    }

    @KeepForSdk
    @MainThread
    /* renamed from: e */
    public void mo22227e() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public static AbstractC3067k m22343a(C3066j jVar) {
        if (jVar.m21995a()) {
            return C3054ds.m22088a(jVar.m21991e());
        }
        if (jVar.m21993c()) {
            return zza.m21935a(jVar.m21992d());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC3067k m22345a(Activity activity) {
        return m22343a(new C3066j(activity));
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC3067k m22344a(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public LifecycleCallback(AbstractC3067k kVar) {
        this.f20942a = kVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public Activity m22346a() {
        return this.f20942a.mo21936a();
    }
}
