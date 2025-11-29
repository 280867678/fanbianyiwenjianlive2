package com.trello.rxlifecycle2.components;

import android.app.Activity;
import android.os.Bundle;
import p063c.p266p.p267a.p268e.EnumC3217a;
import p393d.p394a.p416v.C7044a;

/* loaded from: classes.dex */
public abstract class RxActivity extends Activity {

    /* renamed from: a */
    private final C7044a<EnumC3217a> f23585a = C7044a.m30189G();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23585a.mo10574c(EnumC3217a.CREATE);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.f23585a.mo10574c(EnumC3217a.DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.f23585a.mo10574c(EnumC3217a.PAUSE);
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f23585a.mo10574c(EnumC3217a.RESUME);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f23585a.mo10574c(EnumC3217a.START);
    }

    @Override // android.app.Activity
    protected void onStop() {
        this.f23585a.mo10574c(EnumC3217a.STOP);
        super.onStop();
    }
}
