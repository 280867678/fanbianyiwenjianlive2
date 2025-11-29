package com.limit.cache.p348ui.page.mine;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5415u;
import com.limit.cache.p348ui.fragment.FollowVideoAuthorFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.MyFollowActivity */
/* loaded from: classes.dex */
public final class MyFollowActivity extends BaseActivity {
    /* renamed from: Q0 */
    public final void m6094Q0() {
        m15548P0(getString(R.string.my_follow));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(getString(R.string.short_video));
        arrayList.add(new FollowVideoAuthorFragment());
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        C5415u c5415u = new C5415u(m25370m0, arrayList, arrayList2);
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setAdapter(c5415u);
        ((SlidingTabLayout) findViewById(R$id.mTabs)).setViewPager((ViewPager) findViewById(i));
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(arrayList.size());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_follow);
        m15552L0(findViewById(R.id.toolbar));
        m6094Q0();
    }
}
