package com;

import android.content.res.Resources;
import android.net.Uri;
import arm.bb;
import arm.xa;
import arm.ya;
import java.io.InputStream;

/* compiled from: ۖۖۢۢۖۢۖۖۖۢۢۢۖۖۖۢۖۢۖۢۖۢۢۢۖۢۢۢۢۢ */
/* renamed from: com.bF */
/* loaded from: classes6.dex */
public class C3465bF implements ya<Integer, InputStream> {

    /* renamed from: a */
    public final Resources f10358a;

    public C3465bF(Resources resources) {
        this.f10358a = resources;
    }

    /* renamed from: a */
    public xa<Integer, InputStream> m60362a(bb bbVar) {
        return new C3467bH(this.f10358a, bbVar.m67808a(Uri.class, InputStream.class));
    }
}
