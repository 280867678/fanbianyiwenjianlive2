package e.f.a.d;

import android.content.Context;
import android.text.TextUtils;
import com.comod.baselib.BaseAppContext;
import e.f.a.e.a;

/* compiled from: ToastUtil.java */
/* loaded from: classes.dex */
public class m0 {
    public static void a(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            b(BaseAppContext.a(), charSequence);
        }
    }

    public static void b(Context context, CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        a.makeText(context, charSequence, 0).show();
    }

    public static void c(Context context, CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            b(context, charSequence);
        }
    }

    public static void a(Context context, int i2) {
        c(context, context.getResources().getString(i2));
    }

    public static void a(Context context, CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        a.a(context, charSequence, 0).show();
    }
}
