package com.amap.api.maps.offlinemap;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.amap.api.offlineservice.AMapPermissionActivity;
import com.amap.api.offlineservice.ServiceModule;
import com.amap.api.p213a.p214a.OfflineMapPage;
import com.amap.api.p213a.p214a.Page;
import com.amap.api.p213a.p214a.ServiceUtils;

/* loaded from: classes.dex */
public class OfflineMapActivity extends AMapPermissionActivity implements View.OnClickListener {

    /* renamed from: a */
    private static int f12270a;

    /* renamed from: b */
    private ServiceModule f12271b;

    /* renamed from: c */
    private Page f12272c;

    /* renamed from: d */
    private Page[] f12273d = new Page[32];

    /* renamed from: e */
    private int f12274e = -1;

    /* renamed from: f */
    private OfflineMapPage f12275f;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            getWindow().setSoftInputMode(32);
            getWindow().setFormat(-3);
            requestWindowFeature(1);
            ServiceUtils.m15125a(getApplicationContext());
            this.f12274e = -1;
            f12270a = 0;
            m12695b(new Page(1, null));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void showScr() {
        try {
            setContentView(this.f12271b.mo12663b());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m12696a(Page fmVar) {
        try {
            if (this.f12271b != null) {
                this.f12271b.mo12662c();
                this.f12271b = null;
            }
            this.f12271b = m12694c(fmVar);
            if (this.f12271b != null) {
                this.f12272c = fmVar;
                this.f12271b.m12664a(this);
                this.f12271b.m12666a(this.f12272c.f9680b);
                this.f12271b.mo12668a();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m12695b(Page fmVar) {
        try {
            f12270a++;
            m12696a(fmVar);
            this.f12274e = (this.f12274e + 1) % 32;
            this.f12273d[this.f12274e] = fmVar;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: c */
    private ServiceModule m12694c(Page fmVar) {
        try {
            if (fmVar.f9679a != 1) {
                return null;
            }
            if (this.f12275f == null) {
                this.f12275f = new OfflineMapPage();
            }
            return this.f12275f;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        try {
            super.onStart();
            if (this.f12271b != null) {
                this.f12271b.m12660f();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.offlineservice.AMapPermissionActivity, android.app.Activity
    public void onResume() {
        try {
            super.onResume();
            if (this.f12271b != null) {
                this.f12271b.m12659g();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        try {
            super.onPause();
            if (this.f12271b != null) {
                this.f12271b.m12657i();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        try {
            super.onStop();
            if (this.f12271b != null) {
                this.f12271b.m12658h();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void closeScr() {
        try {
            if (!m12697a((Bundle) null)) {
                if (this.f12271b != null) {
                    this.f12271b.mo12662c();
                }
                finish();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void closeScr(Bundle bundle) {
        try {
            if (!m12697a(bundle)) {
                if (this.f12271b != null) {
                    this.f12271b.mo12662c();
                }
                finish();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private boolean m12697a(Bundle bundle) {
        try {
            if ((f12270a != 1 || this.f12271b == null) && f12270a > 1) {
                f12270a--;
                this.f12274e = ((this.f12274e - 1) + 32) % 32;
                Page fmVar = this.f12273d[this.f12274e];
                fmVar.f9680b = bundle;
                m12696a(fmVar);
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            super.onDestroy();
            if (this.f12271b != null) {
                this.f12271b.mo12662c();
                this.f12271b = null;
            }
            this.f12272c = null;
            this.f12273d = null;
            if (this.f12275f != null) {
                this.f12275f.mo12662c();
                this.f12275f = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (this.f12271b != null) {
                this.f12271b.mo12665a(view);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            try {
                if (this.f12271b != null && !this.f12271b.mo12661e()) {
                    return true;
                }
                if (m12697a((Bundle) null)) {
                    return false;
                }
                if (keyEvent == null) {
                    if (f12270a == 1) {
                        finish();
                    }
                    return false;
                }
                this.f12274e = -1;
                f12270a = 0;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}
