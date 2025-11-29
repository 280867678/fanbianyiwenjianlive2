package com;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import arm.ed;
import arm.m9;
import arm.n7;
import arm.o9;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: ۢۢۢۢۖۖۢۖۖۖۖۖۢۢۢۢۢۖۢۖۢۢۢۖۢۢۢۢۖۖ */
/* renamed from: com.bN */
/* loaded from: classes6.dex */
public class C3473bN implements n7<ByteBuffer, ed> {

    /* renamed from: f */
    public static final C3471bL f10376f = new C3471bL();

    /* renamed from: g */
    public static final C3472bM f10377g = new C3472bM();

    /* renamed from: a */
    public final Context f10378a;

    /* renamed from: b */
    public final List<ImageHeaderParser> f10379b;

    /* renamed from: c */
    public final C3472bM f10380c;

    /* renamed from: d */
    public final C3471bL f10381d;

    /* renamed from: e */
    public final C3947cN f10382e;

    public C3473bN(Context context, List<ImageHeaderParser> list, o9 o9Var, m9 m9Var) {
        C3472bM bMVar = f10377g;
        C3471bL bLVar = f10376f;
        this.f10378a = context.getApplicationContext();
        this.f10379b = list;
        this.f10381d = bLVar;
        this.f10382e = new C3947cN(o9Var, m9Var);
        this.f10380c = bMVar;
    }

    /* renamed from: a */
    public AbstractC2394aN m60343a(Object obj, int i, int i2, C7637iC iCVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        C3727bu a = this.f10380c.m60344a(byteBuffer);
        try {
            return m60341a(byteBuffer, i, i2, a, iCVar);
        } finally {
            this.f10380c.m60345a(a);
        }
    }

    /* renamed from: a */
    public final C5133fg m60341a(ByteBuffer byteBuffer, int i, int i2, C3727bu buVar, C7637iC iCVar) {
        long a = C11371qD.m33717a();
        try {
            C3452av b = buVar.m57880b();
            if (b.f10310c > 0 && b.f10309b == 0) {
                Bitmap.Config config = iCVar.m44261a(C7685ie.f25610a) == EnumC4592ej.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int min = Math.min(b.f10314g / i2, b.f10313f / i);
                int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
                Log.isLoggable("BufferGifDecoder", 2);
                C3471bL bLVar = this.f10381d;
                C3947cN cNVar = this.f10382e;
                if (bLVar != null) {
                    C3935cB cBVar = new C3935cB(cNVar, b, byteBuffer, max);
                    cBVar.mo57244a(config);
                    cBVar.mo57236g();
                    Bitmap f = cBVar.mo57237f();
                    if (f == null) {
                        return null;
                    }
                    C5133fg fgVar = new C5133fg(new C4366dF(this.f10378a, cBVar, C8039lI.f26175b, i, i2, f));
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        C11371qD.m33716a(a);
                    }
                    return fgVar;
                }
                throw null;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                C11371qD.m33716a(a);
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                C11371qD.m33716a(a);
            }
        }
    }

    /* renamed from: a */
    public boolean m60342a(Object obj, C7637iC iCVar) {
        EnumC12073tP tPVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (((Boolean) iCVar.m44261a(C7685ie.f25611b)).booleanValue()) {
            return false;
        }
        List<ImageHeaderParser> list = this.f10379b;
        if (byteBuffer == null) {
            tPVar = EnumC12073tP.UNKNOWN;
        } else {
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    tPVar = EnumC12073tP.UNKNOWN;
                    break;
                }
                EnumC12073tP a = ((AbstractC2027O) list.get(i)).mo55347a(byteBuffer);
                if (a != EnumC12073tP.UNKNOWN) {
                    tPVar = a;
                    break;
                }
                i++;
            }
        }
        return tPVar == EnumC12073tP.GIF;
    }
}
