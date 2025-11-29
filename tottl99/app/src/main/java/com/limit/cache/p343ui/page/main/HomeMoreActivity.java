package com.limit.cache.p343ui.page.main;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.p343ui.fragment.TagSubFragment;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.TagResultActivity */
/* loaded from: classes.dex */
public final class TagResultActivity extends BaseActivity {

    /* renamed from: u */
    private C5297p f21795u;

    /* renamed from: v */
    private final ArrayList<Fragment> f21796v = new ArrayList<>();

    /* renamed from: w */
    private final ArrayList<String> f21797w = new ArrayList<>();

    /* renamed from: G0 */
    public final void mo21520G0() {
        String stringExtra = getIntent().getStringExtra("title");
        String stringExtra2 = getIntent().getStringExtra("ids");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        mo12186A0().setText(stringExtra);
        this.f21797w.clear();
        this.f21797w.add("最新发布");
        this.f21797w.add("最多播放");
        this.f21797w.add("最多好评");
        ArrayList<Fragment> arrayList = this.f21796v;
        TagSubFragment.C5578a c5578a = TagSubFragment.f21233c;
        arrayList.add(c5578a.mo21273a("2", stringExtra2));
        this.f21796v.add(c5578a.mo21273a(SdkVersion.MINI_VERSION, stringExtra2));
        this.f21796v.add(c5578a.mo21273a("3", stringExtra2));
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        this.f21795u = new C5297p(mo3155c0, this.f21796v, this.f21797w);
        int i = R$id.tagViewPager;
        ((ViewPager) findViewById(i)).setAdapter(this.f21795u);
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(3);
        ((SlidingTabLayout) findViewById(R$id.tagResultTabs)).setViewPager((ViewPager) findViewById(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag_result);
        mo12188C0();
        mo21520G0();
    }
}
