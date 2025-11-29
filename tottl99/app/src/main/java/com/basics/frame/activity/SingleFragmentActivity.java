package com.basics.frame.activity;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0546j;
import com.basics.frame.base.BaseActivity;
import com.gyf.immersionbar.C5062h;
import p063c.p089d.p090a.C1416a;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.C1421f;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7213p;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class SingleFragmentActivity extends BaseActivity {

    /* renamed from: v */
    private static AbstractC7213p<? super AbstractC0546j, ? super Integer, C7118r> f13541v;

    /* renamed from: u */
    public static final C3305a f13540u = new C3305a(null);

    /* renamed from: w */
    private static int f13542w = 1;

    /* renamed from: com.basics.frame.activity.SingleFragmentActivity$a */
    /* loaded from: classes.dex */
    public static final class C3305a {
        private C3305a() {
        }

        public /* synthetic */ C3305a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final void mo12184a(AbstractC7213p<? super AbstractC0546j, ? super Integer, C7118r> abstractC7213p) {
            SingleFragmentActivity.f13541v = abstractC7213p;
        }

        /* renamed from: b */
        public final void mo12185b(int i) {
            SingleFragmentActivity.f13542w = i;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(C1416a.f6615a, C1416a.f6616b);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setContentView(C1421f.f6637a);
        C5062h.m22686q0(this).mo18432E();
        setRequestedOrientation(f13542w);
        super.onCreate(bundle);
        AbstractC7213p<? super AbstractC0546j, ? super Integer, C7118r> abstractC7213p = f13541v;
        if (abstractC7213p != null) {
            AbstractC0546j mo3155c0 = mo3155c0();
            C7234l.m30616d(mo3155c0, "supportFragmentManager");
            abstractC7213p.mo6776c(mo3155c0, Integer.valueOf(C1420e.f6626e));
        }
        f13541v = null;
    }
}
