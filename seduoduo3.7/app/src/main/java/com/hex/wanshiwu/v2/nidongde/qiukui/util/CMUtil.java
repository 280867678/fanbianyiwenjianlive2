package com.hex.wanshiwu.v2.nidongde.qiukui.util;

import com.hex.wanshiwu.v2.config.AppConst;

/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.util.CMUtil */
/* loaded from: classes2.dex */
public class CMUtil {
    /* renamed from: a */
    public static String m11608a(String str, String str2, String str3, String str4) {
        return AppConst.CMConfig.f28767a + "/api/videosort/0?search=" + str + "&page=" + str2 + "&uuid=" + str3 + "&device=" + str4;
    }

    /* renamed from: a */
    public static String m11609a(String str, String str2, String str3) {
        return AppConst.CMConfig.f28767a + "/api/videoplay/" + str + "?&uuid=" + str2 + "&device=" + str3;
    }
}
