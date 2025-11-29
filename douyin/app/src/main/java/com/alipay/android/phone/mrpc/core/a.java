package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class a implements v {

    /* renamed from: a  reason: collision with root package name */
    protected Method f3025a;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f3026b;

    /* renamed from: c  reason: collision with root package name */
    protected String f3027c;

    /* renamed from: d  reason: collision with root package name */
    protected int f3028d;
    protected String e;
    protected boolean f;

    public a(Method method, int i, String str, byte[] bArr, String str2, boolean z) {
        this.f3025a = method;
        this.f3028d = i;
        this.f3027c = str;
        this.f3026b = bArr;
        this.e = str2;
        this.f = z;
    }
}
