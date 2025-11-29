package com.shuyu.gsyvideoplayer.p321b;

import com.danikula.videocache.p172b.HeaderInjector;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.b.d */
/* loaded from: classes2.dex */
public class ProxyCacheUserAgentHeadersInjector implements HeaderInjector {

    /* renamed from: a */
    public static final Map<String, String> f33673a = new HashMap();

    @Override // com.danikula.videocache.p172b.HeaderInjector
    /* renamed from: a */
    public Map<String, String> mo5638a(String str) {
        Debuger.m5499a("****** proxy addHeaders ****** " + f33673a.size());
        return f33673a;
    }
}
