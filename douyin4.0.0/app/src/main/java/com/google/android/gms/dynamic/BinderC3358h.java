package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.AbstractC3349c;

@KeepForSdk
/* renamed from: com.google.android.gms.dynamic.h */
/* loaded from: classes.dex */
public final class BinderC3358h extends AbstractC3349c.AbstractBinderC3350a {

    /* renamed from: a */
    private Fragment f21843a;

    @KeepForSdk
    /* renamed from: a */
    public static BinderC3358h m20918a(Fragment fragment) {
        if (fragment != null) {
            return new BinderC3358h(fragment);
        }
        return null;
    }

    private BinderC3358h(Fragment fragment) {
        this.f21843a = fragment;
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: a */
    public final AbstractC3352d mo20921a() {
        return BinderC3356f.m20922a(this.f21843a.getActivity());
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: b */
    public final Bundle mo20915b() {
        return this.f21843a.getArguments();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: c */
    public final int mo20912c() {
        return this.f21843a.getId();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: d */
    public final AbstractC3349c mo20910d() {
        return m20918a(this.f21843a.getParentFragment());
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: e */
    public final AbstractC3352d mo20908e() {
        return BinderC3356f.m20922a(this.f21843a.getResources());
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: f */
    public final boolean mo20907f() {
        return this.f21843a.getRetainInstance();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: g */
    public final String mo20906g() {
        return this.f21843a.getTag();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: h */
    public final AbstractC3349c mo20905h() {
        return m20918a(this.f21843a.getTargetFragment());
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: i */
    public final int mo20904i() {
        return this.f21843a.getTargetRequestCode();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: j */
    public final boolean mo20903j() {
        return this.f21843a.getUserVisibleHint();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: k */
    public final AbstractC3352d mo20902k() {
        return BinderC3356f.m20922a(this.f21843a.getView());
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: l */
    public final boolean mo20901l() {
        return this.f21843a.isAdded();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: m */
    public final boolean mo20900m() {
        return this.f21843a.isDetached();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: n */
    public final boolean mo20899n() {
        return this.f21843a.isHidden();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: o */
    public final boolean mo20898o() {
        return this.f21843a.isInLayout();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: p */
    public final boolean mo20897p() {
        return this.f21843a.isRemoving();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: q */
    public final boolean mo20896q() {
        return this.f21843a.isResumed();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: r */
    public final boolean mo20895r() {
        return this.f21843a.isVisible();
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: a */
    public final void mo20917a(AbstractC3352d dVar) {
        this.f21843a.registerForContextMenu((View) BinderC3356f.m20923a(dVar));
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: a */
    public final void mo20916a(boolean z) {
        this.f21843a.setHasOptionsMenu(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: b */
    public final void mo20913b(boolean z) {
        this.f21843a.setMenuVisibility(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: c */
    public final void mo20911c(boolean z) {
        this.f21843a.setRetainInstance(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: d */
    public final void mo20909d(boolean z) {
        this.f21843a.setUserVisibleHint(z);
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: a */
    public final void mo20920a(Intent intent) {
        this.f21843a.startActivity(intent);
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: a */
    public final void mo20919a(Intent intent, int i) {
        this.f21843a.startActivityForResult(intent, i);
    }

    @Override // com.google.android.gms.dynamic.AbstractC3349c
    /* renamed from: b */
    public final void mo20914b(AbstractC3352d dVar) {
        this.f21843a.unregisterForContextMenu((View) BinderC3356f.m20923a(dVar));
    }
}
