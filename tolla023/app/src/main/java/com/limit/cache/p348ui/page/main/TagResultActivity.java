package com.limit.cache.p348ui.page.main;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.p348ui.fragment.TagSubFragment;
import com.p490wr.p491xf0493707.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.TagResultActivity */
/* loaded from: classes.dex */
public final class TagResultActivity extends BaseActivity {

    /* renamed from: u */
    private C5414t f24575u;

    /* renamed from: v */
    private final ArrayList<Fragment> f24576v = new ArrayList<>();

    /* renamed from: w */
    private final ArrayList<String> f24577w = new ArrayList<>();

    /* renamed from: Q0 */
    public final void m6243Q0() {
        String stringExtra = getIntent().getStringExtra("title");
        String stringExtra2 = getIntent().getStringExtra("ids");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        m15553K0().setText(stringExtra);
        this.f24577w.clear();
        this.f24577w.add("最新发布");
        this.f24577w.add("最多播放");
        this.f24577w.add("最多好评");
        ArrayList<Fragment> arrayList = this.f24576v;
        TagSubFragment.C5766a c5766a = TagSubFragment.f23796c;
        arrayList.add(c5766a.m7210a("2", stringExtra2));
        this.f24576v.add(c5766a.m7210a(SdkVersion.MINI_VERSION, stringExtra2));
        this.f24576v.add(c5766a.m7210a("3", stringExtra2));
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        this.f24575u = new C5414t(m25370m0, this.f24576v, this.f24577w);
        int i = R$id.tagViewPager;
        ((ViewPager) findViewById(i)).setAdapter(this.f24575u);
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(3);
        ((SlidingTabLayout) findViewById(R$id.tagResultTabs)).setViewPager((ViewPager) findViewById(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag_result);
        m15551M0();
        m6243Q0();
    }
}
