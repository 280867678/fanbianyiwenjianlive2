package com.huxq17.floatball.libarary.p267c;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.StateListDrawable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.huxq17.floatball.libarary.c.a */
/* loaded from: classes2.dex */
public class BackGroudSeletor {

    /* renamed from: a */
    static int[] f26590a = {16842910, 16842919};

    /* renamed from: b */
    static int[] f26591b = {16842910};

    /* renamed from: c */
    static int[] f26592c = new int[0];

    /* renamed from: a */
    public static InputStream m14793a(InputStream inputStream) {
        return null;
    }

    private BackGroudSeletor() {
    }

    /* renamed from: a */
    public static StateListDrawable m14791a(String[] strArr, Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable b = m14790b(strArr[0], context);
        stateListDrawable.addState(f26590a, m14790b(strArr[1], context));
        stateListDrawable.addState(f26591b, b);
        stateListDrawable.addState(f26592c, b);
        return stateListDrawable;
    }

    /* renamed from: a */
    public static StateListDrawable m14794a(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f26590a, drawable2);
        stateListDrawable.addState(f26591b, drawable);
        stateListDrawable.addState(f26592c, drawable);
        return stateListDrawable;
    }

    /* renamed from: a */
    public static ColorStateList m14795a(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{16842919, 16842910}, new int[]{16842910, 16842908}, new int[]{16842910}, new int[]{16842908}, new int[]{16842909}, new int[0]}, new int[]{i2, i2, i, i2, i2, i});
    }

    /* renamed from: b */
    public static StateListDrawable m14789b(String[] strArr, Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        NinePatchDrawable c = m14788c(strArr[0], context);
        stateListDrawable.addState(f26590a, m14788c(strArr[1], context));
        stateListDrawable.addState(f26591b, c);
        stateListDrawable.addState(f26592c, c);
        return stateListDrawable;
    }

    /* renamed from: a */
    public static Bitmap m14792a(String str, Context context) {
        try {
            return BitmapFactory.decodeStream(context.getAssets().open("image/" + str + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static Drawable m14790b(String str, Context context) {
        IOException e;
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeStream(context.getAssets().open("image/" + str + ".png"));
            try {
                return new BitmapDrawable(bitmap);
            } catch (IOException e2) {
                e = e2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                e.printStackTrace();
                return null;
            }
        } catch (IOException e3) {
            e = e3;
            bitmap = null;
        }
    }

    /* renamed from: c */
    public static NinePatchDrawable m14788c(String str, Context context) {
        try {
            AssetManager assets = context.getAssets();
            Bitmap decodeStream = BitmapFactory.decodeStream(assets.open("image/" + str + ".9.png"));
            byte[] ninePatchChunk = decodeStream.getNinePatchChunk();
            if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                return new NinePatchDrawable(context.getResources(), decodeStream, ninePatchChunk, new Rect(), null);
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
