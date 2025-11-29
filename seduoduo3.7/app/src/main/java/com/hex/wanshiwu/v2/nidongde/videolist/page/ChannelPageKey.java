package com.hex.wanshiwu.v2.nidongde.videolist.page;

import android.util.Log;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XFBHandler;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoService;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeService;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.page.ChannelPageKey */
/* loaded from: classes2.dex */
public class ChannelPageKey {

    /* renamed from: a */
    public static final String f31579a = "ChannelPageKey";

    /* renamed from: b */
    public String f31580b;

    /* renamed from: c */
    public String f31581c;

    /* renamed from: d */
    public String f31582d;

    public ChannelPageKey(String str, String str2) {
        this.f31582d = "";
        this.f31580b = str;
        this.f31581c = str2;
        this.f31582d = m10723b();
    }

    /* renamed from: a */
    public String m10724a() {
        return this.f31582d;
    }

    /* renamed from: b */
    public final String m10723b() {
        String str = this.f31580b + this.f31581c;
        if (YaBoYuLeService.class.getName().equals(this.f31580b)) {
            str = str + "|" + YaBoYuLeParser.f29693a;
        }
        if (XingFuBaoService.class.getName().equals(this.f31580b) && XFBHandler.f29686a != null) {
            str = str + "|" + XFBHandler.f29686a.name();
        }
        Log.d(f31579a, str + "|" + str.hashCode());
        return String.valueOf(str.hashCode());
    }
}
