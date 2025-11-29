package com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.android;

import com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.ILoader;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.android.DanmakuLoaderFactory */
/* loaded from: classes11.dex */
public class DanmakuLoaderFactory {
    public static String TAG_ACFUN = "acfun";
    public static String TAG_BILI = "bili";

    public static ILoader create(String str) {
        if (TAG_BILI.equalsIgnoreCase(str)) {
            return BiliDanmakuLoader.instance();
        }
        if (TAG_ACFUN.equalsIgnoreCase(str)) {
            return AcFunDanmakuLoader.instance();
        }
        return null;
    }
}
