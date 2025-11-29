package com.shuyu.gsyvideoplayer.p362l;

import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.HashMap;
import java.util.Map;
import p063c.p099g.p100a.p102u.AbstractC1544b;

/* renamed from: com.shuyu.gsyvideoplayer.l.d */
/* loaded from: classes.dex */
public class C6578d implements AbstractC1544b {

    /* renamed from: a */
    public static final Map<String, String> f26055a = new HashMap();

    @Override // p063c.p099g.p100a.p102u.AbstractC1544b
    /* renamed from: a */
    public Map<String, String> mo5130a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("****** proxy addHeaders ****** ");
        Map<String, String> map = f26055a;
        sb.append(map.size());
        Debuger.printfLog(sb.toString());
        return map;
    }
}
