package com.shuyu.gsyvideoplayer.p292b;

import com.danikula.videocache.p153b.HeaderInjector;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.b.d */
/* loaded from: classes2.dex */
public class ProxyCacheUserAgentHeadersInjector implements HeaderInjector {

    /* renamed from: a */
    public static final Map<String, String> f30040a = new HashMap();

    @Override // com.danikula.videocache.p153b.HeaderInjector
    /* renamed from: a */
    public Map<String, String> mo5717a(String str) {
        Debuger.m5578a("****** proxy addHeaders ****** " + f30040a.size());
        return f30040a;
    }
}
