package com.limit.cache.p348ui.page.mine;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0579r;
import com.basics.frame.base.BaseActivity;
import com.limit.cache.p348ui.fragment.FeedBackFragment;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.FeedBackActivity */
/* loaded from: classes.dex */
public final class FeedBackActivity extends BaseActivity {
    /* renamed from: Q0 */
    private final void m6115Q0() {
        m15548P0(getString(R.string.feedback));
        AbstractC0579r m25198i = m25370m0().m25198i();
        C7603l.m1981d(m25198i, "supportFragmentManager.beginTransaction()");
        m25198i.m25084q(R.id.feedBackLayout, FeedBackFragment.m7549b0());
        m25198i.mo25093h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_feed_back);
        m15551M0();
        m6115Q0();
        C1498z.f6887a.m21614g("mine_feed_back");
    }
}
