package com.limit.cache.p342ui.page.main;

import android.os.Bundle;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.p342ui.fragment.TagSubFragment;
import com.p481cw.p482x173d658.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.TagResultActivity */
/* loaded from: classes.dex */
public final class TagResultActivity extends BaseActivity {

    /* renamed from: u */
    private C5322p f23947u;

    /* renamed from: v */
    private final ArrayList<Fragment> f23948v = new ArrayList<>();

    /* renamed from: w */
    private final ArrayList<String> f23949w = new ArrayList<>();

    /* renamed from: G0 */
    public final void m5969G0() {
        String stringExtra = getIntent().getStringExtra("title");
        String stringExtra2 = getIntent().getStringExtra("ids");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        m14617A0().setText(stringExtra);
        this.f23949w.clear();
        this.f23949w.add("最新发布");
        this.f23949w.add("最多播放");
        this.f23949w.add("最多好评");
        ArrayList<Fragment> arrayList = this.f23948v;
        TagSubFragment.C5604a c5604a = TagSubFragment.f23385c;
        arrayList.add(c5604a.m6656a("2", stringExtra2));
        this.f23948v.add(c5604a.m6656a(SdkVersion.MINI_VERSION, stringExtra2));
        this.f23948v.add(c5604a.m6656a("3", stringExtra2));
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        this.f23947u = new C5322p(m24335c0, this.f23948v, this.f23949w);
        int i = R$id.tagViewPager;
        ((ViewPager) findViewById(i)).setAdapter(this.f23947u);
        ((ViewPager) findViewById(i)).setOffscreenPageLimit(3);
        ((SlidingTabLayout) findViewById(R$id.tagResultTabs)).setViewPager((ViewPager) findViewById(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag_result);
        m14615C0();
        m5969G0();
    }
}
