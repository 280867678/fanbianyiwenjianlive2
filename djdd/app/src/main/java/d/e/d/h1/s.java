package d.e.d.h1;

import android.content.Context;
import android.os.Build;
import android.view.View;
import com.duoduo.util.h;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: ScreenUtility.java */
/* loaded from: classes.dex */
public class s {
    public static int a(float f2) {
        return (int) ((f2 * h.DENSITY) + 0.5f);
    }

    public static int b(float f2) {
        return (int) ((f2 / h.DENSITY) + 0.5f);
    }

    public static float c(float f2) {
        float f3 = h.DENSITY;
        if (f2 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            f2 = 15.0f;
        }
        double d2 = f2;
        double d3 = f3;
        Double.isNaN(d3);
        Double.isNaN(d2);
        return (float) (d2 * (d3 - 0.1d));
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void a(View view) {
        View findViewById;
        if (Build.VERSION.SDK_INT < 21 && (findViewById = view.findViewById(R.id.status_bar_view)) != null) {
            findViewById.setVisibility(8);
        }
    }
}
