package e.s.a.e;

import com.shuyu.gsyvideoplayer.utils.Debuger;
import e.g.a.s.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ProxyCacheUserAgentHeadersInjector.java */
/* loaded from: classes.dex */
public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, String> f11687a = new HashMap();

    @Override // e.g.a.s.b
    public Map<String, String> a(String str) {
        Debuger.printfLog("****** proxy addHeaders ****** " + f11687a.size());
        return f11687a;
    }
}
