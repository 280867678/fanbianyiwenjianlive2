package com.limit.cache.p343ui.page.mine;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0546j;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5298q;
import com.limit.cache.p343ui.fragment.FollowVideoAuthorFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.MyFollowActivity */
/* loaded from: classes.dex */
public final class MyFollowActivity extends BaseActivity {
    /* renamed from: G0 */
    public final void mo21610G0() {
        mo12190F0(getString(R.string.my_follow));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(getString(R.string.short_video));
        arrayList.add(new FollowVideoAuthorFragment());
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        C5298q c5298q = new C5298q(mo3155c0, arrayList, arrayList2);
        int i = R$id.viewPager;
        ((ViewPager) findViewById(i)).setAdapter(c5298q);
        ((SlidingTabLayout) findViewById(R$id.mTabs)).setViewPager((ViewPager) findViewById(i));
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(arrayList.size());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_follow);
        mo12187B0(findViewById(R.id.toolbar));
        mo21610G0();
    }
}
