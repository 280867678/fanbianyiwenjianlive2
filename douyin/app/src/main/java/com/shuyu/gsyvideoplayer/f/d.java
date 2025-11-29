package com.shuyu.gsyvideoplayer.f;

import com.danikula.videocache.u.b;
import com.shuyu.gsyvideoplayer.k.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ProxyCacheUserAgentHeadersInjector.java */
/* loaded from: classes2.dex */
public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, String> f9458a = new HashMap();

    @Override // com.danikula.videocache.u.b
    public Map<String, String> a(String str) {
        c.b("****** proxy addHeaders ****** " + f9458a.size());
        return f9458a;
    }
}
