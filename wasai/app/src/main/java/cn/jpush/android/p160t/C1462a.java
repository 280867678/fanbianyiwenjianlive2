package cn.jpush.android.p160t;

import android.content.Context;
import android.view.View;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p159s.C1428d;
import cn.jpush.android.p159s.C1443j;
import cn.jpush.android.p159s.C1446l;
import cn.jpush.android.p159s.View$OnTouchListenerC1449m;
import cn.jpush.android.p163v.C1508c;

/* renamed from: cn.jpush.android.t.a */
/* loaded from: classes.dex */
public class C1462a extends C1467b {

    /* renamed from: c */
    private C1446l f7082c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1462a(C1443j jVar, C1508c cVar) {
        super(jVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m17859a(boolean z) {
        C1443j d = m17850d();
        if (d == null) {
            return -1;
        }
        int l = z ? d.m17951l() : d.m17950m();
        if (l != 0) {
            l = 0;
        }
        switch (l) {
            case 0:
                return d.m17976c() == 80 ? 0 : 3;
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                return 3;
        }
    }

    /* renamed from: e */
    private void m17858e() {
        C1446l lVar = this.f7082c;
        if (lVar != null) {
            lVar.m17920a();
        }
    }

    @Override // cn.jpush.android.p160t.C1467b
    /* renamed from: a */
    public void mo17855a() {
        m17858e();
        super.mo17855a();
    }

    @Override // cn.jpush.android.p160t.C1467b
    /* renamed from: a */
    public void mo17843a(final Context context) {
        final View c;
        final C1443j d;
        C1446l lVar;
        try {
            c = m17852c();
            d = m17850d();
        } catch (Throwable th) {
            Logger.m18388w("InAppBannerBindingWrapper", "start in-app with animation error. " + th.getMessage());
        }
        if (!(d == null || c == null)) {
            boolean z = true;
            if (d.m17965f()) {
                int a = m17859a(true);
                if (a >= 0) {
                    C1428d.m18062a(context, c, a, d.m17955j(), new C1428d.AbstractC1431a() { // from class: cn.jpush.android.t.a.1
                        @Override // cn.jpush.android.p159s.C1428d.AbstractC1431a
                        /* renamed from: a */
                        public void mo17844a() {
                            Logger.m18398d("InAppBannerBindingWrapper", "in-app message show success use animation.");
                        }
                    });
                } else {
                    return;
                }
            } else {
                Logger.m18398d("InAppBannerBindingWrapper", "in-app message show success directory.");
            }
            if (d.m17959h()) {
                c.setOnTouchListener(new View$OnTouchListenerC1449m(this, null, new View$OnTouchListenerC1449m.AbstractC1455a() { // from class: cn.jpush.android.t.a.2
                    @Override // cn.jpush.android.p159s.View$OnTouchListenerC1449m.AbstractC1455a
                    /* renamed from: a */
                    public void mo17857a(View view, Object obj) {
                        if (C1462a.this.f7092b != null) {
                            if (C1462a.this.f7091a != null) {
                                C1462a.this.f7091a.f7256u = 1;
                            }
                            C1462a.this.f7092b.mo17848a(context, view, C1462a.this.f7091a);
                        }
                    }

                    @Override // cn.jpush.android.p159s.View$OnTouchListenerC1449m.AbstractC1455a
                    /* renamed from: a */
                    public boolean mo17856a(Object obj) {
                        return true;
                    }
                }));
            }
            if (this.f7091a == null || !this.f7091a.m17690s().f6709bm) {
                z = false;
            }
            Logger.m18398d("InAppBannerBindingWrapper", "message is fixed: " + z + ", banner auto dismiss time: " + d.m17957i());
            if (d.m17962g() && !z) {
                if (this.f7082c == null) {
                    lVar = new C1446l();
                    this.f7082c = lVar;
                } else {
                    lVar = this.f7082c;
                }
                this.f7082c = lVar;
                this.f7082c.m17919a(new C1446l.AbstractC1448a() { // from class: cn.jpush.android.t.a.3
                    @Override // cn.jpush.android.p159s.C1446l.AbstractC1448a
                    /* renamed from: a */
                    public void mo17845a() {
                        try {
                            Logger.m18398d("InAppBannerBindingWrapper", "dismiss timer reach, dismiss in-app message");
                            if (C1462a.this.f7091a != null) {
                                C1408b.m18192a(context, "cn.jpush.android.intent.IN_APP_MSG_DISMISS_INTERVAL", C1462a.this.f7091a.m17690s(), false);
                            }
                            int a2 = C1462a.this.m17859a(false);
                            if (a2 >= 0) {
                                C1428d.m18061b(context, c, a2, d.m17953k(), new C1428d.AbstractC1431a() { // from class: cn.jpush.android.t.a.3.1
                                    @Override // cn.jpush.android.p159s.C1428d.AbstractC1431a
                                    /* renamed from: a */
                                    public void mo17844a() {
                                        if (C1462a.this.f7092b != null) {
                                            if (C1462a.this.f7091a != null) {
                                                C1462a.this.f7091a.f7256u = 2;
                                            }
                                            C1462a.this.f7092b.mo17848a(context, c, C1462a.this.f7091a);
                                        }
                                    }
                                });
                            }
                        } catch (Throwable th2) {
                            Logger.m18388w("InAppBannerBindingWrapper", "in-app slide to dismiss error." + th2.getMessage());
                        }
                    }
                }, d.m17957i(), 1000L);
            }
            Logger.m18398d("InAppBannerBindingWrapper", "in app animation with: slideToShow: " + d.m17965f() + " , autoSlideToDismiss: " + d.m17962g() + ", swipeToDismiss: " + d.m17959h());
            super.mo17843a(context);
        }
    }

    @Override // cn.jpush.android.p160t.C1467b
    /* renamed from: b */
    public void mo17846b(Context context) {
    }
}
