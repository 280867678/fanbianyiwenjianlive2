package com.trello.rxlifecycle2.components.support;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import p063c.p270q.p271a.C3259b;
import p063c.p270q.p271a.C3261d;
import p063c.p270q.p271a.p272e.C3266c;
import p063c.p270q.p271a.p272e.EnumC3264a;
import p397d.p398a.p420v.C7413a;

/* loaded from: classes.dex */
public abstract class RxAppCompatActivity extends AppCompatActivity {

    /* renamed from: t */
    private final C7413a<EnumC3264a> f26501t = C7413a.m2392G();

    /* renamed from: H0 */
    public final <T> C3259b<T> m4710H0() {
        return C3266c.m15719a(this.f26501t);
    }

    /* renamed from: I0 */
    public final <T> C3259b<T> m4709I0(EnumC3264a enumC3264a) {
        return C3261d.m15723c(this.f26501t, enumC3264a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26501t.mo246c(EnumC3264a.CREATE);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f26501t.mo246c(EnumC3264a.DESTROY);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f26501t.mo246c(EnumC3264a.PAUSE);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f26501t.mo246c(EnumC3264a.RESUME);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f26501t.mo246c(EnumC3264a.START);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.f26501t.mo246c(EnumC3264a.STOP);
        super.onStop();
    }
}
