package cn.jiguang.p103bi;

import android.content.Context;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p119i.C1200b;

/* renamed from: cn.jiguang.bi.e */
/* loaded from: classes.dex */
public class C1102e {
    /* renamed from: a */
    public static Object m19972a(Context context, String str, Object obj) {
        try {
            return C1200b.m19295a(context, str, obj);
        } catch (Throwable th) {
            C1037c.m20336h("JCommonPresenter", "jcommon call failed:" + th.getMessage());
            return null;
        }
    }
}
