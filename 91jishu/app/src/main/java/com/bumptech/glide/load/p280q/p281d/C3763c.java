package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3545m;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3497c;
import com.bumptech.glide.load.data.C3502c;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.p295t.C3951f;
import com.bumptech.glide.p295t.C3957k;
import com.bumptech.glide.p295t.p296l.C3967b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.q.d.c */
/* loaded from: classes.dex */
public class C3763c implements AbstractC3545m<Bitmap> {

    /* renamed from: a */
    public static final C3539i<Integer> f14548a = C3539i.m13928f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: b */
    public static final C3539i<Bitmap.CompressFormat> f14549b = C3539i.m13929e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: c */
    private final AbstractC3554b f14550c;

    public C3763c(AbstractC3554b abstractC3554b) {
        this.f14550c = abstractC3554b;
    }

    /* renamed from: d */
    private Bitmap.CompressFormat m13525d(Bitmap bitmap, C3542j c3542j) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c3542j.m13926b(f14549b);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.AbstractC3545m
    /* renamed from: b */
    public EnumC3497c mo13372b(C3542j c3542j) {
        return EnumC3497c.TRANSFORMED;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0066, code lost:
        if (r6 != null) goto L14;
     */
    @Override // com.bumptech.glide.load.AbstractC3498d
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo13373a(AbstractC3658v<Bitmap> abstractC3658v, File file, C3542j c3542j) {
        FileOutputStream fileOutputStream;
        Bitmap bitmap = abstractC3658v.get();
        Bitmap.CompressFormat m13525d = m13525d(bitmap, c3542j);
        C3967b.m12922c("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), m13525d);
        try {
            long m12977b = C3951f.m12977b();
            int intValue = ((Integer) c3542j.m13926b(f14548a)).intValue();
            boolean z = false;
            C3502c c3502c = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                c3502c = this.f14550c != null ? new C3502c(fileOutputStream, this.f14550c) : fileOutputStream;
                bitmap.compress(m13525d, intValue, c3502c);
                c3502c.close();
                z = true;
            } catch (IOException e2) {
                e = e2;
                c3502c = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
            } catch (Throwable th2) {
                th = th2;
                c3502c = fileOutputStream;
                if (c3502c != null) {
                    try {
                        c3502c.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
            try {
                c3502c.close();
            } catch (IOException unused2) {
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + m13525d + " of size " + C3957k.m12952h(bitmap) + " in " + C3951f.m12978a(m12977b) + ", options format: " + c3542j.m13926b(f14549b) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                return z;
            }
        } finally {
            C3967b.m12921d();
        }
    }
}
