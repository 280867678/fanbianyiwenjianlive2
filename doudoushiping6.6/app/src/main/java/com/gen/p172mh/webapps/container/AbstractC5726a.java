package com.gen.p172mh.webapps.container;

import android.support.p019v4.app.Fragment;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.AppController;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.pugins.C5768g;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.unity.C5815a;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.container.a */
/* loaded from: classes4.dex */
public interface AbstractC5726a {

    /* renamed from: com.gen.mh.webapps.container.a$-CC  reason: invalid class name */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class CC {
        public static void $default$o(AbstractC5726a aVar) {
        }

        public static AppController $default$q(AbstractC5726a aVar) {
            return null;
        }
    }

    /* renamed from: a */
    NativeViewPlugin mo51577a();

    /* renamed from: a */
    void mo51564a(Plugin plugin);

    /* renamed from: a */
    void mo51576a(Plugin plugin, Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar);

    /* renamed from: a */
    void mo51575a(IWebFragmentController iWebFragmentController);

    /* renamed from: a */
    void mo51574a(Unity unity, String str);

    /* renamed from: a */
    <T extends NativeViewPlugin.NativeView> void mo51573a(Class<T> cls, String str);

    /* renamed from: a */
    void mo51527a(String str, String str2);

    /* renamed from: a */
    void mo51526a(Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar, String str);

    /* renamed from: a */
    void mo51558a(Map map);

    /* renamed from: b */
    <T extends Unity> void mo51572b(Class<T> cls, String str);

    /* renamed from: c */
    NativeViewPlugin mo51571c();

    /* renamed from: d */
    C5815a mo51570d();

    /* renamed from: e */
    C5768g mo51569e();

    void executeEvent(String str, Object obj, JSResponseListener jSResponseListener);

    /* renamed from: f */
    Hashtable<String, Plugin> mo51549f();

    /* renamed from: g */
    List<Runnable> mo51523g();

    /* renamed from: h */
    void mo51522h();

    /* renamed from: i */
    void mo51568i();

    /* renamed from: j */
    void mo51544j();

    /* renamed from: k */
    void mo51542k();

    /* renamed from: l */
    WebEngine mo51521l();

    /* renamed from: m */
    void mo51567m();

    /* renamed from: n */
    Fragment mo51566n();

    /* renamed from: o */
    void mo51540o();

    /* renamed from: p */
    void mo51520p();

    /* renamed from: q */
    AppController mo51539q();
}
