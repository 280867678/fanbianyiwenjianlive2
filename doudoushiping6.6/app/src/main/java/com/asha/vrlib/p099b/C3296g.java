package com.asha.vrlib.p099b;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.common.C3326e;

/* renamed from: com.asha.vrlib.b.g */
/* loaded from: classes2.dex */
public class C3296g {

    /* renamed from: c */
    public int[] f9862c;

    /* renamed from: d */
    public int[] f9863d;

    /* renamed from: e */
    public C3408l.AbstractC3423k f9864e;

    /* renamed from: b */
    public SparseArray<Uri> f9861b = new SparseArray<>(6);

    /* renamed from: a */
    public C3299j f9860a = new C3299j();

    /* renamed from: a */
    public static C3296g m60998a(C3408l.AbstractC3423k kVar) {
        return new C3296g(kVar);
    }

    public C3296g(C3408l.AbstractC3423k kVar) {
        this.f9864e = kVar;
    }

    /* renamed from: a */
    private C3296g m61005a(int i, int i2, int i3) {
        this.f9862c = new int[]{i, i2, i3};
        return this;
    }

    /* renamed from: a */
    public C3296g m61006a(int i, int i2) {
        return m61005a(i, i2, i2);
    }

    /* renamed from: a */
    public C3296g m61007a(int i) {
        return m61006a(i, i);
    }

    /* renamed from: b */
    private C3296g m60993b(int i, int i2, int i3) {
        this.f9863d = new int[]{i, i2, i3};
        return this;
    }

    /* renamed from: b */
    public C3296g m60994b(int i, int i2) {
        return m60993b(i, i2, i2);
    }

    /* renamed from: b */
    public C3296g m60995b(int i) {
        return m60994b(i, i);
    }

    /* renamed from: a */
    public C3296g m61000a(Uri uri) {
        m61003a(0, uri);
        return this;
    }

    /* renamed from: a */
    public C3296g m60996a(String str) {
        m61002a(0, str);
        return this;
    }

    /* renamed from: a */
    public C3296g m61001a(Context context, int i) {
        m61004a(0, context, i);
        return this;
    }

    /* renamed from: a */
    public C3296g m61002a(int i, String str) {
        m61003a(i, Uri.parse(str));
        return this;
    }

    /* renamed from: a */
    public C3296g m61004a(int i, Context context, int i2) {
        m61003a(i, C3326e.m60870a(context, i2));
        return this;
    }

    /* renamed from: a */
    public C3296g m61003a(int i, Uri uri) {
        this.f9861b.append(i, uri);
        return this;
    }

    /* renamed from: b */
    public C3296g m60992b(String str) {
        this.f9860a.m60969a(str);
        return this;
    }

    /* renamed from: a */
    public C3296g m61008a(float f, float f2) {
        this.f9860a.m60972a(f, f2);
        return this;
    }

    /* renamed from: a */
    public C3296g m60999a(AbstractC3300k kVar) {
        this.f9860a.m60971a(kVar);
        return this;
    }

    /* renamed from: a */
    public C3296g m60997a(C3408l.AbstractC3426n nVar) {
        this.f9860a.m60970a(nVar);
        return this;
    }

    /* renamed from: c */
    public C3296g m60991c(String str) {
        this.f9860a.m60968b(str);
        return this;
    }
}
