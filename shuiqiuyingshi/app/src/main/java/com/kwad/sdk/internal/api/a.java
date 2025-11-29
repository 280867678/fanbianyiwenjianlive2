package com.kwad.sdk.internal.api;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.core.response.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    public int f3635a;

    /* renamed from: b  reason: collision with root package name */
    public int f3636b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public long h;

    public final boolean a() {
        return this.f3635a == 0 && this.f3636b == 0 && TextUtils.isEmpty(this.c);
    }

    public final boolean b() {
        return TextUtils.isEmpty(this.d) && TextUtils.isEmpty(this.e) && TextUtils.isEmpty(this.g) && TextUtils.isEmpty(this.f);
    }
}
