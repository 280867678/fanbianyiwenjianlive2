package com.hex.wanshiwu.v2.nidongde.xiangjiao.util;

import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;

/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil */
/* loaded from: classes2.dex */
public class XJUtil {
    /* renamed from: a */
    public static String m10223a(XJVideoModel xJVideoModel) {
        if (!m10219c(xJVideoModel)) {
            return xJVideoModel.getPlay_url();
        }
        return xJVideoModel.getPlay_url() + "LimitV01ttIP";
    }

    /* renamed from: b */
    public static boolean m10220b(String str) {
        return str.contains("LimitV01ttIP");
    }

    /* renamed from: c */
    public static boolean m10219c(XJVideoModel xJVideoModel) {
        return xJVideoModel.getIsvip().equals("1") || xJVideoModel.getIslimit().equals("1") || xJVideoModel.getIslimitv3().equals("1");
    }

    /* renamed from: a */
    public static String m10222a(String str) {
        return m10220b(str) ? str.substring(0, str.length() - 12) : str;
    }

    /* renamed from: b */
    public static int m10221b(XJVideoModel xJVideoModel) {
        if (xJVideoModel.getDefinition().equals("4")) {
            return R.drawable.xj_icon_1080p;
        }
        if (xJVideoModel.getDefinition().equals("3")) {
            return R.drawable.xj_icon_720;
        }
        return -1;
    }
}
