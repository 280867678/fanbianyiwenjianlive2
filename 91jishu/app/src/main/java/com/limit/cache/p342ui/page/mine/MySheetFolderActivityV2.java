package com.limit.cache.p342ui.page.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.dialog.DialogC5463z;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p342ui.fragment.collect.CollectLongVideoFragment;
import com.limit.cache.p342ui.fragment.mine.browsevideo.BrowseShortVideoFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivityV2 */
/* loaded from: classes.dex */
public final class MySheetFolderActivityV2 extends BaseActivity {

    /* renamed from: A */
    private int f24118A;

    /* renamed from: w */
    private DialogC5463z f24121w;

    /* renamed from: x */
    private ViewPager f24122x;

    /* renamed from: z */
    private C5322p f24124z;

    /* renamed from: u */
    private final List<Fragment> f24119u = new ArrayList();

    /* renamed from: v */
    private final List<String> f24120v = new ArrayList();

    /* renamed from: y */
    private int f24123y = 1;

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivityV2$a */
    /* loaded from: classes.dex */
    public static final class C5936a implements ViewPager.AbstractC0828j {
        C5936a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
            if (i != 0 || !ApplicationC5344b.f22811h.m14597l()) {
                MySheetFolderActivityV2.this.f24123y = i;
            } else {
                C5377i.m7490x(MySheetFolderActivityV2.this, 1);
            }
        }
    }

    /* renamed from: H0 */
    private final void m5746H0() {
        m14615C0();
        m14612F0("我的收藏");
        TextView textView = (TextView) findViewById(R.id.tvRight);
        this.f24122x = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24120v.add("长视频");
        this.f24120v.add("短视频");
        this.f24119u.add(CollectLongVideoFragment.f23459f.m6565a(0, ""));
        this.f24119u.add(BrowseShortVideoFragment.f23662f.m6408a());
        AbstractC0557j m24335c0 = m24335c0();
        C7261l.m1864d(m24335c0, "supportFragmentManager");
        this.f24124z = new C5322p(m24335c0, this.f24119u, this.f24120v);
        ViewPager viewPager = this.f24122x;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(2);
        }
        ViewPager viewPager2 = this.f24122x;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.f24124z);
        }
        slidingTabLayout.setViewPager(this.f24122x);
        slidingTabLayout.setCurrentTab(this.f24118A);
        this.f24121w = new DialogC5463z(this);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivityV2.m5745I0(MySheetFolderActivityV2.this, view);
            }
        });
        ViewPager viewPager3 = this.f24122x;
        if (viewPager3 == null) {
            return;
        }
        viewPager3.m22871c(new C5936a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public static final void m5745I0(MySheetFolderActivityV2 mySheetFolderActivityV2, View view) {
        C7261l.m1863e(mySheetFolderActivityV2, "this$0");
        DialogC5463z dialogC5463z = mySheetFolderActivityV2.f24121w;
        if (dialogC5463z == null) {
            return;
        }
        dialogC5463z.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_sheet_v2);
        m5746H0();
    }
}
