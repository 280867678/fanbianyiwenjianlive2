package p067e.p099b.p100a.p102b;

import android.content.res.Resources;
import android.support.annotation.StringRes;
import com.blankj.utilcode.util.Utils;

/* compiled from: StringUtils.java */
/* renamed from: e.b.a.b.p */
/* loaded from: classes.dex */
public final class C3971p {
    /* renamed from: a */
    public static String m10228a(@StringRes int i) {
        try {
            return Utils.m21318c().getResources().getString(i);
        } catch (Resources.NotFoundException unused) {
            return "";
        }
    }
}
