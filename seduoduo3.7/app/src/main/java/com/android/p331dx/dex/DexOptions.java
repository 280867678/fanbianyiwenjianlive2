package com.android.p331dx.dex;

import com.android.dex.DexFormat;
import java.io.PrintStream;

/* renamed from: com.android.dx.dex.DexOptions */
/* loaded from: classes.dex */
public final class DexOptions {

    /* renamed from: a */
    public boolean f9588a = true;

    /* renamed from: b */
    public int f9589b = 13;

    /* renamed from: c */
    public boolean f9590c = false;

    /* renamed from: d */
    public boolean f9591d = false;

    /* renamed from: e */
    public final PrintStream f9592e = System.err;

    /* renamed from: a */
    public String m34599a() {
        return DexFormat.m35173a(this.f9589b);
    }

    /* renamed from: a */
    public boolean m34598a(int i) {
        return this.f9589b >= i;
    }
}
