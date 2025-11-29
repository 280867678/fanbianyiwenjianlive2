package com.shuyu.gsyvideoplayer.cache;

import com.danikula.videocache.headers.HeaderInjector;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ProxyCacheUserAgentHeadersInjector implements HeaderInjector {

    /* renamed from: a */
    public static final Map<String, String> f32951a = new HashMap();

    @Override // com.danikula.videocache.headers.HeaderInjector
    /* renamed from: a */
    public Map<String, String> mo8425a(String str) {
        Debuger.printfLog("****** proxy addHeaders ****** " + f32951a.size());
        return f32951a;
    }
}
