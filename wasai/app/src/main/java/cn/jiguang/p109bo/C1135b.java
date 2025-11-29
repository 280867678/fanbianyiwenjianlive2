package cn.jiguang.p109bo;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;

/* renamed from: cn.jiguang.bo.b */
/* loaded from: classes.dex */
public class C1135b {
    /* renamed from: a */
    public static Bundle m19796a(Context context, int i, Bundle bundle) {
        Object obj;
        try {
            Bundle bundle2 = new Bundle();
            if (i == 4096) {
                if (!(bundle == null || (obj = bundle.get("arg1")) == null)) {
                    JCoreManager.onEvent(context, null, 9, obj.toString(), null, new Object[0]);
                }
                return bundle2;
            } else if (i == 4098) {
                JCoreManager.init(context);
                return bundle2;
            } else if (i != 36864) {
                return null;
            } else {
                JCoreManager.onEvent(context, null, 52, null, bundle, new Object[0]);
                return null;
            }
        } catch (Throwable th) {
            C1137d.m19781e("JCoreInterface", "si e:" + th);
            return null;
        }
    }
}
