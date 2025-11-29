package com;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import arm.c5;
import arm.e5;
import arm.f5;
import arm.i5;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: ۖۢۢۢۢۢۖۢۖۢۖۢۢۖۢۢۢۢۖۢۖۖۢۖۖۖۖۖۖۢ */
/* renamed from: com.bo */
/* loaded from: classes6.dex */
public class EnumC3721bo extends Enum<c5> {
    public static final EnumC3721bo NULL;

    /* renamed from: a */
    public static final /* synthetic */ EnumC3721bo[] f11126a;
    public static final EnumC3721bo NinePatch = new C3722bp("NinePatch", 0);
    public static final EnumC3721bo RawNinePatch = new EnumC3721bo("RawNinePatch", 1) { // from class: com.bq
        /* renamed from: a */
        public final void m57883a(float f, ArrayList<e5> arrayList) {
            Iterator<e5> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C4532dm next = it2.next();
                next.start = Math.round(next.start * f);
                next.stop = Math.round(next.stop * f);
            }
        }

        @Override // com.EnumC3721bo
        public C5164fv createChunk(Bitmap bitmap) {
            try {
                return C5164fv.createChunkFromRawBitmap(bitmap, false);
            } catch (i5 unused) {
                return C5164fv.createEmptyChunk();
            } catch (f5 unused2) {
                return C5164fv.createEmptyChunk();
            }
        }

        @Override // com.EnumC3721bo
        public Bitmap modifyBitmap(Resources resources, Bitmap bitmap, C5164fv fvVar) {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 1, 1, bitmap.getWidth() - 2, bitmap.getHeight() - 2);
            int i = resources.getDisplayMetrics().densityDpi;
            float density = i / bitmap.getDensity();
            if (density == 1.0f) {
                return createBitmap;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, Math.round(createBitmap.getWidth() * density), Math.round(createBitmap.getHeight() * density), true);
            createScaledBitmap.setDensity(i);
            fvVar.padding = new Rect(Math.round(fvVar.padding.left * density), Math.round(fvVar.padding.top * density), Math.round(fvVar.padding.right * density), Math.round(fvVar.padding.bottom * density));
            m57883a(density, fvVar.xDivs);
            m57883a(density, fvVar.yDivs);
            return createScaledBitmap;
        }
    };
    public static final EnumC3721bo PlainImage = new EnumC3721bo("PlainImage", 2) { // from class: com.br
        @Override // com.EnumC3721bo
        public C5164fv createChunk(Bitmap bitmap) {
            return C5164fv.createEmptyChunk();
        }
    };

    static {
        EnumC3721bo bsVar = new EnumC3721bo("NULL", 3) { // from class: com.bs
            @Override // com.EnumC3721bo
            public NinePatchDrawable createNinePatchDrawable(Resources resources, Bitmap bitmap, String str) {
                return null;
            }
        };
        NULL = bsVar;
        f11126a = new EnumC3721bo[]{NinePatch, RawNinePatch, PlainImage, bsVar};
    }

    public /* synthetic */ EnumC3721bo(String str, int i, C3722bp bpVar) {
    }

    public static EnumC3721bo determineBitmapType(Bitmap bitmap) {
        if (bitmap == null) {
            return NULL;
        }
        byte[] ninePatchChunk = bitmap.getNinePatchChunk();
        return (ninePatchChunk == null || !NinePatch.isNinePatchChunk(ninePatchChunk)) ? C5164fv.isRawNinePatchBitmap(bitmap) ? RawNinePatch : PlainImage : NinePatch;
    }

    public static NinePatchDrawable getNinePatchDrawable(Resources resources, Bitmap bitmap, String str) {
        return determineBitmapType(bitmap).createNinePatchDrawable(resources, bitmap, str);
    }

    public static EnumC3721bo valueOf(String str) {
        return (EnumC3721bo) Enum.valueOf(EnumC3721bo.class, str);
    }

    public static EnumC3721bo[] values() {
        return (EnumC3721bo[]) f11126a.clone();
    }

    public C5164fv createChunk(Bitmap bitmap) {
        return C5164fv.createEmptyChunk();
    }

    public NinePatchDrawable createNinePatchDrawable(Resources resources, Bitmap bitmap, String str) {
        C5164fv createChunk = createChunk(bitmap);
        return new NinePatchDrawable(resources, modifyBitmap(resources, bitmap, createChunk), createChunk.toBytes(), createChunk.padding, str);
    }

    public Bitmap modifyBitmap(Resources resources, Bitmap bitmap, C5164fv fvVar) {
        return bitmap;
    }
}
