package com.basics.frame.activity;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import com.basics.frame.base.BaseActivity;
import com.gyf.immersionbar.C5087h;
import p063c.p089d.p090a.C1434a;
import p063c.p089d.p090a.C1438e;
import p063c.p089d.p090a.C1439f;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7240p;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class SingleFragmentActivity extends BaseActivity {

    /* renamed from: v */
    private static AbstractC7240p<? super AbstractC0557j, ? super Integer, C7145r> f13547v;

    /* renamed from: u */
    public static final C3323a f13546u = new C3323a(null);

    /* renamed from: w */
    private static int f13548w = 1;

    /* renamed from: com.basics.frame.activity.SingleFragmentActivity$a */
    /* loaded from: classes.dex */
    public static final class C3323a {
        private C3323a() {
        }

        public /* synthetic */ C3323a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final void m14619a(AbstractC7240p<? super AbstractC0557j, ? super Integer, C7145r> abstractC7240p) {
            SingleFragmentActivity.f13547v = abstractC7240p;
        }

        /* renamed from: b */
        public final void m14618b(int i) {
            SingleFragmentActivity.f13548w = i;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(C1434a.f6621a, C1434a.f6622b);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setContentView(C1439f.f6643a);
        C5087h.m8391q0(this).m8445E();
        setRequestedOrientation(f13548w);
        super.onCreate(bundle);
        AbstractC7240p<? super AbstractC0557j, ? super Integer, C7145r> abstractC7240p = f13547v;
        if (abstractC7240p != null) {
            AbstractC0557j m24335c0 = m24335c0();
            C7261l.m1864d(m24335c0, "supportFragmentManager");
            abstractC7240p.mo1882c(m24335c0, Integer.valueOf(C1438e.f6632e));
        }
        f13547v = null;
    }
}
