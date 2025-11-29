package c.d.a.a.j;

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

/* compiled from: BackGroudSeletor.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static int[] f2771a = {16842910, 16842919};

    /* renamed from: b  reason: collision with root package name */
    static int[] f2772b = {16842910};

    /* renamed from: c  reason: collision with root package name */
    static int[] f2773c = new int[0];

    private a() {
    }

    public static StateListDrawable a(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f2771a, drawable2);
        stateListDrawable.addState(f2772b, drawable);
        stateListDrawable.addState(f2773c, drawable);
        return stateListDrawable;
    }

    public static InputStream a(InputStream inputStream) {
        return null;
    }

    public static StateListDrawable b(String[] strArr, Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable c2 = c(strArr[0], context);
        stateListDrawable.addState(f2771a, c(strArr[1], context));
        stateListDrawable.addState(f2772b, c2);
        stateListDrawable.addState(f2773c, c2);
        return stateListDrawable;
    }

    public static Drawable c(String str, Context context) {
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

    public static ColorStateList a(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{16842919, 16842910}, new int[]{16842910, 16842908}, new int[]{16842910}, new int[]{16842908}, new int[]{16842909}, new int[0]}, new int[]{i2, i2, i, i2, i2, i});
    }

    public static Bitmap b(String str, Context context) {
        try {
            return BitmapFactory.decodeStream(context.getAssets().open("image/" + str + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static StateListDrawable a(String[] strArr, Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        NinePatchDrawable a2 = a(strArr[0], context);
        stateListDrawable.addState(f2771a, a(strArr[1], context));
        stateListDrawable.addState(f2772b, a2);
        stateListDrawable.addState(f2773c, a2);
        return stateListDrawable;
    }

    public static NinePatchDrawable a(String str, Context context) {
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
