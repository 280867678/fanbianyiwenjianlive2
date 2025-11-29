package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public abstract class a implements v {

    /* renamed from: a  reason: collision with root package name */
    protected Method f271a;

    /* renamed from: b  reason: collision with root package name */
    protected byte[] f272b;
    protected String c;
    protected int d;
    protected String e;
    protected boolean f;

    public a(Method method, int i, String str, byte[] bArr, String str2, boolean z) {
        this.f271a = method;
        this.d = i;
        this.c = str;
        this.f272b = bArr;
        this.e = str2;
        this.f = z;
    }
}
