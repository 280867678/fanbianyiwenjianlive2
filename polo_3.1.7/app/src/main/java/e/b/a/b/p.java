package e.b.a.b;

import android.content.res.Resources;
import android.support.annotation.StringRes;
import com.blankj.utilcode.util.Utils;

/* compiled from: StringUtils.java */
/* loaded from: classes.dex */
public final class p {
    public static String a(@StringRes int i2) {
        try {
            return Utils.c().getResources().getString(i2);
        } catch (Resources.NotFoundException unused) {
            return "";
        }
    }
}
