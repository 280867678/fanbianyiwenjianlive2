package com;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import arm.f9;
import arm.l7;
import arm.n7;

/* compiled from: ۖۖۢۢۖۢۖۖۖۢۢۖۢۖۖۖۢۢۢۖۢۢۢۢۖۢۢۢۖۢ */
/* renamed from: com.kT */
/* loaded from: classes6.dex */
public abstract class AbstractC7997kT<T> implements n7<ImageDecoder.Source, T> {

    /* renamed from: a */
    public final C4664fF f26105a = C4664fF.m55170b();

    /* renamed from: a */
    public final f9<T> m43637a(ImageDecoder.Source source, int i, int i2, l7 l7Var) {
        C7996kS kSVar = new C7996kS(this, i, i2, l7Var.m44261a(C3470bK.f10365i) != null && ((Boolean) l7Var.m44261a(C3470bK.f10365i)).booleanValue(), (EnumC4592ej) l7Var.m44261a(C3470bK.f10362f), (AbstractC2388aH) l7Var.m44261a(AbstractC2388aH.f4496f), (EnumC7967jq) l7Var.m44261a(C3470bK.f10363g));
        C8575oI oIVar = (C8575oI) this;
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, kSVar);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            decodeBitmap.getWidth();
            decodeBitmap.getHeight();
        }
        return new C11209pF(decodeBitmap, oIVar.f27657b);
    }

    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC2394aN m43636a(Object obj, int i, int i2, C7637iC iCVar) {
        return m43637a((ImageDecoder.Source) obj, i, i2, (l7) iCVar);
    }

    /* renamed from: a */
    public boolean m43635a(Object obj, C7637iC iCVar) {
        ImageDecoder.Source source = (ImageDecoder.Source) obj;
        return true;
    }
}
