package com.luck.picture.lib.widget.longimage;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;

public class SkiaImageRegionDecoder implements ImageRegionDecoder {
    private static final String ASSET_PREFIX = "file:///android_asset/";
    private static final String FILE_PREFIX = "file://";
    private static final String RESOURCE_PREFIX = "android.resource://";
    private BitmapRegionDecoder decoder;
    private final Object decoderLock = new Object();

    public android.graphics.Point init(android.content.Context r8, android.net.Uri r9) throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r9.toString();
        r1 = "android.resource://";
        r1 = r0.startsWith(r1);
        r2 = 1;
        r3 = 0;
        if (r1 == 0) goto L_0x0076;
    L_0x000e:
        r0 = r9.getAuthority();
        r1 = r8.getPackageName();
        r1 = r1.equals(r0);
        if (r1 == 0) goto L_0x0021;
    L_0x001c:
        r1 = r8.getResources();
        goto L_0x0029;
    L_0x0021:
        r1 = r8.getPackageManager();
        r1 = r1.getResourcesForApplication(r0);
    L_0x0029:
        r9 = r9.getPathSegments();
        r4 = r9.size();
        r5 = 2;
        if (r4 != r5) goto L_0x004d;
    L_0x0034:
        r5 = r9.get(r3);
        r5 = (java.lang.String) r5;
        r6 = "drawable";
        r5 = r5.equals(r6);
        if (r5 == 0) goto L_0x004d;
    L_0x0042:
        r9 = r9.get(r2);
        r9 = (java.lang.String) r9;
        r9 = r1.getIdentifier(r9, r6, r0);
        goto L_0x0067;
    L_0x004d:
        if (r4 != r2) goto L_0x0066;
    L_0x004f:
        r0 = r9.get(r3);
        r0 = (java.lang.CharSequence) r0;
        r0 = android.text.TextUtils.isDigitsOnly(r0);
        if (r0 == 0) goto L_0x0066;
    L_0x005b:
        r9 = r9.get(r3);	 Catch:{ NumberFormatException -> 0x0066 }
        r9 = (java.lang.String) r9;	 Catch:{ NumberFormatException -> 0x0066 }
        r9 = java.lang.Integer.parseInt(r9);	 Catch:{ NumberFormatException -> 0x0066 }
        goto L_0x0067;
    L_0x0066:
        r9 = 0;
    L_0x0067:
        r8 = r8.getResources();
        r8 = r8.openRawResource(r9);
        r8 = android.graphics.BitmapRegionDecoder.newInstance(r8, r3);
        r7.decoder = r8;
        goto L_0x00bb;
    L_0x0076:
        r1 = "file:///android_asset/";
        r1 = r0.startsWith(r1);
        if (r1 == 0) goto L_0x0093;
    L_0x007e:
        r9 = 22;
        r9 = r0.substring(r9);
        r8 = r8.getAssets();
        r8 = r8.open(r9, r2);
        r8 = android.graphics.BitmapRegionDecoder.newInstance(r8, r3);
        r7.decoder = r8;
        goto L_0x00bb;
    L_0x0093:
        r1 = "file://";
        r1 = r0.startsWith(r1);
        if (r1 == 0) goto L_0x00a7;
    L_0x009b:
        r8 = 7;
        r8 = r0.substring(r8);
        r8 = android.graphics.BitmapRegionDecoder.newInstance(r8, r3);
        r7.decoder = r8;
        goto L_0x00bb;
    L_0x00a7:
        r0 = 0;
        r8 = r8.getContentResolver();	 Catch:{ all -> 0x00cd }
        r0 = r8.openInputStream(r9);	 Catch:{ all -> 0x00cd }
        r8 = android.graphics.BitmapRegionDecoder.newInstance(r0, r3);	 Catch:{ all -> 0x00cd }
        r7.decoder = r8;	 Catch:{ all -> 0x00cd }
        if (r0 == 0) goto L_0x00bb;
    L_0x00b8:
        r0.close();	 Catch:{ Exception -> 0x00bb }
    L_0x00bb:
        r8 = new android.graphics.Point;
        r9 = r7.decoder;
        r9 = r9.getWidth();
        r0 = r7.decoder;
        r0 = r0.getHeight();
        r8.<init>(r9, r0);
        return r8;
    L_0x00cd:
        r8 = move-exception;
        if (r0 == 0) goto L_0x00d3;
    L_0x00d0:
        r0.close();	 Catch:{ Exception -> 0x00d3 }
    L_0x00d3:
        throw r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.widget.longimage.SkiaImageRegionDecoder.init(android.content.Context, android.net.Uri):android.graphics.Point");
    }

    public Bitmap decodeRegion(Rect rect, int i) {
        synchronized (this.decoderLock) {
            Options options = new Options();
            options.inSampleSize = i;
            options.inPreferredConfig = Config.RGB_565;
            rect = this.decoder.decodeRegion(rect, options);
            if (rect != null) {
            } else {
                throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
            }
        }
        return rect;
    }

    public boolean isReady() {
        BitmapRegionDecoder bitmapRegionDecoder = this.decoder;
        return (bitmapRegionDecoder == null || bitmapRegionDecoder.isRecycled()) ? false : true;
    }

    public void recycle() {
        this.decoder.recycle();
    }
}
