package p067e.p130f.p131a.p135d;

import android.text.TextUtils;
import com.comod.baselib.BaseAppContext;

/* renamed from: e.f.a.d.q0 */
/* loaded from: classes.dex */
public class WordUtil {
    /* renamed from: a */
    public static String m9085a(int i) {
        return BaseAppContext.m20167a().getString(i);
    }

    /* renamed from: a */
    public static String m9084a(String str) {
        return m9083a(str, "");
    }

    /* renamed from: a */
    public static String m9083a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
