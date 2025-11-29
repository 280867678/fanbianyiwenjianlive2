package com;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import arm.bb;
import arm.xa;
import arm.ya;

/* compiled from: ۖۖۖۖۢۖۢۖۢۖۢۢۢۖۢۢۖۖۖۖۢۢۢۢۖۖۖۢۢۢ */
/* renamed from: com.bD */
/* loaded from: classes6.dex */
public final class C3463bD implements ya<Integer, AssetFileDescriptor> {

    /* renamed from: a */
    public final Resources f10356a;

    public C3463bD(Resources resources) {
        this.f10356a = resources;
    }

    /* renamed from: a */
    public xa<Integer, AssetFileDescriptor> m60364a(bb bbVar) {
        return new C3467bH(this.f10356a, bbVar.m67808a(Uri.class, AssetFileDescriptor.class));
    }
}
