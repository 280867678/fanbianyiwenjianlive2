package com.gen.p172mh.webapps.container;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.container.AbstractC5726a;
import com.gen.p172mh.webapps.listener.AppController;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.pugins.C5761a;
import com.gen.p172mh.webapps.pugins.C5762b;
import com.gen.p172mh.webapps.pugins.C5763c;
import com.gen.p172mh.webapps.pugins.C5764d;
import com.gen.p172mh.webapps.pugins.C5765e;
import com.gen.p172mh.webapps.pugins.C5767f;
import com.gen.p172mh.webapps.pugins.C5768g;
import com.gen.p172mh.webapps.pugins.C5769h;
import com.gen.p172mh.webapps.pugins.C5770i;
import com.gen.p172mh.webapps.pugins.C5772k;
import com.gen.p172mh.webapps.pugins.NativeViewPlugin;
import com.gen.p172mh.webapps.pugins.SystemInfoPlugin;
import com.gen.p172mh.webapps.unity.C5815a;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.container.BaseContainerFragment */
/* loaded from: classes4.dex */
public abstract class BaseContainerFragment extends Fragment implements Plugin.AbstractC5680a, AbstractC5726a {

    /* renamed from: a */
    protected C5815a f16714a;

    /* renamed from: b */
    protected NativeViewPlugin f16715b;

    /* renamed from: c */
    protected NativeViewPlugin f16716c;

    /* renamed from: d */
    protected C5815a f16717d;

    /* renamed from: e */
    protected IWebFragmentController f16718e;

    /* renamed from: f */
    protected Hashtable<String, Plugin> f16719f = new Hashtable<>();

    /* renamed from: g */
    protected C5768g f16720g;

    /* renamed from: h */
    protected C5767f f16721h;

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51527a(String str, String str2) {
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51558a(Map map) {
    }

    @Override // com.gen.p172mh.webapps.Plugin.AbstractC5680a
    public void executeEvent(String str, Object obj, JSResponseListener jSResponseListener) {
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: g */
    public List<Runnable> mo51523g() {
        return null;
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: h */
    public void mo51522h() {
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: i */
    public void mo51568i() {
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: k */
    public void mo51542k() {
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: l */
    public WebEngine mo51521l() {
        return null;
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: m */
    public void mo51567m() {
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: n */
    public Fragment mo51566n() {
        return this;
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: o */
    public /* synthetic */ void mo51540o() {
        AbstractC5726a.CC.$default$o(this);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: q */
    public /* synthetic */ AppController mo51539q() {
        return AbstractC5726a.CC.$default$q(this);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51575a(IWebFragmentController iWebFragmentController) {
        this.f16718e = iWebFragmentController;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public <T extends NativeViewPlugin.NativeView> void mo51573a(Class<T> cls, String str) {
        mo51577a().m51501a(cls, str);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: b */
    public <T extends Unity> void mo51572b(Class<T> cls, String str) {
        m51578b().m51454a(cls, str);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public NativeViewPlugin mo51577a() {
        if (this.f16715b == null) {
            this.f16715b = new NativeViewPlugin();
        }
        return this.f16715b;
    }

    /* renamed from: b */
    public C5815a m51578b() {
        if (this.f16714a == null) {
            this.f16714a = new C5815a();
            Logger.m51443e("unityPlugin init");
        }
        return this.f16714a;
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51574a(Unity unity, String str) {
        m51578b().m51456a(unity, str);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: c */
    public NativeViewPlugin mo51571c() {
        if (this.f16716c == null) {
            this.f16716c = new NativeViewPlugin();
        }
        return this.f16716c;
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: d */
    public C5815a mo51570d() {
        if (this.f16717d == null) {
            this.f16717d = new C5815a();
        }
        return this.f16717d;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: e */
    public C5768g mo51569e() {
        if (this.f16720g == null) {
            this.f16720g = new C5768g();
        }
        return this.f16720g;
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51564a(Plugin plugin) {
        plugin.webViewFragment = this.f16718e;
        plugin.executor = this;
        this.f16719f.put(plugin.getName(), plugin);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: f */
    public Hashtable<String, Plugin> mo51549f() {
        return this.f16719f;
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51526a(Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar, String str) {
        mo51576a(new C5765e(), hashtable, aVar);
        mo51576a(new C5764d(), hashtable, aVar);
        mo51576a(mo51571c(), hashtable, aVar);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: a */
    public void mo51576a(Plugin plugin, Hashtable<String, Plugin> hashtable, Plugin.AbstractC5680a aVar) {
        plugin.webViewFragment = this.f16718e;
        plugin.executor = aVar;
        hashtable.put(plugin.getName(), plugin);
    }

    @Override // com.gen.p172mh.webapps.container.AbstractC5726a
    /* renamed from: j */
    public void mo51544j() {
        Logger.m51443e("initializerPlugins");
        C5767f fVar = new C5767f();
        this.f16721h = fVar;
        mo51564a(fVar);
        mo51564a(new C5763c());
        mo51564a(new C5762b());
        mo51564a(new C5770i());
        mo51564a(new C5769h());
        mo51564a(new C5765e());
        mo51564a(new C5764d());
        mo51564a(new SystemInfoPlugin());
        mo51564a(new C5761a());
        mo51564a(mo51577a());
        mo51564a(m51578b());
        mo51564a(new C5772k());
        mo51564a(mo51569e());
    }
}
