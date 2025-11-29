package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IFragmentWrapper;

@KeepForSdk
/* loaded from: classes.dex */
public final class SupportFragmentWrapper extends IFragmentWrapper.Stub {

    /* renamed from: a */
    public Fragment f20140a;

    public SupportFragmentWrapper(Fragment fragment) {
        this.f20140a = fragment;
    }

    @KeepForSdk
    /* renamed from: a */
    public static SupportFragmentWrapper m24688a(Fragment fragment) {
        if (fragment != null) {
            return new SupportFragmentWrapper(fragment);
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: b */
    public final void mo24685b(IObjectWrapper iObjectWrapper) {
        this.f20140a.m38767a((View) ObjectWrapper.m24692c(iObjectWrapper));
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: c */
    public final IObjectWrapper mo24683c() {
        return ObjectWrapper.m24693a(this.f20140a.m38807G());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: d */
    public final IObjectWrapper mo24682d() {
        return ObjectWrapper.m24693a(this.f20140a.m38733e());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: e */
    public final IFragmentWrapper mo24680e() {
        return m24688a(this.f20140a.m38682z());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: f */
    public final boolean mo24678f() {
        return this.f20140a.m38795Q();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: g */
    public final IFragmentWrapper mo24677g() {
        return m24688a(this.f20140a.m38797O());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final int getId() {
        return this.f20140a.m38690v();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final String getTag() {
        return this.f20140a.m38798N();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: h */
    public final boolean mo24676h() {
        return this.f20140a.m38790V();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: i */
    public final int mo24675i() {
        return this.f20140a.m38796P();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isHidden() {
        return this.f20140a.m38788X();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final boolean isVisible() {
        return this.f20140a.m38719ha();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: j */
    public final IObjectWrapper mo24674j() {
        return ObjectWrapper.m24693a(this.f20140a.m38794R());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: n */
    public final boolean mo24673n() {
        return this.f20140a.m38789W();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: o */
    public final boolean mo24672o() {
        return this.f20140a.m38805H();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: p */
    public final boolean mo24671p() {
        return this.f20140a.m38761aa();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: r */
    public final boolean mo24670r() {
        return this.f20140a.m38734da();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: s */
    public final boolean mo24669s() {
        return this.f20140a.m38727fa();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final Bundle mo24691a() {
        return this.f20140a.m38714j();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: e */
    public final void mo24679e(boolean z) {
        this.f20140a.m38720h(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24686a(boolean z) {
        this.f20140a.mo14969m(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: b */
    public final void mo24684b(boolean z) {
        this.f20140a.m38712j(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: d */
    public final void mo24681d(boolean z) {
        this.f20140a.m38705l(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24690a(Intent intent) {
        this.f20140a.m38757b(intent);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24689a(Intent intent, int i) {
        this.f20140a.m38776a(intent, i);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* renamed from: a */
    public final void mo24687a(IObjectWrapper iObjectWrapper) {
        this.f20140a.m38736d((View) ObjectWrapper.m24692c(iObjectWrapper));
    }
}
