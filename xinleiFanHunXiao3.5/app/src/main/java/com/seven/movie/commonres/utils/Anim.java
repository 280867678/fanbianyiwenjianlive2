package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.widget.ImageView;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class Anim {
    public static void exit(Activity activity) {
        activity.overridePendingTransition(C4053R.C4054anim.public_translate_left_to_center, C4053R.C4054anim.public_translate_center_to_right);
    }

    /* renamed from: in */
    public static void m1259in(Activity activity) {
        activity.overridePendingTransition(C4053R.C4054anim.public_translate_right_to_center, C4053R.C4054anim.public_translate_center_to_left);
    }

    public static void cleanAnim(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageResource(0);
            imageView.clearAnimation();
            imageView.setVisibility(8);
        }
    }
}
