package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3618m;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3570c;
import com.bumptech.glide.load.data.C3575c;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.p300t.C4024f;
import com.bumptech.glide.p300t.C4030k;
import com.bumptech.glide.p300t.p301l.C4040b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.q.d.c */
/* loaded from: classes.dex */
public class C3836c implements AbstractC3618m<Bitmap> {

    /* renamed from: a */
    public static final C3612i<Integer> f14721a = C3612i.m14839f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: b */
    public static final C3612i<Bitmap.CompressFormat> f14722b = C3612i.m14840e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: c */
    private final AbstractC3627b f14723c;

    public C3836c(AbstractC3627b abstractC3627b) {
        this.f14723c = abstractC3627b;
    }

    /* renamed from: d */
    private Bitmap.CompressFormat m14436d(Bitmap bitmap, C3615j c3615j) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c3615j.m14837b(f14722b);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.AbstractC3618m
    /* renamed from: b */
    public EnumC3570c mo14283b(C3615j c3615j) {
        return EnumC3570c.TRANSFORMED;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0066, code lost:
        if (r6 != null) goto L14;
     */
    @Override // com.bumptech.glide.load.AbstractC3571d
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo14284a(AbstractC3731v<Bitmap> abstractC3731v, File file, C3615j c3615j) {
        FileOutputStream fileOutputStream;
        Bitmap bitmap = abstractC3731v.get();
        Bitmap.CompressFormat m14436d = m14436d(bitmap, c3615j);
        C4040b.m13833c("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), m14436d);
        try {
            long m13888b = C4024f.m13888b();
            int intValue = ((Integer) c3615j.m14837b(f14721a)).intValue();
            boolean z = false;
            C3575c c3575c = null;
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
                c3575c = this.f14723c != null ? new C3575c(fileOutputStream, this.f14723c) : fileOutputStream;
                bitmap.compress(m14436d, intValue, c3575c);
                c3575c.close();
                z = true;
            } catch (IOException e2) {
                e = e2;
                c3575c = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
            } catch (Throwable th2) {
                th = th2;
                c3575c = fileOutputStream;
                if (c3575c != null) {
                    try {
                        c3575c.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
            try {
                c3575c.close();
            } catch (IOException unused2) {
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + m14436d + " of size " + C4030k.m13863h(bitmap) + " in " + C4024f.m13889a(m13888b) + ", options format: " + c3615j.m14837b(f14722b) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                return z;
            }
        } finally {
            C4040b.m13832d();
        }
    }
}
