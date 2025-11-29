package com;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import arm.m9;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* compiled from: ۖۖۢۢۖۢۖۢۢۖۢۢۢۢۖۢۖۢۖۖۖۖۖۖۖۢۖۢۖۖ */
/* renamed from: com.gz */
/* loaded from: classes6.dex */
public final class C7547gz implements AbstractC7495gx {

    /* renamed from: a */
    public final AbstractC7969js f25254a;

    /* renamed from: b */
    public final List<ImageHeaderParser> f25255b;

    /* renamed from: c */
    public final C3797bx f25256c;

    public C7547gz(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, m9 m9Var) {
        C11458rl.m33503a(m9Var, "Argument must not be null");
        this.f25254a = m9Var;
        C11458rl.m33503a(list, "Argument must not be null");
        this.f25255b = list;
        this.f25256c = new C3797bx(parcelFileDescriptor);
    }

    @Override // com.AbstractC7495gx
    /* renamed from: a */
    public Bitmap mo44604a(BitmapFactory.Options options) {
        return BitmapFactory.decodeFileDescriptor(this.f25256c.m57872a().getFileDescriptor(), null, options);
    }

    @Override // com.AbstractC7495gx
    /* renamed from: a */
    public EnumC12073tP mo44605a() {
        Throwable th;
        List<ImageHeaderParser> list = this.f25255b;
        C3797bx bxVar = this.f25256c;
        AbstractC7969js jsVar = this.f25254a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC2027O o = (AbstractC2027O) list.get(i);
            C7709jB jBVar = null;
            try {
                C7709jB jBVar2 = new C7709jB(new FileInputStream(bxVar.m57872a().getFileDescriptor()), jsVar);
                try {
                    EnumC12073tP a = o.mo55349a(jBVar2);
                    try {
                        jBVar2.close();
                    } catch (IOException unused) {
                    }
                    bxVar.m57872a();
                    if (a != EnumC12073tP.UNKNOWN) {
                        return a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jBVar = jBVar2;
                    if (jBVar != null) {
                        try {
                            jBVar.close();
                        } catch (IOException unused2) {
                        }
                    }
                    bxVar.m57872a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return EnumC12073tP.UNKNOWN;
    }

    @Override // com.AbstractC7495gx
    /* renamed from: b */
    public void mo44603b() {
    }

    @Override // com.AbstractC7495gx
    /* renamed from: c */
    public int mo44602c() {
        Throwable th;
        List<ImageHeaderParser> list = this.f25255b;
        C3797bx bxVar = this.f25256c;
        AbstractC7969js jsVar = this.f25254a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC2027O o = (AbstractC2027O) list.get(i);
            C7709jB jBVar = null;
            try {
                C7709jB jBVar2 = new C7709jB(new FileInputStream(bxVar.m57872a().getFileDescriptor()), jsVar);
                try {
                    int a = o.mo55348a(jBVar2, jsVar);
                    try {
                        jBVar2.close();
                    } catch (IOException unused) {
                    }
                    bxVar.m57872a();
                    if (a != -1) {
                        return a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jBVar = jBVar2;
                    if (jBVar != null) {
                        try {
                            jBVar.close();
                        } catch (IOException unused2) {
                        }
                    }
                    bxVar.m57872a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return -1;
    }
}
