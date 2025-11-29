package e.f.a.e.c.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.io.IOException;

/* compiled from: BackGroudSeletor.java */
/* loaded from: classes.dex */
public class a {
    static {
        new int[1][0] = 16842910;
    }

    public static Drawable a(String str, Context context) {
        IOException e2;
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeStream(context.getAssets().open("image/" + str + ".png"));
            try {
                return new BitmapDrawable(bitmap);
            } catch (IOException e3) {
                e2 = e3;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                e2.printStackTrace();
                return null;
            }
        } catch (IOException e4) {
            e2 = e4;
            bitmap = null;
        }
    }
}
