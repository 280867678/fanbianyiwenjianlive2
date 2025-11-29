package com;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import arm.cc;
import arm.ic;
import arm.l7;
import arm.n7;

/* compiled from: ۖۢۢۢۢۖۢۖۖۖۢۖۢۢۖۢۢۢۢۢۖۢۢۢۢۢۖۢۢۖ */
/* renamed from: com.iO */
/* loaded from: classes6.dex */
public final class C7649iO implements n7<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    public final C3470bK f25473a;

    public C7649iO(C3470bK bKVar) {
        this.f25473a = bKVar;
    }

    /* renamed from: a */
    public AbstractC2394aN m44238a(Object obj, int i, int i2, C7637iC iCVar) {
        C3470bK bKVar = this.f25473a;
        return bKVar.m60353a((ic) new C7547gz((ParcelFileDescriptor) obj, bKVar.f10373d, bKVar.f10372c), i, i2, (l7) iCVar, (cc.b) C3470bK.f10367k);
    }

    /* renamed from: a */
    public boolean m44237a(Object obj, C7637iC iCVar) {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
        if (this.f25473a != null) {
            return C3797bx.m57870c();
        }
        throw null;
    }
}
