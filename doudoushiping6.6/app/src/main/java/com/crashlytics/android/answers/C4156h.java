package com.crashlytics.android.answers;

import android.app.Activity;
import android.os.Bundle;
import com.crashlytics.android.answers.SessionEvent;
import io.fabric.sdk.android.C17552a;

/* renamed from: com.crashlytics.android.answers.h */
/* loaded from: classes2.dex */
class C4156h extends C17552a.AbstractC17555b {

    /* renamed from: a */
    private final C4136al f12151a;

    /* renamed from: b */
    private final C4160l f12152b;

    @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
    /* renamed from: a */
    public void mo18056a(Activity activity, Bundle bundle) {
    }

    @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
    /* renamed from: b */
    public void mo18091b(Activity activity, Bundle bundle) {
    }

    @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
    /* renamed from: e */
    public void mo18088e(Activity activity) {
    }

    public C4156h(C4136al alVar, C4160l lVar) {
        this.f12151a = alVar;
        this.f12152b = lVar;
    }

    @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
    /* renamed from: a */
    public void mo18057a(Activity activity) {
        this.f12151a.m56841a(activity, SessionEvent.Type.START);
    }

    @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
    /* renamed from: b */
    public void mo18055b(Activity activity) {
        this.f12151a.m56841a(activity, SessionEvent.Type.RESUME);
        this.f12152b.m56764a();
    }

    @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
    /* renamed from: c */
    public void mo18090c(Activity activity) {
        this.f12151a.m56841a(activity, SessionEvent.Type.PAUSE);
        this.f12152b.m56760b();
    }

    @Override // io.fabric.sdk.android.C17552a.AbstractC17555b
    /* renamed from: d */
    public void mo18089d(Activity activity) {
        this.f12151a.m56841a(activity, SessionEvent.Type.STOP);
    }
}
