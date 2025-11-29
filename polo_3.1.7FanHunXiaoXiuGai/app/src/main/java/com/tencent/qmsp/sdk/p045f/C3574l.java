package com.tencent.qmsp.sdk.p045f;

import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: com.tencent.qmsp.sdk.f.l */
/* loaded from: classes2.dex */
public class C3574l {
    /* renamed from: a */
    public static String m12110a(String str) {
        return str.trim().replace(ConstantUtils.PLACEHOLDER_STR_ONE, "").replace("\t", "").replace("&", "").replace(":", "").replace("=", "").replace(";", "");
    }
}
