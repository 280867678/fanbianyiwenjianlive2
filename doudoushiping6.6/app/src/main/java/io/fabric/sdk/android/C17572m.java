package io.fabric.sdk.android;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import io.fabric.sdk.android.services.common.C17617g;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.DeliveryMechanism;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.C17689b;
import io.fabric.sdk.android.services.settings.C17700d;
import io.fabric.sdk.android.services.settings.C17701e;
import io.fabric.sdk.android.services.settings.C17705i;
import io.fabric.sdk.android.services.settings.C17711o;
import io.fabric.sdk.android.services.settings.C17714r;
import io.fabric.sdk.android.services.settings.C17719t;
import io.fabric.sdk.android.services.settings.C17724y;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.m */
/* loaded from: classes.dex */
public class C17572m extends AbstractC17568i<Boolean> {

    /* renamed from: a */
    static final String f55783a = "com.crashlytics.ApiEndpoint";

    /* renamed from: b */
    private static final String f55784b = "binary";

    /* renamed from: c */
    private final AbstractC17691c f55785c = new C17689b();

    /* renamed from: d */
    private PackageManager f55786d;

    /* renamed from: e */
    private String f55787e;

    /* renamed from: f */
    private PackageInfo f55788f;

    /* renamed from: g */
    private String f55789g;

    /* renamed from: h */
    private String f55790h;

    /* renamed from: o */
    private String f55791o;

    /* renamed from: p */
    private String f55792p;

    /* renamed from: q */
    private String f55793q;

    /* renamed from: r */
    private final Future<Map<String, C17570k>> f55794r;

    /* renamed from: s */
    private final Collection<AbstractC17568i> f55795s;

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: a */
    public String mo18019a() {
        return "1.4.4.27";
    }

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: b */
    public String mo18014b() {
        return "io.fabric.sdk.android:fabric";
    }

    public C17572m(Future<Map<String, C17570k>> future, Collection<AbstractC17568i> collection) {
        this.f55794r = future;
        this.f55795s = collection;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: p_ */
    public boolean mo18007p_() {
        try {
            this.f55791o = m18029t().m17851i();
            this.f55786d = m18028u().getPackageManager();
            this.f55787e = m18028u().getPackageName();
            this.f55788f = this.f55786d.getPackageInfo(this.f55787e, 0);
            this.f55789g = Integer.toString(this.f55788f.versionCode);
            this.f55790h = this.f55788f.versionName == null ? IdManager.f55882c : this.f55788f.versionName;
            this.f55792p = this.f55786d.getApplicationLabel(m18028u().getApplicationInfo()).toString();
            this.f55793q = Integer.toString(m18028u().getApplicationInfo().targetSdkVersion);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed init", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public Boolean mo18008i() {
        Map<String, C17570k> map;
        boolean a;
        String l = CommonUtils.m17871l(m18028u());
        C17719t f = m18009f();
        if (f != null) {
            try {
                if (this.f55794r != null) {
                    map = this.f55794r.get();
                } else {
                    map = new HashMap<>();
                }
                a = m18016a(l, f.f56258a, m18015a(map, this.f55795s).values());
            } catch (Exception e) {
                C17558d.m18063i().mo17992e(C17558d.f55732a, "Error performing auto configuration.", e);
            }
            return Boolean.valueOf(a);
        }
        a = false;
        return Boolean.valueOf(a);
    }

    /* renamed from: f */
    private C17719t m18009f() {
        try {
            C17714r.m17441a().m17440a(this, this.f55778m, this.f55785c, this.f55789g, this.f55790h, m18010e()).m17434d();
            return C17714r.m17441a().m17435c();
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(C17558d.f55732a, "Error dealing with settings", e);
            return null;
        }
    }

    /* renamed from: a */
    Map<String, C17570k> m18015a(Map<String, C17570k> map, Collection<AbstractC17568i> collection) {
        for (AbstractC17568i iVar : collection) {
            if (!map.containsKey(iVar.mo18014b())) {
                map.put(iVar.mo18014b(), new C17570k(iVar.mo18014b(), iVar.mo18019a(), f55784b));
            }
        }
        return map;
    }

    /* renamed from: a */
    private boolean m18016a(String str, C17701e eVar, Collection<C17570k> collection) {
        if ("new".equals(eVar.f56201e)) {
            if (m18013b(str, eVar, collection)) {
                return C17714r.m17441a().m17433e();
            }
            C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to create app with Crashlytics service.", null);
            return false;
        } else if (C17701e.f56198b.equals(eVar.f56201e)) {
            return C17714r.m17441a().m17433e();
        } else {
            if (eVar.f56205i) {
                C17558d.m18063i().mo18001a(C17558d.f55732a, "Server says an update is required - forcing a full App update.");
                m18011c(str, eVar, collection);
            }
            return true;
        }
    }

    /* renamed from: b */
    private boolean m18013b(String str, C17701e eVar, Collection<C17570k> collection) {
        return new C17705i(this, m18010e(), eVar.f56202f, this.f55785c).mo17424a(m18017a(C17711o.m17442a(m18028u(), str), collection));
    }

    /* renamed from: c */
    private boolean m18011c(String str, C17701e eVar, Collection<C17570k> collection) {
        return m18018a(eVar, C17711o.m17442a(m18028u(), str), collection);
    }

    /* renamed from: a */
    private boolean m18018a(C17701e eVar, C17711o oVar, Collection<C17570k> collection) {
        return new C17724y(this, m18010e(), eVar.f56202f, this.f55785c).mo17424a(m18017a(oVar, collection));
    }

    /* renamed from: a */
    private C17700d m18017a(C17711o oVar, Collection<C17570k> collection) {
        Context u = m18028u();
        return new C17700d(new C17617g().m17815b(u), m18029t().m17857c(), this.f55790h, this.f55789g, CommonUtils.m17896a(CommonUtils.m17869n(u)), this.f55792p, DeliveryMechanism.determineFrom(this.f55791o).getId(), this.f55793q, "0", oVar, collection);
    }

    /* renamed from: e */
    String m18010e() {
        return CommonUtils.m17891b(m18028u(), f55783a);
    }
}
