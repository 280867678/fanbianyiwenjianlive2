package com.trello.rxlifecycle2.components.support;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import p063c.p266p.p267a.C3212b;
import p063c.p266p.p267a.C3214d;
import p063c.p266p.p267a.p268e.C3219c;
import p063c.p266p.p267a.p268e.EnumC3217a;
import p393d.p394a.p416v.C7044a;

/* loaded from: classes.dex */
public abstract class RxAppCompatActivity extends AppCompatActivity {

    /* renamed from: t */
    private final C7044a<EnumC3217a> f23586t = C7044a.m30189G();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23586t.mo10574c(EnumC3217a.CREATE);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f23586t.mo10574c(EnumC3217a.DESTROY);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f23586t.mo10574c(EnumC3217a.PAUSE);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f23586t.mo10574c(EnumC3217a.RESUME);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f23586t.mo10574c(EnumC3217a.START);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.f23586t.mo10574c(EnumC3217a.STOP);
        super.onStop();
    }

    /* renamed from: x0 */
    public final <T> C3212b<T> mo23359x0() {
        return C3219c.m15056a(this.f23586t);
    }

    /* renamed from: y0 */
    public final <T> C3212b<T> mo23360y0(EnumC3217a enumC3217a) {
        return C3214d.m15050c(this.f23586t, enumC3217a);
    }
}
