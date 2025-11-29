package e.f.a.d;

import android.text.TextUtils;
import com.comod.baselib.BaseAppContext;

/* compiled from: WordUtil.java */
/* loaded from: classes.dex */
public class q0 {
    public static String a(int i2) {
        return BaseAppContext.a().getString(i2);
    }

    public static String a(String str) {
        return a(str, "");
    }

    public static String a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
