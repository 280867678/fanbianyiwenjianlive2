package com.wasai.apk.view.tab;

import android.os.Bundle;
import android.support.p025v4.app.Fragment;

/* renamed from: com.wasai.apk.view.tab.b */
/* loaded from: classes2.dex */
public final class FragmentParamBuilder {

    /* renamed from: a */
    private String f23463a;

    /* renamed from: b */
    private Class<? extends Fragment> f23464b;

    /* renamed from: c */
    private TabPagerViewHolder f23465c;

    /* renamed from: d */
    private Bundle f23466d;

    private FragmentParamBuilder() {
    }

    /* renamed from: a */
    public static FragmentParamBuilder m3451a() {
        return new FragmentParamBuilder();
    }

    /* renamed from: a */
    public FragmentParamBuilder m3447a(String str) {
        this.f23463a = str;
        return this;
    }

    /* renamed from: a */
    public FragmentParamBuilder m3448a(Class<? extends Fragment> cls) {
        this.f23464b = cls;
        return this;
    }

    /* renamed from: a */
    public FragmentParamBuilder m3449a(TabPagerViewHolder iVar) {
        this.f23465c = iVar;
        return this;
    }

    /* renamed from: a */
    public FragmentParamBuilder m3450a(Bundle bundle) {
        this.f23466d = bundle;
        return this;
    }

    /* renamed from: b */
    public final boolean m3446b() {
        return this.f23464b != null;
    }

    /* renamed from: c */
    public FragmentParam m3445c() {
        FragmentParam aVar = new FragmentParam();
        aVar.m3455a(this.f23463a);
        aVar.m3456a(this.f23464b);
        aVar.m3457a(this.f23465c);
        aVar.m3458a(this.f23466d);
        return aVar;
    }
}
