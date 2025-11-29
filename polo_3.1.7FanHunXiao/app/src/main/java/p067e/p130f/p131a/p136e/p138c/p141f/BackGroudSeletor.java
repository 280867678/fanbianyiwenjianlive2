package p067e.p130f.p131a.p136e.p138c.p141f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.io.IOException;

/* renamed from: e.f.a.e.c.f.a */
/* loaded from: classes.dex */
public class BackGroudSeletor {
    static {
        new int[1][0] = 16842910;
    }

    /* renamed from: a */
    public static Drawable m9029a(String str, Context context) {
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
}
