package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.c;

@KeepForSdk
/* loaded from: classes.dex */
public final class h extends c.a {

    /* renamed from: d  reason: collision with root package name */
    private Fragment f6130d;

    private h(Fragment fragment) {
        this.f6130d = fragment;
    }

    @KeepForSdk
    public static h a(Fragment fragment) {
        if (fragment != null) {
            return new h(fragment);
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.c
    public final void b(d dVar) {
        this.f6130d.registerForContextMenu((View) f.c(dVar));
    }

    @Override // com.google.android.gms.dynamic.c
    public final void c(boolean z) {
        this.f6130d.setHasOptionsMenu(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void d(boolean z) {
        this.f6130d.setUserVisibleHint(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void e(boolean z) {
        this.f6130d.setMenuVisibility(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void f(boolean z) {
        this.f6130d.setRetainInstance(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final d g() {
        return f.a(this.f6130d.getResources());
    }

    @Override // com.google.android.gms.dynamic.c
    public final Bundle getArguments() {
        return this.f6130d.getArguments();
    }

    @Override // com.google.android.gms.dynamic.c
    public final String getTag() {
        return this.f6130d.getTag();
    }

    @Override // com.google.android.gms.dynamic.c
    public final c h() {
        return a(this.f6130d.getTargetFragment());
    }

    @Override // com.google.android.gms.dynamic.c
    public final d i() {
        return f.a(this.f6130d.getActivity());
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean isVisible() {
        return this.f6130d.isVisible();
    }

    @Override // com.google.android.gms.dynamic.c
    public final c j() {
        return a(this.f6130d.getParentFragment());
    }

    @Override // com.google.android.gms.dynamic.c
    public final d k() {
        return f.a(this.f6130d.getView());
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean l() {
        return this.f6130d.isHidden();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean m() {
        return this.f6130d.getUserVisibleHint();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean n() {
        return this.f6130d.isDetached();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean o() {
        return this.f6130d.getRetainInstance();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean p() {
        return this.f6130d.isInLayout();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean q() {
        return this.f6130d.isRemoving();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean r() {
        return this.f6130d.isResumed();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean s() {
        return this.f6130d.isAdded();
    }

    @Override // com.google.android.gms.dynamic.c
    public final void startActivityForResult(Intent intent, int i) {
        this.f6130d.startActivityForResult(intent, i);
    }

    @Override // com.google.android.gms.dynamic.c
    public final int t() {
        return this.f6130d.getTargetRequestCode();
    }

    @Override // com.google.android.gms.dynamic.c
    public final int a() {
        return this.f6130d.getId();
    }

    @Override // com.google.android.gms.dynamic.c
    public final void a(Intent intent) {
        this.f6130d.startActivity(intent);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void a(d dVar) {
        this.f6130d.unregisterForContextMenu((View) f.c(dVar));
    }
}
