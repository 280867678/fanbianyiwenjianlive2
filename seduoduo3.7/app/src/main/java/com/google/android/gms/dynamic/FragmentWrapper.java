package com.google.android.gms.dynamic;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IFragmentWrapper;

@KeepForSdk
@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public final class FragmentWrapper extends IFragmentWrapper.Stub {

    /* renamed from: a */
    public Fragment f20138a;

    public FragmentWrapper(Fragment fragment) {
        this.f20138a = fragment;
    }

    @KeepForSdk
    /* renamed from: a */
    public static FragmentWrapper m24695a(Fragment fragment) {
        if (fragment != null) {
            return new FragmentWrapper(fragment);
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: b */
    public final void mo24685b(IObjectWrapper iObjectWrapper) {
        this.f20138a.registerForContextMenu((View) ObjectWrapper.m24692c(iObjectWrapper));
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: c */
    public final IObjectWrapper mo24683c() {
        return ObjectWrapper.m24693a(this.f20138a.getResources());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: d */
    public final IObjectWrapper mo24682d() {
        return ObjectWrapper.m24693a(this.f20138a.getActivity());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: e */
    public final IFragmentWrapper mo24680e() {
        return m24695a(this.f20138a.getParentFragment());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: f */
    public final boolean mo24678f() {
        return this.f20138a.getUserVisibleHint();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: g */
    public final IFragmentWrapper mo24677g() {
        return m24695a(this.f20138a.getTargetFragment());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final int getId() {
        return this.f20138a.getId();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final String getTag() {
        return this.f20138a.getTag();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: h */
    public final boolean mo24676h() {
        return this.f20138a.isAdded();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: i */
    public final int mo24675i() {
        return this.f20138a.getTargetRequestCode();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isHidden() {
        return this.f20138a.isHidden();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isVisible() {
        return this.f20138a.isVisible();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: j */
    public final IObjectWrapper mo24674j() {
        return ObjectWrapper.m24693a(this.f20138a.getView());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: n */
    public final boolean mo24673n() {
        return this.f20138a.isDetached();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: o */
    public final boolean mo24672o() {
        return this.f20138a.getRetainInstance();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: p */
    public final boolean mo24671p() {
        return this.f20138a.isInLayout();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: r */
    public final boolean mo24670r() {
        return this.f20138a.isRemoving();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: s */
    public final boolean mo24669s() {
        return this.f20138a.isResumed();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final Bundle mo24691a() {
        return this.f20138a.getArguments();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: e */
    public final void mo24679e(boolean z) {
        this.f20138a.setHasOptionsMenu(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24686a(boolean z) {
        this.f20138a.setUserVisibleHint(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: b */
    public final void mo24684b(boolean z) {
        this.f20138a.setMenuVisibility(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: d */
    public final void mo24681d(boolean z) {
        this.f20138a.setRetainInstance(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24690a(Intent intent) {
        this.f20138a.startActivity(intent);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24689a(Intent intent, int i) {
        this.f20138a.startActivityForResult(intent, i);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24687a(IObjectWrapper iObjectWrapper) {
        this.f20138a.unregisterForContextMenu((View) ObjectWrapper.m24692c(iObjectWrapper));
    }
}
