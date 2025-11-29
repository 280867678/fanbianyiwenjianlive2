package com;

import android.graphics.Bitmap;
import arm.l7;
import arm.n7;
import java.io.InputStream;

/* compiled from: ۢۢۢۖۖۖۢۢۢۢۢۢۖۖۖۖۖۖۢۢۖۖۖۢۢۖۖۢۖۢ */
/* renamed from: com.kV */
/* loaded from: classes6.dex */
public class C7999kV implements n7<InputStream, Bitmap> {

    /* renamed from: a */
    public final C3470bK f26108a;

    /* renamed from: b */
    public final AbstractC7969js f26109b;

    public C7999kV(C3470bK bKVar, AbstractC7969js jsVar) {
        this.f26108a = bKVar;
        this.f26109b = jsVar;
    }

    /* renamed from: a */
    public AbstractC2394aN m43632a(Object obj, int i, int i2, C7637iC iCVar) {
        C7709jB jBVar;
        boolean z;
        InputStream inputStream = (InputStream) obj;
        if (inputStream instanceof C7709jB) {
            jBVar = (C7709jB) inputStream;
            z = false;
        } else {
            jBVar = new C7709jB(inputStream, this.f26109b);
            z = true;
        }
        C8581oO a = C8581oO.m42101a(jBVar);
        try {
            return this.f26108a.m60350a((InputStream) new C11443rW(a), i, i2, (l7) iCVar, new C7998kU(jBVar, a));
        } finally {
            a.m42100j();
            if (z) {
                jBVar.m44024k();
            }
        }
    }

    /* renamed from: a */
    public boolean m43631a(Object obj, C7637iC iCVar) {
        InputStream inputStream = (InputStream) obj;
        if (this.f26108a != null) {
            return true;
        }
        throw null;
    }
}
