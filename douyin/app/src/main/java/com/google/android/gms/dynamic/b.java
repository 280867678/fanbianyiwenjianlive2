package com.google.android.gms.dynamic;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.c;

@KeepForSdk
@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public final class b extends c.a {

    /* renamed from: d  reason: collision with root package name */
    private Fragment f6128d;

    private b(Fragment fragment) {
        this.f6128d = fragment;
    }

    @KeepForSdk
    public static b a(Fragment fragment) {
        if (fragment != null) {
            return new b(fragment);
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.c
    public final void b(d dVar) {
        this.f6128d.registerForContextMenu((View) f.c(dVar));
    }

    @Override // com.google.android.gms.dynamic.c
    public final void c(boolean z) {
        this.f6128d.setHasOptionsMenu(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void d(boolean z) {
        this.f6128d.setUserVisibleHint(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void e(boolean z) {
        this.f6128d.setMenuVisibility(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void f(boolean z) {
        this.f6128d.setRetainInstance(z);
    }

    @Override // com.google.android.gms.dynamic.c
    public final d g() {
        return f.a(this.f6128d.getResources());
    }

    @Override // com.google.android.gms.dynamic.c
    public final Bundle getArguments() {
        return this.f6128d.getArguments();
    }

    @Override // com.google.android.gms.dynamic.c
    public final String getTag() {
        return this.f6128d.getTag();
    }

    @Override // com.google.android.gms.dynamic.c
    public final c h() {
        return a(this.f6128d.getTargetFragment());
    }

    @Override // com.google.android.gms.dynamic.c
    public final d i() {
        return f.a(this.f6128d.getActivity());
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean isVisible() {
        return this.f6128d.isVisible();
    }

    @Override // com.google.android.gms.dynamic.c
    public final c j() {
        return a(this.f6128d.getParentFragment());
    }

    @Override // com.google.android.gms.dynamic.c
    public final d k() {
        return f.a(this.f6128d.getView());
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean l() {
        return this.f6128d.isHidden();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean m() {
        return this.f6128d.getUserVisibleHint();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean n() {
        return this.f6128d.isDetached();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean o() {
        return this.f6128d.getRetainInstance();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean p() {
        return this.f6128d.isInLayout();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean q() {
        return this.f6128d.isRemoving();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean r() {
        return this.f6128d.isResumed();
    }

    @Override // com.google.android.gms.dynamic.c
    public final boolean s() {
        return this.f6128d.isAdded();
    }

    @Override // com.google.android.gms.dynamic.c
    public final void startActivityForResult(Intent intent, int i) {
        this.f6128d.startActivityForResult(intent, i);
    }

    @Override // com.google.android.gms.dynamic.c
    public final int t() {
        return this.f6128d.getTargetRequestCode();
    }

    @Override // com.google.android.gms.dynamic.c
    public final int a() {
        return this.f6128d.getId();
    }

    @Override // com.google.android.gms.dynamic.c
    public final void a(Intent intent) {
        this.f6128d.startActivity(intent);
    }

    @Override // com.google.android.gms.dynamic.c
    public final void a(d dVar) {
        this.f6128d.unregisterForContextMenu((View) f.c(dVar));
    }
}
