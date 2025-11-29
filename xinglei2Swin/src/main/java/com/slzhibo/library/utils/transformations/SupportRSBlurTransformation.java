package com.slzhibo.library.utils.transformations;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

public class SupportRSBlurTransformation extends BitmapTransformation {
    private static int DEFAULT_DOWN_SAMPLING = 1;
    private static final String ID = "com.slzhibo.library.utils.transformations.SupportRSBlurTransformation.1";
    private static int MAX_RADIUS = 25;
    private static final int VERSION = 1;
    private int radius;
    private int sampling;

    public SupportRSBlurTransformation() {
        this(MAX_RADIUS, DEFAULT_DOWN_SAMPLING);
    }

    public SupportRSBlurTransformation(int i) {
        this(i, DEFAULT_DOWN_SAMPLING);
    }

    public SupportRSBlurTransformation(int i, int i2) {
        this.radius = i;
        this.sampling = i2;
    }

    protected android.graphics.Bitmap transform(@androidx.annotation.NonNull android.content.Context r3, @androidx.annotation.NonNull com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool r4, @androidx.annotation.NonNull android.graphics.Bitmap r5, int r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r6 = r5.getWidth();
        r7 = r5.getHeight();
        r0 = r2.sampling;
        r6 = r6 / r0;
        r7 = r7 / r0;
        r0 = android.graphics.Bitmap.Config.ARGB_8888;
        r4 = r4.get(r6, r7, r0);
        r6 = new android.graphics.Canvas;
        r6.<init>(r4);
        r7 = r2.sampling;
        r0 = (float) r7;
        r1 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r0 = r1 / r0;
        r7 = (float) r7;
        r1 = r1 / r7;
        r6.scale(r0, r1);
        r7 = new android.graphics.Paint;
        r7.<init>();
        r0 = 2;
        r7.setFlags(r0);
        r0 = 0;
        r6.drawBitmap(r5, r0, r0, r7);
        r5 = android.os.Build.VERSION.SDK_INT;
        r6 = 1;
        r7 = 18;
        if (r5 < r7) goto L_0x004c;
    L_0x0037:
        r5 = r2.radius;	 Catch:{ NoClassDefFoundError -> 0x0045, RuntimeException -> 0x003e }
        r3 = com.slzhibo.library.utils.transformations.internal.SupportRSBlur.blur(r3, r4, r5);	 Catch:{ NoClassDefFoundError -> 0x0045, RuntimeException -> 0x003e }
        goto L_0x0052;
    L_0x003e:
        r3 = r2.radius;
        r3 = com.slzhibo.library.utils.transformations.internal.FastBlur.blur(r4, r3, r6);
        goto L_0x0052;
    L_0x0045:
        r5 = r2.radius;
        r3 = com.slzhibo.library.utils.transformations.internal.RSBlur.blur(r3, r4, r5);
        goto L_0x0052;
    L_0x004c:
        r3 = r2.radius;
        r3 = com.slzhibo.library.utils.transformations.internal.FastBlur.blur(r4, r3, r6);
    L_0x0052:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.transformations.SupportRSBlurTransformation.transform(android.content.Context, com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool, android.graphics.Bitmap, int, int):android.graphics.Bitmap");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SupportRSBlurTransformation(radius=");
        stringBuilder.append(this.radius);
        stringBuilder.append(", sampling=");
        stringBuilder.append(this.sampling);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof SupportRSBlurTransformation) {
            SupportRSBlurTransformation supportRSBlurTransformation = (SupportRSBlurTransformation) obj;
            if (supportRSBlurTransformation.radius == this.radius && supportRSBlurTransformation.sampling == this.sampling) {
                return true;
            }
        }
        return null;
    }

    public int hashCode() {
        return (ID.hashCode() + (this.radius * 1000)) + (this.sampling * 10);
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ID);
        stringBuilder.append(this.radius);
        stringBuilder.append(this.sampling);
        messageDigest.update(stringBuilder.toString().getBytes(Key.CHARSET));
    }
}
