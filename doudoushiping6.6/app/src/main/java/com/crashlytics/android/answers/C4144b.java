package com.crashlytics.android.answers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17619i;
import io.fabric.sdk.android.services.common.C17630o;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.settings.C17714r;
import io.fabric.sdk.android.services.settings.C17719t;
import java.io.File;

/* renamed from: com.crashlytics.android.answers.b */
/* loaded from: classes2.dex */
public class C4144b extends AbstractC17568i<Boolean> {

    /* renamed from: a */
    public static final String f12116a = "Answers";

    /* renamed from: b */
    static final String f12117b = "com.crashlytics.ApiEndpoint";

    /* renamed from: c */
    boolean f12118c = false;

    /* renamed from: d */
    C4136al f12119d;

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: a */
    public String mo18019a() {
        return "1.4.3.27";
    }

    @Override // io.fabric.sdk.android.AbstractC17568i
    /* renamed from: b */
    public String mo18014b() {
        return "com.crashlytics.sdk.android:answers";
    }

    /* renamed from: c */
    public static C4144b m56802c() {
        return (C4144b) C17558d.m18081a(C4144b.class);
    }

    /* renamed from: a */
    public void m56809a(C4165o oVar) {
        if (oVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logCustom");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56839a(oVar);
            }
        }
    }

    /* renamed from: a */
    public void m56816a(C4127ac acVar) {
        if (acVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logPurchase");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(acVar);
            }
        }
    }

    /* renamed from: a */
    public void m56817a(C4125aa aaVar) {
        if (aaVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logLogin");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(aaVar);
            }
        }
    }

    /* renamed from: a */
    public void m56813a(C4141aq aqVar) {
        if (aqVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logShare");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(aqVar);
            }
        }
    }

    /* renamed from: a */
    public void m56808a(C4173w wVar) {
        if (wVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logInvite");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(wVar);
            }
        }
    }

    /* renamed from: a */
    public void m56812a(C4142ar arVar) {
        if (arVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logSignUp");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(arVar);
            }
        }
    }

    /* renamed from: a */
    public void m56806a(C4176z zVar) {
        if (zVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logLevelStart");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(zVar);
            }
        }
    }

    /* renamed from: a */
    public void m56807a(C4175y yVar) {
        if (yVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logLevelEnd");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(yVar);
            }
        }
    }

    /* renamed from: a */
    public void m56818a(C4124a aVar) {
        if (aVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logAddToCart");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(aVar);
            }
        }
    }

    /* renamed from: a */
    public void m56811a(C4143as asVar) {
        if (asVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logStartCheckout");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(asVar);
            }
        }
    }

    /* renamed from: a */
    public void m56815a(C4130af afVar) {
        if (afVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logRating");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(afVar);
            }
        }
    }

    /* renamed from: a */
    public void m56810a(C4164n nVar) {
        if (nVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logContentView");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(nVar);
            }
        }
    }

    /* renamed from: a */
    public void m56814a(C4133ai aiVar) {
        if (aiVar == null) {
            throw new NullPointerException("event must not be null");
        } else if (this.f12118c) {
            m56803a("logSearch");
        } else {
            C4136al alVar = this.f12119d;
            if (alVar != null) {
                alVar.m56840a(aiVar);
            }
        }
    }

    /* renamed from: a */
    public void m56804a(AbstractC17619i.C17621b bVar) {
        C4136al alVar = this.f12119d;
        if (alVar != null) {
            alVar.m56836a(bVar.m17810a());
        }
    }

    /* renamed from: a */
    public void m56805a(AbstractC17619i.C17620a aVar) {
        C4136al alVar = this.f12119d;
        if (alVar != null) {
            alVar.m56835a(aVar.m17810a(), aVar.m17809b());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.fabric.sdk.android.AbstractC17568i
    @SuppressLint({"NewApi"})
    /* renamed from: p_ */
    public boolean mo18007p_() {
        long lastModified;
        try {
            Context u = m18028u();
            PackageManager packageManager = u.getPackageManager();
            String packageName = u.getPackageName();
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            String num = Integer.toString(packageInfo.versionCode);
            String str = packageInfo.versionName == null ? IdManager.f55882c : packageInfo.versionName;
            if (Build.VERSION.SDK_INT >= 9) {
                lastModified = packageInfo.firstInstallTime;
            } else {
                lastModified = new File(packageManager.getApplicationInfo(packageName, 0).sourceDir).lastModified();
            }
            this.f12119d = C4136al.m56838a(this, u, m18029t(), num, str, lastModified);
            this.f12119d.m56834b();
            this.f12118c = new C17630o().m17796b(u);
            return true;
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(f12116a, "Error retrieving app properties", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public Boolean mo18008i() {
        if (!new C17630o().m17795c(m18028u())) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Analytics collection disabled, because data collection is disabled by Firebase.");
            this.f12119d.m56833c();
            return false;
        }
        try {
            C17719t c = C17714r.m17441a().m17435c();
            if (c == null) {
                C17558d.m18063i().mo17993e(f12116a, "Failed to retrieve settings");
                return false;
            } else if (c.f56261d.f56231d) {
                C17558d.m18063i().mo18001a(f12116a, "Analytics collection enabled");
                this.f12119d.m56837a(c.f56262e, m56800f());
                return true;
            } else {
                C17558d.m18063i().mo18001a(f12116a, "Analytics collection disabled");
                this.f12119d.m56833c();
                return false;
            }
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(f12116a, "Error dealing with settings", e);
            return false;
        }
    }

    /* renamed from: f */
    String m56800f() {
        return CommonUtils.m17891b(m18028u(), f12117b);
    }

    /* renamed from: a */
    private void m56803a(String str) {
        AbstractC17571l i = C17558d.m18063i();
        i.mo17995d(f12116a, "Method " + str + " is not supported when using Crashlytics through Firebase.");
    }
}
