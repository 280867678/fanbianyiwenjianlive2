package com;

import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import arm.bb;
import arm.xa;
import arm.ya;

/* compiled from: ۖۢۖۖۖۢۖۖۖۢۖۢۖۢۢۖۖۢۖۖۖۖۢۢۢۖۖۢۖۖ */
/* renamed from: com.bE */
/* loaded from: classes6.dex */
public class C3464bE implements ya<Integer, ParcelFileDescriptor> {

    /* renamed from: a */
    public final Resources f10357a;

    public C3464bE(Resources resources) {
        this.f10357a = resources;
    }

    /* renamed from: a */
    public xa<Integer, ParcelFileDescriptor> m60363a(bb bbVar) {
        return new C3467bH(this.f10357a, bbVar.m67808a(Uri.class, ParcelFileDescriptor.class));
    }
}
