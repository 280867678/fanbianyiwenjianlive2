package p067e.p291s.p292a.p294e;

import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.util.HashMap;
import java.util.Map;
import p067e.p157g.p158a.p160s.HeaderInjector;

/* renamed from: e.s.a.e.d */
/* loaded from: classes.dex */
public class ProxyCacheUserAgentHeadersInjector implements HeaderInjector {

    /* renamed from: a */
    public static final Map<String, String> f17457a = new HashMap();

    @Override // p067e.p157g.p158a.p160s.HeaderInjector
    /* renamed from: a */
    public Map<String, String> mo4675a(String str) {
        Debuger.printfLog("****** proxy addHeaders ****** " + f17457a.size());
        return f17457a;
    }
}
