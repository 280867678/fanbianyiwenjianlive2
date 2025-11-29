package com.hex.wanshiwu.util;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.fanchen.imovie.AbstractMovieApplication;

/* loaded from: classes2.dex */
public class CommonUtil {

    /* renamed from: a */
    public static Toast f28728a;

    /* renamed from: com.hex.wanshiwu.util.CommonUtil$1 */
    /* loaded from: classes2.dex */
    public final class View$OnClickListenerC42221 implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CommonUtil.m14715a();
        }
    }

    /* renamed from: a */
    public static void m14715a() {
    }

    /* renamed from: a */
    public static void m14712a(String str, int i) {
        Toast toast = f28728a;
        if (toast == null) {
            Context context = AbstractMovieApplication.getContext();
            if (context != null) {
                f28728a = Toast.makeText(context, str, i);
            } else {
                return;
            }
        } else {
            toast.setText(str);
            f28728a.setDuration(i);
        }
        f28728a.show();
    }

    /* renamed from: b */
    public static int m14711b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: a */
    public static void m14713a(String str) {
        m14712a(str, 0);
    }

    /* renamed from: a */
    public static String m14714a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
