package com.trello.rxlifecycle2.components;

import android.app.Activity;
import android.os.Bundle;
import p063c.p266p.p267a.p268e.EnumC3235a;
import p392d.p393a.p415v.C7071a;

/* loaded from: classes.dex */
public abstract class RxActivity extends Activity {

    /* renamed from: a */
    private final C7071a<EnumC3235a> f25742a = C7071a.m2263G();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f25742a.mo214c(EnumC3235a.CREATE);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.f25742a.mo214c(EnumC3235a.DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.f25742a.mo214c(EnumC3235a.PAUSE);
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f25742a.mo214c(EnumC3235a.RESUME);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f25742a.mo214c(EnumC3235a.START);
    }

    @Override // android.app.Activity
    protected void onStop() {
        this.f25742a.mo214c(EnumC3235a.STOP);
        super.onStop();
    }
}
