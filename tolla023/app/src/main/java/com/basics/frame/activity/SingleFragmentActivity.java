package com.basics.frame.activity;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import com.basics.frame.base.BaseActivity;
import com.gyf.immersionbar.C5160h;
import p063c.p089d.p090a.C1443a;
import p063c.p089d.p090a.C1447e;
import p063c.p089d.p090a.C1448f;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7582p;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class SingleFragmentActivity extends BaseActivity {

    /* renamed from: v */
    private static AbstractC7582p<? super AbstractC0557j, ? super Integer, C7487r> f13689v;

    /* renamed from: u */
    public static final C3385a f13688u = new C3385a(null);

    /* renamed from: w */
    private static int f13690w = 1;

    /* renamed from: com.basics.frame.activity.SingleFragmentActivity$a */
    /* loaded from: classes.dex */
    public static final class C3385a {
        private C3385a() {
        }

        public /* synthetic */ C3385a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final void m15556a(AbstractC7582p<? super AbstractC0557j, ? super Integer, C7487r> abstractC7582p) {
            SingleFragmentActivity.f13689v = abstractC7582p;
        }

        /* renamed from: b */
        public final void m15555b(int i) {
            SingleFragmentActivity.f13690w = i;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(C1443a.f6608a, C1443a.f6609b);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setContentView(C1448f.f6634a);
        C5160h.m9301q0(this).m9355E();
        setRequestedOrientation(f13690w);
        super.onCreate(bundle);
        AbstractC7582p<? super AbstractC0557j, ? super Integer, C7487r> abstractC7582p = f13689v;
        if (abstractC7582p != null) {
            AbstractC0557j m25370m0 = m25370m0();
            C7603l.m1981d(m25370m0, "supportFragmentManager");
            abstractC7582p.mo1999c(m25370m0, Integer.valueOf(C1447e.f6623h));
        }
        f13689v = null;
    }
}
