package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;

/* loaded from: classes.dex */
public class BitmapEncoder implements ResourceEncoder<Bitmap> {
    public static final String TAG = "BitmapEncoder";
    @Nullable
    public final ArrayPool arrayPool;
    public static final Option<Integer> COMPRESSION_QUALITY = Option.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final Option<Bitmap.CompressFormat> COMPRESSION_FORMAT = Option.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    public BitmapEncoder(@NonNull ArrayPool arrayPool) {
        this.arrayPool = arrayPool;
    }

    private Bitmap.CompressFormat getFormat(Bitmap bitmap, Options options) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) options.get(COMPRESSION_FORMAT);
        if (compressFormat != null) {
            return compressFormat;
        }
        if (bitmap.hasAlpha()) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    @NonNull
    public EncodeStrategy getEncodeStrategy(@NonNull Options options) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        if (r6 != null) goto L_0x004d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean encode(@android.support.annotation.NonNull com.bumptech.glide.load.engine.Resource<android.graphics.Bitmap> r9, @android.support.annotation.NonNull java.io.File r10, @android.support.annotation.NonNull com.bumptech.glide.load.Options r11) {
        /*
            r8 = this;
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r9 = r9.get()
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            android.graphics.Bitmap$CompressFormat r1 = r8.getFormat(r9, r11)
            int r2 = r9.getWidth()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r9.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "encode: [%dx%d] %s"
            com.bumptech.glide.util.pool.GlideTrace.beginSectionFormat(r4, r2, r3, r1)
            long r2 = com.bumptech.glide.util.LogTime.getLogTime()     // Catch: all -> 0x00c0
            com.bumptech.glide.load.Option<java.lang.Integer> r4 = com.bumptech.glide.load.resource.bitmap.BitmapEncoder.COMPRESSION_QUALITY     // Catch: all -> 0x00c0
            java.lang.Object r4 = r11.get(r4)     // Catch: all -> 0x00c0
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: all -> 0x00c0
            int r4 = r4.intValue()     // Catch: all -> 0x00c0
            r5 = 0
            r6 = 0
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: all -> 0x0057, IOException -> 0x0059
            r7.<init>(r10)     // Catch: all -> 0x0057, IOException -> 0x0059
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r10 = r8.arrayPool     // Catch: all -> 0x0051, IOException -> 0x0054
            if (r10 == 0) goto L_0x0045
            com.bumptech.glide.load.data.BufferedOutputStream r10 = new com.bumptech.glide.load.data.BufferedOutputStream     // Catch: all -> 0x0051, IOException -> 0x0054
            com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r6 = r8.arrayPool     // Catch: all -> 0x0051, IOException -> 0x0054
            r10.<init>(r7, r6)     // Catch: all -> 0x0051, IOException -> 0x0054
            r6 = r10
            goto L_0x0046
        L_0x0045:
            r6 = r7
        L_0x0046:
            r9.compress(r1, r4, r6)     // Catch: all -> 0x0057, IOException -> 0x0059
            r6.close()     // Catch: all -> 0x0057, IOException -> 0x0059
            r5 = 1
        L_0x004d:
            r6.close()     // Catch: IOException -> 0x0069, all -> 0x00c0
            goto L_0x0069
        L_0x0051:
            r9 = move-exception
            r6 = r7
            goto L_0x00ba
        L_0x0054:
            r10 = move-exception
            r6 = r7
            goto L_0x005a
        L_0x0057:
            r9 = move-exception
            goto L_0x00ba
        L_0x0059:
            r10 = move-exception
        L_0x005a:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: all -> 0x0057
            if (r4 == 0) goto L_0x0066
            java.lang.String r4 = "Failed to encode Bitmap"
            android.util.Log.d(r0, r4, r10)     // Catch: all -> 0x0057
        L_0x0066:
            if (r6 == 0) goto L_0x0069
            goto L_0x004d
        L_0x0069:
            r10 = 2
            boolean r10 = android.util.Log.isLoggable(r0, r10)     // Catch: all -> 0x00c0
            if (r10 == 0) goto L_0x00b6
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: all -> 0x00c0
            r10.<init>()     // Catch: all -> 0x00c0
            java.lang.String r4 = "Compressed with type: "
            r10.append(r4)     // Catch: all -> 0x00c0
            r10.append(r1)     // Catch: all -> 0x00c0
            java.lang.String r1 = " of size "
            r10.append(r1)     // Catch: all -> 0x00c0
            int r1 = com.bumptech.glide.util.Util.getBitmapByteSize(r9)     // Catch: all -> 0x00c0
            r10.append(r1)     // Catch: all -> 0x00c0
            java.lang.String r1 = " in "
            r10.append(r1)     // Catch: all -> 0x00c0
            double r1 = com.bumptech.glide.util.LogTime.getElapsedMillis(r2)     // Catch: all -> 0x00c0
            r10.append(r1)     // Catch: all -> 0x00c0
            java.lang.String r1 = ", options format: "
            r10.append(r1)     // Catch: all -> 0x00c0
            com.bumptech.glide.load.Option<android.graphics.Bitmap$CompressFormat> r1 = com.bumptech.glide.load.resource.bitmap.BitmapEncoder.COMPRESSION_FORMAT     // Catch: all -> 0x00c0
            java.lang.Object r11 = r11.get(r1)     // Catch: all -> 0x00c0
            r10.append(r11)     // Catch: all -> 0x00c0
            java.lang.String r11 = ", hasAlpha: "
            r10.append(r11)     // Catch: all -> 0x00c0
            boolean r9 = r9.hasAlpha()     // Catch: all -> 0x00c0
            r10.append(r9)     // Catch: all -> 0x00c0
            java.lang.String r9 = r10.toString()     // Catch: all -> 0x00c0
            android.util.Log.v(r0, r9)     // Catch: all -> 0x00c0
        L_0x00b6:
            com.bumptech.glide.util.pool.GlideTrace.endSection()
            return r5
        L_0x00ba:
            if (r6 == 0) goto L_0x00bf
            r6.close()     // Catch: IOException -> 0x00bf, all -> 0x00c0
        L_0x00bf:
            throw r9     // Catch: all -> 0x00c0
        L_0x00c0:
            r9 = move-exception
            com.bumptech.glide.util.pool.GlideTrace.endSection()
            goto L_0x00c6
        L_0x00c5:
            throw r9
        L_0x00c6:
            goto L_0x00c5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.BitmapEncoder.encode(com.bumptech.glide.load.engine.Resource, java.io.File, com.bumptech.glide.load.Options):boolean");
    }

    @Deprecated
    public BitmapEncoder() {
        this.arrayPool = null;
    }
}
