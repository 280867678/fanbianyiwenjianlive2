package com.trello.rxlifecycle2.components;

import android.app.Activity;
import android.os.Bundle;
import p063c.p270q.p271a.p272e.EnumC3264a;
import p397d.p398a.p420v.C7413a;

/* loaded from: classes.dex */
public abstract class RxActivity extends Activity {

    /* renamed from: a */
    private final C7413a<EnumC3264a> f26500a = C7413a.m2392G();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26500a.mo246c(EnumC3264a.CREATE);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.f26500a.mo246c(EnumC3264a.DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.f26500a.mo246c(EnumC3264a.PAUSE);
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f26500a.mo246c(EnumC3264a.RESUME);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f26500a.mo246c(EnumC3264a.START);
    }

    @Override // android.app.Activity
    protected void onStop() {
        this.f26500a.mo246c(EnumC3264a.STOP);
        super.onStop();
    }
}
