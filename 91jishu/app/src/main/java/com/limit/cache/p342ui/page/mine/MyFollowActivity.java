package com.limit.cache.p342ui.page.mine;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5323q;
import com.limit.cache.p342ui.fragment.FollowVideoAuthorFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.MyFollowActivity */
/* loaded from: classes.dex */
public final class MyFollowActivity extends BaseActivity {
    /* renamed from: G0 */
    public final void m5830G0() {
        m14612F0(getString(R.string.my_follow));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(getString(R.string.short_video));
        arrayList.add(new FollowVideoAuthorFragment());
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        C5323q c5323q = new C5323q(m24335c0, arrayList, arrayList2);
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setAdapter(c5323q);
        ((SlidingTabLayout) findViewById(R$id.mTabs)).setViewPager((ViewPager) findViewById(i));
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(arrayList.size());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_follow);
        m14616B0(findViewById(R.id.toolbar));
        m5830G0();
    }
}
