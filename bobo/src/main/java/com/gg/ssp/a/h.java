package com.gg.ssp.a;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.StringRes;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.gg.ssp.net.x.a;
import java.lang.reflect.Field;

/* compiled from: SspToastUtils */
public final class h {
    private static final Handler a = new Handler(Looper.getMainLooper());
    private static Toast b;
    private static int c = -1;
    private static int d = -1;
    private static int e = -1;
    private static int f = -16777217;
    private static int g = -1;
    private static int h = -16777217;
    private static int i = -1;

    public static void a(@NonNull CharSequence charSequence) {
        a(charSequence, 0);
    }

    public static void a(@StringRes int i2) {
        a(i2, 0);
    }

    public static void a() {
        Toast toast = b;
        if (toast != null) {
            toast.cancel();
        }
    }

    private static void a(@StringRes int i2, int i3) {
        a(a.b().getResources().getText(i2).toString(), i3);
    }

    private static void a(CharSequence charSequence, int i2) {
        a.post(new i(charSequence, i2));
    }

    /* access modifiers changed from: private */
    public static void i() {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                Field declaredField = View.class.getDeclaredField("mContext");
                declaredField.setAccessible(true);
                declaredField.set(b.getView(), new j());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        b.show();
    }

    /* access modifiers changed from: private */
    public static void b(TextView textView) {
        if (g != -1) {
            b.getView().setBackgroundResource(g);
            textView.setBackgroundColor(0);
        } else if (f != -16777217) {
            View view = b.getView();
            Drawable background = view.getBackground();
            Drawable background2 = textView.getBackground();
            if (background != null && background2 != null) {
                background.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
                textView.setBackgroundColor(0);
            } else if (background != null) {
                background.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            } else if (background2 != null) {
                background2.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            } else {
                view.setBackgroundColor(f);
            }
        }
    }
}
