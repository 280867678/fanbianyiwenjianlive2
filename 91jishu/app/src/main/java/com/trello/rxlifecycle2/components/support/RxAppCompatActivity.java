package com.trello.rxlifecycle2.components.support;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import p063c.p266p.p267a.C3230b;
import p063c.p266p.p267a.C3232d;
import p063c.p266p.p267a.p268e.C3237c;
import p063c.p266p.p267a.p268e.EnumC3235a;
import p392d.p393a.p415v.C7071a;

/* loaded from: classes.dex */
public abstract class RxAppCompatActivity extends AppCompatActivity {

    /* renamed from: t */
    private final C7071a<EnumC3235a> f25743t = C7071a.m2263G();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f25743t.mo214c(EnumC3235a.CREATE);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f25743t.mo214c(EnumC3235a.DESTROY);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f25743t.mo214c(EnumC3235a.PAUSE);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f25743t.mo214c(EnumC3235a.RESUME);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f25743t.mo214c(EnumC3235a.START);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.f25743t.mo214c(EnumC3235a.STOP);
        super.onStop();
    }

    /* renamed from: x0 */
    public final <T> C3230b<T> m4581x0() {
        return C3237c.m14732a(this.f25743t);
    }

    /* renamed from: y0 */
    public final <T> C3230b<T> m4580y0(EnumC3235a enumC3235a) {
        return C3232d.m14736c(this.f25743t, enumC3235a);
    }
}
