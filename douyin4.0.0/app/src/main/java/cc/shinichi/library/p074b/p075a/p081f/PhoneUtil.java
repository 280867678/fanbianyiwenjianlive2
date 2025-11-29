package cc.shinichi.library.p074b.p075a.p081f;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: cc.shinichi.library.b.a.f.a */
/* loaded from: classes.dex */
public class PhoneUtil {
    /* renamed from: a */
    public static int m34067a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: b */
    public static int m34065b(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: c */
    public static float m34063c(Context context) {
        return m34065b(context) / m34067a(context);
    }

    /* renamed from: a */
    public static int m34066a(Context context, float f) {
        return (int) ((f / context.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m34064b(Context context, float f) {
        return (int) ((f * context.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
