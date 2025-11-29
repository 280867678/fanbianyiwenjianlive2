package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.AbstractC2986c;

@KeepForSdk
/* renamed from: com.google.android.gms.dynamic.h */
/* loaded from: classes.dex */
public final class BinderC2995h extends AbstractC2986c.AbstractBinderC2987a {

    /* renamed from: a */
    private Fragment f19817a;

    @KeepForSdk
    /* renamed from: a */
    public static BinderC2995h m18333a(Fragment fragment) {
        if (fragment != null) {
            return new BinderC2995h(fragment);
        }
        return null;
    }

    private BinderC2995h(Fragment fragment) {
        this.f19817a = fragment;
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: a */
    public final AbstractC2989d mo18336a() {
        return BinderC2993f.m18337a(this.f19817a.getActivity());
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: b */
    public final Bundle mo18330b() {
        return this.f19817a.getArguments();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: c */
    public final int mo18327c() {
        return this.f19817a.getId();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: d */
    public final AbstractC2986c mo18325d() {
        return m18333a(this.f19817a.getParentFragment());
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: e */
    public final AbstractC2989d mo18323e() {
        return BinderC2993f.m18337a(this.f19817a.getResources());
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: f */
    public final boolean mo18322f() {
        return this.f19817a.getRetainInstance();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: g */
    public final String mo18321g() {
        return this.f19817a.getTag();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: h */
    public final AbstractC2986c mo18320h() {
        return m18333a(this.f19817a.getTargetFragment());
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: i */
    public final int mo18319i() {
        return this.f19817a.getTargetRequestCode();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: j */
    public final boolean mo18318j() {
        return this.f19817a.getUserVisibleHint();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: k */
    public final AbstractC2989d mo18317k() {
        return BinderC2993f.m18337a(this.f19817a.getView());
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: l */
    public final boolean mo18316l() {
        return this.f19817a.isAdded();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: m */
    public final boolean mo18315m() {
        return this.f19817a.isDetached();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: n */
    public final boolean mo18314n() {
        return this.f19817a.isHidden();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: o */
    public final boolean mo18313o() {
        return this.f19817a.isInLayout();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: p */
    public final boolean mo18312p() {
        return this.f19817a.isRemoving();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: q */
    public final boolean mo18311q() {
        return this.f19817a.isResumed();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: r */
    public final boolean mo18310r() {
        return this.f19817a.isVisible();
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: a */
    public final void mo18332a(AbstractC2989d dVar) {
        this.f19817a.registerForContextMenu((View) BinderC2993f.m18338a(dVar));
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: a */
    public final void mo18331a(boolean z) {
        this.f19817a.setHasOptionsMenu(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: b */
    public final void mo18328b(boolean z) {
        this.f19817a.setMenuVisibility(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: c */
    public final void mo18326c(boolean z) {
        this.f19817a.setRetainInstance(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: d */
    public final void mo18324d(boolean z) {
        this.f19817a.setUserVisibleHint(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: a */
    public final void mo18335a(Intent intent) {
        this.f19817a.startActivity(intent);
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: a */
    public final void mo18334a(Intent intent, int i) {
        this.f19817a.startActivityForResult(intent, i);
    }

    @Override // com.google.android.gms.dynamic.AbstractC2986c
    /* renamed from: b */
    public final void mo18329b(AbstractC2989d dVar) {
        this.f19817a.unregisterForContextMenu((View) BinderC2993f.m18338a(dVar));
    }
}
