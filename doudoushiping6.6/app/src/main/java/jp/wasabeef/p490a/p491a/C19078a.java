package jp.wasabeef.p490a.p491a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.renderscript.RSRuntimeException;
import android.view.View;
import java.lang.reflect.Array;

/* renamed from: jp.wasabeef.a.a.a */
/* loaded from: classes.dex */
public class C19078a {
    /* renamed from: a */
    public static Bitmap m14642a(View view, C19079b bVar) {
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        view.setDrawingCacheQuality(524288);
        Bitmap drawingCache = view.getDrawingCache();
        Bitmap a = m14644a(view.getContext(), drawingCache, bVar);
        drawingCache.recycle();
        return a;
    }

    /* renamed from: a */
    public static Bitmap m14644a(Context context, Bitmap bitmap, C19079b bVar) {
        Bitmap a;
        int i = bVar.f59620c / bVar.f59623f;
        int i2 = bVar.f59621d / bVar.f59623f;
        if (C19084d.m14614a(i, i2)) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(1.0f / bVar.f59623f, 1.0f / bVar.f59623f);
        Paint paint = new Paint();
        paint.setFlags(3);
        paint.setColorFilter(new PorterDuffColorFilter(bVar.f59624g, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                a = m14645a(context, createBitmap, bVar.f59622e);
            } catch (RSRuntimeException unused) {
                a = m14643a(createBitmap, bVar.f59622e, true);
            }
        } else {
            a = m14643a(createBitmap, bVar.f59622e, true);
        }
        if (bVar.f59623f == 1) {
            return a;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(a, bVar.f59620c, bVar.f59621d, true);
        a.recycle();
        return createScaledBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    @android.annotation.TargetApi(18)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Bitmap m14645a(android.content.Context r4, android.graphics.Bitmap r5, int r6) throws android.renderscript.RSRuntimeException {
        /*
            r0 = 0
            android.renderscript.RenderScript r4 = android.renderscript.RenderScript.create(r4)     // Catch: java.lang.Throwable -> L50
            android.renderscript.RenderScript$RSMessageHandler r1 = new android.renderscript.RenderScript$RSMessageHandler     // Catch: java.lang.Throwable -> L4d
            r1.<init>()     // Catch: java.lang.Throwable -> L4d
            r4.setMessageHandler(r1)     // Catch: java.lang.Throwable -> L4d
            android.renderscript.Allocation$MipmapControl r1 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: java.lang.Throwable -> L4d
            r2 = 1
            android.renderscript.Allocation r1 = android.renderscript.Allocation.createFromBitmap(r4, r5, r1, r2)     // Catch: java.lang.Throwable -> L4d
            android.renderscript.Type r2 = r1.getType()     // Catch: java.lang.Throwable -> L4a
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createTyped(r4, r2)     // Catch: java.lang.Throwable -> L4a
            android.renderscript.Element r3 = android.renderscript.Element.U8_4(r4)     // Catch: java.lang.Throwable -> L46
            android.renderscript.ScriptIntrinsicBlur r0 = android.renderscript.ScriptIntrinsicBlur.create(r4, r3)     // Catch: java.lang.Throwable -> L46
            r0.setInput(r1)     // Catch: java.lang.Throwable -> L46
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L46
            r0.setRadius(r6)     // Catch: java.lang.Throwable -> L46
            r0.forEach(r2)     // Catch: java.lang.Throwable -> L46
            r2.copyTo(r5)     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L36
            r4.destroy()
        L36:
            if (r1 == 0) goto L3b
            r1.destroy()
        L3b:
            if (r2 == 0) goto L40
            r2.destroy()
        L40:
            if (r0 == 0) goto L45
            r0.destroy()
        L45:
            return r5
        L46:
            r5 = move-exception
            r6 = r0
            r0 = r2
            goto L54
        L4a:
            r5 = move-exception
            r6 = r0
            goto L54
        L4d:
            r5 = move-exception
            r6 = r0
            goto L53
        L50:
            r5 = move-exception
            r4 = r0
            r6 = r4
        L53:
            r1 = r6
        L54:
            if (r4 == 0) goto L59
            r4.destroy()
        L59:
            if (r1 == 0) goto L5e
            r1.destroy()
        L5e:
            if (r0 == 0) goto L63
            r0.destroy()
        L63:
            if (r6 == 0) goto L68
            r6.destroy()
        L68:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jp.wasabeef.p490a.p491a.C19078a.m14645a(android.content.Context, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    /* renamed from: a */
    private static Bitmap m14643a(Bitmap bitmap, int i, boolean z) {
        int[] iArr;
        int i2 = i;
        Bitmap copy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i2 < 1) {
            return null;
        }
        int width = copy.getWidth();
        int height = copy.getHeight();
        int i3 = width * height;
        int[] iArr2 = new int[i3];
        copy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i4 = width - 1;
        int i5 = height - 1;
        int i6 = i2 + i2 + 1;
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[i3];
        int[] iArr5 = new int[i3];
        int[] iArr6 = new int[Math.max(width, height)];
        int i7 = (i6 + 1) >> 1;
        int i8 = i7 * i7;
        int i9 = i8 * 256;
        int[] iArr7 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr7[i10] = i10 / i8;
        }
        int[][] iArr8 = (int[][]) Array.newInstance(int.class, i6, 3);
        int i11 = i2 + 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < height; i14++) {
            copy = copy;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = -i2; i24 <= i2; i24++) {
                i5 = i5;
                height = height;
                int i25 = iArr2[i12 + Math.min(i4, Math.max(i24, 0))];
                int[] iArr9 = iArr8[i24 + i2];
                iArr9[0] = (i25 & 16711680) >> 16;
                iArr9[1] = (i25 & 65280) >> 8;
                iArr9[2] = i25 & 255;
                int abs = i11 - Math.abs(i24);
                i15 += iArr9[0] * abs;
                i16 += iArr9[1] * abs;
                i17 += iArr9[2] * abs;
                if (i24 > 0) {
                    i21 += iArr9[0];
                    i22 += iArr9[1];
                    i23 += iArr9[2];
                } else {
                    i18 += iArr9[0];
                    i19 += iArr9[1];
                    i20 += iArr9[2];
                }
            }
            i5 = i5;
            height = height;
            int i26 = i2;
            int i27 = 0;
            while (i27 < width) {
                iArr3[i12] = iArr7[i15];
                iArr4[i12] = iArr7[i16];
                iArr5[i12] = iArr7[i17];
                int i28 = i15 - i18;
                int i29 = i16 - i19;
                int i30 = i17 - i20;
                int[] iArr10 = iArr8[((i26 - i2) + i6) % i6];
                int i31 = i18 - iArr10[0];
                int i32 = i19 - iArr10[1];
                int i33 = i20 - iArr10[2];
                if (i14 == 0) {
                    iArr = iArr7;
                    iArr6[i27] = Math.min(i27 + i2 + 1, i4);
                } else {
                    iArr = iArr7;
                }
                int i34 = iArr2[i13 + iArr6[i27]];
                iArr10[0] = (i34 & 16711680) >> 16;
                iArr10[1] = (i34 & 65280) >> 8;
                iArr10[2] = i34 & 255;
                int i35 = i21 + iArr10[0];
                int i36 = i22 + iArr10[1];
                int i37 = i23 + iArr10[2];
                i15 = i28 + i35;
                i16 = i29 + i36;
                i17 = i30 + i37;
                i26 = (i26 + 1) % i6;
                int[] iArr11 = iArr8[i26 % i6];
                i18 = i31 + iArr11[0];
                i19 = i32 + iArr11[1];
                i20 = i33 + iArr11[2];
                i21 = i35 - iArr11[0];
                i22 = i36 - iArr11[1];
                i23 = i37 - iArr11[2];
                i12++;
                i27++;
                iArr7 = iArr;
            }
            i13 += width;
        }
        Bitmap bitmap2 = copy;
        int i38 = i5;
        int i39 = height;
        int[] iArr12 = iArr7;
        int i40 = 0;
        while (i40 < width) {
            int i41 = -i2;
            int i42 = i41 * width;
            int i43 = 0;
            int i44 = 0;
            int i45 = 0;
            int i46 = 0;
            int i47 = 0;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            while (i41 <= i2) {
                iArr6 = iArr6;
                int max = Math.max(0, i42) + i40;
                int[] iArr13 = iArr8[i41 + i2];
                iArr13[0] = iArr3[max];
                iArr13[1] = iArr4[max];
                iArr13[2] = iArr5[max];
                int abs2 = i11 - Math.abs(i41);
                i43 += iArr3[max] * abs2;
                i44 += iArr4[max] * abs2;
                i45 += iArr5[max] * abs2;
                if (i41 > 0) {
                    i49 += iArr13[0];
                    i50 += iArr13[1];
                    i51 += iArr13[2];
                } else {
                    i46 += iArr13[0];
                    i47 += iArr13[1];
                    i48 += iArr13[2];
                }
                int i52 = i38;
                if (i41 < i52) {
                    i42 += width;
                }
                i41++;
                i38 = i52;
            }
            int[] iArr14 = iArr6;
            int i53 = i38;
            int i54 = i40;
            int i55 = i50;
            int i56 = i51;
            int i57 = 0;
            int i58 = i2;
            int i59 = i49;
            int i60 = i48;
            int i61 = i47;
            int i62 = i46;
            int i63 = i45;
            int i64 = i44;
            int i65 = i43;
            int i66 = i39;
            while (i57 < i66) {
                iArr2[i54] = (iArr2[i54] & (-16777216)) | (iArr12[i65] << 16) | (iArr12[i64] << 8) | iArr12[i63];
                int i67 = i65 - i62;
                int i68 = i64 - i61;
                int i69 = i63 - i60;
                int[] iArr15 = iArr8[((i58 - i2) + i6) % i6];
                int i70 = i62 - iArr15[0];
                int i71 = i61 - iArr15[1];
                int i72 = i60 - iArr15[2];
                if (i40 == 0) {
                    iArr14[i57] = Math.min(i57 + i11, i53) * width;
                }
                int i73 = iArr14[i57] + i40;
                iArr15[0] = iArr3[i73];
                iArr15[1] = iArr4[i73];
                iArr15[2] = iArr5[i73];
                int i74 = i59 + iArr15[0];
                int i75 = i55 + iArr15[1];
                int i76 = i56 + iArr15[2];
                i65 = i67 + i74;
                i64 = i68 + i75;
                i63 = i69 + i76;
                i58 = (i58 + 1) % i6;
                int[] iArr16 = iArr8[i58];
                i62 = i70 + iArr16[0];
                i61 = i71 + iArr16[1];
                i60 = i72 + iArr16[2];
                i59 = i74 - iArr16[0];
                i55 = i75 - iArr16[1];
                i56 = i76 - iArr16[2];
                i54 += width;
                i57++;
                i2 = i;
            }
            i40++;
            i2 = i;
            i38 = i53;
            i39 = i66;
            iArr6 = iArr14;
        }
        bitmap2.setPixels(iArr2, 0, width, 0, 0, width, i39);
        return bitmap2;
    }
}
