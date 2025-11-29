package com;

import android.graphics.Bitmap;
import arm.k7;
import arm.o7;

/* compiled from: ۢۖۖۢۢۢۖۖۖۖۢۖۖۢۖۖۢۖۖۖۖۢۢۖۖۖۖۢۖۖ */
/* renamed from: com.nU */
/* loaded from: classes6.dex */
public class C8534nU implements o7<Bitmap> {

    /* renamed from: b */
    public static final k7<Integer> f27539b = C7568hT.m44557a("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: c */
    public static final k7<Bitmap.CompressFormat> f27540c = new C7568hT("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, C7568hT.f25302e);

    /* renamed from: a */
    public final AbstractC7969js f27541a;

    public C8534nU(AbstractC7969js jsVar) {
        this.f27541a = jsVar;
    }

    /* renamed from: a */
    public EnumC4561eO m42191a(C7637iC iCVar) {
        return EnumC4561eO.TRANSFORMED;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
        if (r6 == null) goto L26;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m42190a(java.lang.Object r9, java.io.File r10, com.C7637iC r11) {
        /*
            r8 = this;
            com.aN r9 = (com.AbstractC2394aN) r9
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r9 = r9.mo67801d()
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            arm.k7<android.graphics.Bitmap$CompressFormat> r1 = com.C8534nU.f27540c
            java.lang.Object r1 = r11.m44261a(r1)
            android.graphics.Bitmap$CompressFormat r1 = (android.graphics.Bitmap.CompressFormat) r1
            if (r1 == 0) goto L15
            goto L20
        L15:
            boolean r1 = r9.hasAlpha()
            if (r1 == 0) goto L1e
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG
            goto L20
        L1e:
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG
        L20:
            r9.getWidth()
            r9.getHeight()
            long r2 = com.C11371qD.m33717a()     // Catch: java.lang.Throwable -> Lb3
            arm.k7<java.lang.Integer> r4 = com.C8534nU.f27539b     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r4 = r11.m44261a(r4)     // Catch: java.lang.Throwable -> Lb3
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> Lb3
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> Lb3
            r5 = 0
            r6 = 0
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            r7.<init>(r10)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            com.js r10 = r8.f27541a     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            if (r10 == 0) goto L4a
            com.nP r10 = new com.nP     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            com.js r6 = r8.f27541a     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            r10.<init>(r7, r6)     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            r6 = r10
            goto L4b
        L4a:
            r6 = r7
        L4b:
            r9.compress(r1, r4, r6)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            r6.close()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            r5 = 1
            goto L5f
        L53:
            r9 = move-exception
            goto Lad
        L55:
            r6 = r7
            goto L59
        L57:
            r9 = move-exception
            goto Lac
        L59:
            r10 = 3
            android.util.Log.isLoggable(r0, r10)     // Catch: java.lang.Throwable -> L57
            if (r6 == 0) goto L62
        L5f:
            r6.close()     // Catch: java.io.IOException -> L62 java.lang.Throwable -> Lb3
        L62:
            r10 = 2
            boolean r10 = android.util.Log.isLoggable(r0, r10)     // Catch: java.lang.Throwable -> Lb3
            if (r10 == 0) goto Lab
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb3
            r10.<init>()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = "Compressed with type: "
            r10.append(r0)     // Catch: java.lang.Throwable -> Lb3
            r10.append(r1)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = " of size "
            r10.append(r0)     // Catch: java.lang.Throwable -> Lb3
            int r0 = com.C12065tH.m31487a(r9)     // Catch: java.lang.Throwable -> Lb3
            r10.append(r0)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = " in "
            r10.append(r0)     // Catch: java.lang.Throwable -> Lb3
            double r0 = com.C11371qD.m33716a(r2)     // Catch: java.lang.Throwable -> Lb3
            r10.append(r0)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = ", options format: "
            r10.append(r0)     // Catch: java.lang.Throwable -> Lb3
            arm.k7<android.graphics.Bitmap$CompressFormat> r0 = com.C8534nU.f27540c     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r11 = r11.m44261a(r0)     // Catch: java.lang.Throwable -> Lb3
            r10.append(r11)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r11 = ", hasAlpha: "
            r10.append(r11)     // Catch: java.lang.Throwable -> Lb3
            boolean r9 = r9.hasAlpha()     // Catch: java.lang.Throwable -> Lb3
            r10.append(r9)     // Catch: java.lang.Throwable -> Lb3
            r10.toString()     // Catch: java.lang.Throwable -> Lb3
        Lab:
            return r5
        Lac:
            r7 = r6
        Lad:
            if (r7 == 0) goto Lb2
            r7.close()     // Catch: java.io.IOException -> Lb2 java.lang.Throwable -> Lb3
        Lb2:
            throw r9     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8534nU.m42190a(java.lang.Object, java.io.File, com.iC):boolean");
    }
}
