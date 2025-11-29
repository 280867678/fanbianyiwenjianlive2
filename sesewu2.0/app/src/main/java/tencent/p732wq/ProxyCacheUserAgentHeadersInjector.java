package tencent.p732wq;

import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.HashMap;
import java.util.Map;
import tencent.p368l3.HeaderInjector;
import tencent.p583s1.outline;

/* renamed from: tencent.wq.c */
/* loaded from: classes.dex */
public class ProxyCacheUserAgentHeadersInjector implements HeaderInjector {

    /* renamed from: a */
    public static final Map<String, String> f23935a = new HashMap();

    @Override // tencent.p368l3.HeaderInjector
    /* renamed from: a */
    public Map<String, String> mo1737a(String str) {
        StringBuilder T = outline.m3646T("****** proxy addHeaders ****** ");
        Map<String, String> map = f23935a;
        T.append(map.size());
        Debuger.printfLog(T.toString());
        return map;
    }
}
