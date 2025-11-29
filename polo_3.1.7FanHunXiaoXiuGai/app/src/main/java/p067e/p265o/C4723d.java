package p067e.p265o;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.support.graphics.drawable.VectorDrawableCompat;
import android.util.TypedValue;
import com.like.IconType;
import com.like.view.R$drawable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Utils.java */
/* renamed from: e.o.d */
/* loaded from: classes.dex */
public class C4723d {
    /* renamed from: a */
    public static double m4914a(double d, double d2, double d3) {
        return Math.min(Math.max(d, d2), d3);
    }

    /* renamed from: a */
    public static double m4913a(double d, double d2, double d3, double d4, double d5) {
        return d4 + (((d - d2) / (d3 - d2)) * (d5 - d4));
    }

    /* renamed from: a */
    public static List<Icon> m4915a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Icon(R$drawable.heart_on, R$drawable.heart_off, IconType.Heart));
        arrayList.add(new Icon(R$drawable.star_on, R$drawable.star_off, IconType.Star));
        arrayList.add(new Icon(R$drawable.thumb_on, R$drawable.thumb_off, IconType.Thumb));
        return arrayList;
    }

    /* renamed from: a */
    public static Drawable m4911a(Context context, Drawable drawable, int i, int i2) {
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(m4910a(drawable, i, i2), i, i2, true));
    }

    /* renamed from: a */
    public static Bitmap m4910a(Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof VectorDrawableCompat) {
            return m4908a((VectorDrawableCompat) drawable, i, i2);
        }
        if (drawable instanceof VectorDrawable) {
            return m4909a((VectorDrawable) drawable, i, i2);
        }
        throw new IllegalArgumentException("Unsupported drawable type");
    }

    @TargetApi(21)
    /* renamed from: a */
    public static Bitmap m4909a(VectorDrawable vectorDrawable, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m4908a(VectorDrawableCompat vectorDrawableCompat, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawableCompat.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawableCompat.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    public static float m4912a(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
