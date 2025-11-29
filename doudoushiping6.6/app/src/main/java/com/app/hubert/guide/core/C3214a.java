package com.app.hubert.guide.core;

import android.app.Activity;
import android.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.app.hubert.guide.model.C3223a;
import com.app.hubert.guide.p093a.AbstractC3202b;
import com.app.hubert.guide.p093a.AbstractC3205e;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.app.hubert.guide.core.a */
/* loaded from: classes2.dex */
public class C3214a {

    /* renamed from: a */
    Activity f9612a;

    /* renamed from: b */
    Fragment f9613b;

    /* renamed from: c */
    android.support.p019v4.app.Fragment f9614c;

    /* renamed from: d */
    String f9615d;

    /* renamed from: e */
    boolean f9616e;

    /* renamed from: f */
    View f9617f;

    /* renamed from: h */
    AbstractC3202b f9619h;

    /* renamed from: i */
    AbstractC3205e f9620i;

    /* renamed from: k */
    boolean f9622k;

    /* renamed from: g */
    int f9618g = 1;

    /* renamed from: j */
    List<C3223a> f9621j = new ArrayList();

    public C3214a(Activity activity) {
        this.f9612a = activity;
    }

    public C3214a(Fragment fragment) {
        this.f9613b = fragment;
        this.f9612a = fragment.getActivity();
    }

    public C3214a(android.support.p019v4.app.Fragment fragment) {
        this.f9614c = fragment;
        this.f9612a = fragment.getActivity();
    }

    /* renamed from: a */
    public C3214a m61384a(View view) {
        this.f9617f = view;
        return this;
    }

    /* renamed from: a */
    public C3214a m61385a(int i) {
        this.f9618g = i;
        return this;
    }

    /* renamed from: a */
    public C3214a m61379a(boolean z) {
        this.f9616e = z;
        return this;
    }

    /* renamed from: a */
    public C3214a m61381a(C3223a aVar) {
        this.f9621j.add(aVar);
        return this;
    }

    /* renamed from: b */
    public C3214a m61377b(boolean z) {
        this.f9622k = z;
        return this;
    }

    /* renamed from: a */
    public C3214a m61383a(AbstractC3202b bVar) {
        this.f9619h = bVar;
        return this;
    }

    /* renamed from: a */
    public C3214a m61382a(AbstractC3205e eVar) {
        this.f9620i = eVar;
        return this;
    }

    /* renamed from: a */
    public C3214a m61380a(String str) {
        this.f9615d = str;
        return this;
    }

    /* renamed from: a */
    public C3215b m61386a() {
        m61376c();
        return new C3215b(this);
    }

    /* renamed from: b */
    public C3215b m61378b() {
        m61376c();
        C3215b bVar = new C3215b(this);
        bVar.m61375a();
        return bVar;
    }

    /* renamed from: c */
    private void m61376c() {
        if (TextUtils.isEmpty(this.f9615d)) {
            throw new IllegalArgumentException("the param 'label' is missing, please call setLabel()");
        } else if (this.f9612a != null) {
        } else {
            if (this.f9613b != null || this.f9614c != null) {
                throw new IllegalStateException("activity is null, please make sure that fragment is showing when call NewbieGuide");
            }
        }
    }
}
