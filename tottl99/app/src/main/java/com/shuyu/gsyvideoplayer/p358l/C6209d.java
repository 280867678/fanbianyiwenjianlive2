package com.shuyu.gsyvideoplayer.p358l;

import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.HashMap;
import java.util.Map;
import p063c.p099g.p100a.p102u.AbstractC1511b;

/* renamed from: com.shuyu.gsyvideoplayer.l.d */
/* loaded from: classes.dex */
public class C6209d implements AbstractC1511b {

    /* renamed from: a */
    public static final Map<String, String> f23143a = new HashMap();

    @Override // p063c.p099g.p100a.p102u.AbstractC1511b
    /* renamed from: a */
    public Map<String, String> mo6857a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("****** proxy addHeaders ****** ");
        Map<String, String> map = f23143a;
        sb.append(map.size());
        Debuger.printfLog(sb.toString());
        return map;
    }
}
