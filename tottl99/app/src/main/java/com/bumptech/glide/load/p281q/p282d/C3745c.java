package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3527m;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3479c;
import com.bumptech.glide.load.data.C3484c;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.p296t.C3933f;
import com.bumptech.glide.p296t.C3939k;
import com.bumptech.glide.p296t.p297l.C3949b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.q.d.c */
/* loaded from: classes.dex */
public class C3745c implements AbstractC3527m<Bitmap> {

    /* renamed from: a */
    public static final C3521i<Integer> f14542a = C3521i.m16026f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: b */
    public static final C3521i<Bitmap.CompressFormat> f14543b = C3521i.m16025e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: c */
    private final AbstractC3536b f14544c;

    public C3745c(AbstractC3536b abstractC3536b) {
        this.f14544c = abstractC3536b;
    }

    /* renamed from: d */
    private Bitmap.CompressFormat m16668d(Bitmap bitmap, C3524j c3524j) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c3524j.mo13002b(f14543b);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.AbstractC3527m
    /* renamed from: b */
    public EnumC3479c mo12839b(C3524j c3524j) {
        return EnumC3479c.TRANSFORMED;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0066, code lost:
        if (r6 != null) goto L14;
     */
    @Override // com.bumptech.glide.load.AbstractC3480d
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo12838a(AbstractC3640v<Bitmap> abstractC3640v, File file, C3524j c3524j) {
        FileOutputStream fileOutputStream;
        Bitmap bitmap = abstractC3640v.get();
        Bitmap.CompressFormat m16668d = m16668d(bitmap, c3524j);
        C3949b.m17480c("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), m16668d);
        try {
            long m17423b = C3933f.m17423b();
            int intValue = ((Integer) c3524j.mo13002b(f14542a)).intValue();
            boolean z = false;
            C3484c c3484c = null;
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
                c3484c = this.f14544c != null ? new C3484c(fileOutputStream, this.f14544c) : fileOutputStream;
                bitmap.compress(m16668d, intValue, c3484c);
                c3484c.close();
                z = true;
            } catch (IOException e2) {
                e = e2;
                c3484c = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
            } catch (Throwable th2) {
                th = th2;
                c3484c = fileOutputStream;
                if (c3484c != null) {
                    try {
                        c3484c.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
            try {
                c3484c.close();
            } catch (IOException unused2) {
                if (Log.isLoggable("BitmapEncoder", 2)) {
                    Log.v("BitmapEncoder", "Compressed with type: " + m16668d + " of size " + C3939k.m17448h(bitmap) + " in " + C3933f.m17422a(m17423b) + ", options format: " + c3524j.mo13002b(f14543b) + ", hasAlpha: " + bitmap.hasAlpha());
                }
                return z;
            }
        } finally {
            C3949b.m17481d();
        }
    }
}
