package com.hex.wanshiwu.util;

import android.widget.Toast;
import com.fanchen.imovie.AbstractMovieApplication;

/* loaded from: classes2.dex */
public class ToastUtils {

    /* renamed from: a */
    public static Toast f28746a;

    /* renamed from: a */
    public static void m14680a(int i) {
        Toast toast = f28746a;
        if (toast == null) {
            f28746a = Toast.makeText(AbstractMovieApplication.getAppContext(), i, 0);
        } else {
            toast.setText(AbstractMovieApplication.getAppContext().getString(i));
        }
        f28746a.show();
    }

    /* renamed from: a */
    public static void m14679a(String str) {
        Toast toast = f28746a;
        if (toast == null) {
            f28746a = Toast.makeText(AbstractMovieApplication.getAppContext(), str, 0);
        } else {
            toast.setText(str);
        }
        f28746a.show();
    }
}
