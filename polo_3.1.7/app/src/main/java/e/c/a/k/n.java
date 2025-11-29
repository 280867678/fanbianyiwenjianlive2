package e.c.a.k;

import android.text.TextUtils;
import com.blmvl.blvl.AppContext;
import me.pzyhe.gdlrup.R;

/* compiled from: CustomWordUtil.java */
/* loaded from: classes.dex */
public class n {
    public static String a(int i2) {
        return AppContext.a().getString(i2);
    }

    public static String b(String str) {
        return !TextUtils.isEmpty(str) ? str : a((int) R.string.signature_empty_hint);
    }

    public static String a(String str) {
        return !TextUtils.isEmpty(str) ? str : "";
    }
}
