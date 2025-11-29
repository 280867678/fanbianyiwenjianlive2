package com.tencent.qmsp.sdk.f;

import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes2.dex */
public class l {
    public static String a(String str) {
        return str.trim().replace(ConstantUtils.PLACEHOLDER_STR_ONE, "").replace("\t", "").replace("&", "").replace(":", "").replace("=", "").replace(";", "");
    }
}
