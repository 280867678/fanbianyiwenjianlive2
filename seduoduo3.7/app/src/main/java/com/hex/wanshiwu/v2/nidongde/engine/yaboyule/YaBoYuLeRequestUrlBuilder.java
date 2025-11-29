package com.hex.wanshiwu.v2.nidongde.engine.yaboyule;

import com.hex.wanshiwu.v2.config.AppConst;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeRequestUrlBuilder */
/* loaded from: classes2.dex */
public class YaBoYuLeRequestUrlBuilder {
    /* renamed from: a */
    public static String m13739a(String str, String str2) {
        return AppConst.YaBoYuLeConfig.f28981a + "/api/v1/video/videoinfo?videoId=" + str + "&jwt=" + AppConst.YaBoYuLeConfig.f28987g + "&videoSpaceId=" + str2;
    }

    /* renamed from: a */
    public static String m13738a(String str, String str2, String str3) {
        return AppConst.YaBoYuLeConfig.f28981a + "/api/v1/video/searchbywords?keyWords=" + str + "&page=" + str2 + "&jwt=" + AppConst.YaBoYuLeConfig.f28987g + "&videoSpaceId=" + str3;
    }
}
