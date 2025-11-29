package com;

import android.graphics.Bitmap;
import java.io.IOException;

/* compiled from: ۖۖۖۖۖۢۢۢۢۢۢۖۖۢۢۖۢۢۢۖۖۖۖۢۢۢۢۖۢۖ */
/* renamed from: com.kU */
/* loaded from: classes6.dex */
public class C7998kU implements AbstractC3468bI {

    /* renamed from: a */
    public final C7709jB f26106a;

    /* renamed from: b */
    public final C8581oO f26107b;

    public C7998kU(C7709jB jBVar, C8581oO oOVar) {
        this.f26106a = jBVar;
        this.f26107b = oOVar;
    }

    @Override // com.AbstractC3468bI
    /* renamed from: a */
    public void mo43634a() {
        this.f26106a.m44025j();
    }

    @Override // com.AbstractC3468bI
    /* renamed from: a */
    public void mo43633a(AbstractC3942cI cIVar, Bitmap bitmap) {
        IOException iOException = this.f26107b.f27669b;
        if (iOException != null) {
            if (bitmap != null) {
                cIVar.mo34249a(bitmap);
            }
            throw iOException;
        }
    }
}
