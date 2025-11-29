package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

public class CropTransformation extends BitmapTransformation {
    private static final String ID = "com.slzhibo.library.utils.transformations.CropTransformation.1";
    private static final int VERSION = 1;
    private CropType cropType;
    private int height;
    private int width;

    /* renamed from: com.slzhibo.library.utils.transformations.CropTransformation$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$utils$transformations$CropTransformation$CropType = new int[CropType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.slzhibo.library.utils.transformations.CropTransformation.CropType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$utils$transformations$CropTransformation$CropType = r0;
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$CropTransformation$CropType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.utils.transformations.CropTransformation.CropType.TOP;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$CropTransformation$CropType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.utils.transformations.CropTransformation.CropType.CENTER;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$utils$transformations$CropTransformation$CropType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.utils.transformations.CropTransformation.CropType.BOTTOM;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.transformations.CropTransformation.1.<clinit>():void");
        }
    }

    public enum CropType {
        TOP,
        CENTER,
        BOTTOM
    }

    public CropTransformation(int i, int i2) {
        this(i, i2, CropType.CENTER);
    }

    public CropTransformation(int i, int i2, CropType cropType) {
        this.cropType = CropType.CENTER;
        this.width = i;
        this.height = i2;
        this.cropType = cropType;
    }

    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        context = this.width;
        if (context == null) {
            context = bitmap.getWidth();
        }
        this.width = context;
        context = this.height;
        if (context == null) {
            context = bitmap.getHeight();
        }
        this.height = context;
        context = bitmapPool.get(this.width, this.height, bitmap.getConfig() != null ? bitmap.getConfig() : Config.ARGB_8888);
        context.setHasAlpha(true);
        bitmapPool = Math.max(((float) this.width) / ((float) bitmap.getWidth()), ((float) this.height) / ((float) bitmap.getHeight()));
        i = ((float) bitmap.getWidth()) * bitmapPool;
        bitmapPool *= (float) bitmap.getHeight();
        i2 = (((float) this.width) - i) / 1073741824;
        float top = getTop(bitmapPool);
        new Canvas(context).drawBitmap(bitmap, null, new RectF(i2, top, i + i2, bitmapPool + top), null);
        return context;
    }

    private float getTop(float f) {
        int i = AnonymousClass1.$SwitchMap$com$slzhibo$library$utils$transformations$CropTransformation$CropType[this.cropType.ordinal()];
        if (i == 1) {
            return 0.0f;
        }
        if (i == 2) {
            return (((float) this.height) - f) / 2.0f;
        }
        if (i != 3) {
            return 0.0f;
        }
        return ((float) this.height) - f;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CropTransformation(width=");
        stringBuilder.append(this.width);
        stringBuilder.append(", height=");
        stringBuilder.append(this.height);
        stringBuilder.append(", cropType=");
        stringBuilder.append(this.cropType);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof CropTransformation) {
            CropTransformation cropTransformation = (CropTransformation) obj;
            if (cropTransformation.width == this.width && cropTransformation.height == this.height && cropTransformation.cropType == this.cropType) {
                return true;
            }
        }
        return null;
    }

    public int hashCode() {
        return ((ID.hashCode() + (this.width * 100000)) + (this.height * 1000)) + (this.cropType.ordinal() * 10);
    }

    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ID);
        stringBuilder.append(this.width);
        stringBuilder.append(this.height);
        stringBuilder.append(this.cropType);
        messageDigest.update(stringBuilder.toString().getBytes(Key.CHARSET));
    }
}
