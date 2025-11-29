package com.limit.cache.p343ui.page.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.dialog.DialogC5405a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p343ui.fragment.collect.CollectLongVideoFragment;
import com.limit.cache.p343ui.fragment.mine.browsevideo.BrowseShortVideoFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivityV2 */
/* loaded from: classes.dex */
public final class MySheetFolderActivityV2 extends BaseActivity {

    /* renamed from: A */
    private int f21966A;

    /* renamed from: w */
    private DialogC5405a0 f21969w;

    /* renamed from: x */
    private ViewPager f21970x;

    /* renamed from: z */
    private C5297p f21972z;

    /* renamed from: u */
    private final List<Fragment> f21967u = new ArrayList();

    /* renamed from: v */
    private final List<String> f21968v = new ArrayList();

    /* renamed from: y */
    private int f21971y = 1;

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivityV2$a */
    /* loaded from: classes.dex */
    public static final class C5909a implements ViewPager.AbstractC0811j {
        C5909a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
            if (i != 0 || !ApplicationC5319b.f20658h.mo12209l()) {
                MySheetFolderActivityV2.this.f21971y = i;
            } else {
                C5352i.m23846x(MySheetFolderActivityV2.this, 1);
            }
        }
    }

    /* renamed from: H0 */
    private final void m26053H0() {
        mo12188C0();
        mo12190F0("我的收藏");
        TextView textView = (TextView) findViewById(R.id.tvRight);
        this.f21970x = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f21968v.add("长视频");
        this.f21968v.add("短视频");
        this.f21967u.add(CollectLongVideoFragment.f21307f.mo21297a(0, ""));
        this.f21967u.add(BrowseShortVideoFragment.f21510f.mo21382a());
        AbstractC0546j mo3155c0 = mo3155c0();
        C7234l.m30616d(mo3155c0, "supportFragmentManager");
        this.f21972z = new C5297p(mo3155c0, this.f21967u, this.f21968v);
        ViewPager viewPager = this.f21970x;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(2);
        }
        ViewPager viewPager2 = this.f21970x;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.f21972z);
        }
        slidingTabLayout.setViewPager(this.f21970x);
        slidingTabLayout.setCurrentTab(this.f21966A);
        this.f21969w = new DialogC5405a0(this);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivityV2.m26054I0(MySheetFolderActivityV2.this, view);
            }
        });
        ViewPager viewPager3 = this.f21970x;
        if (viewPager3 == null) {
            return;
        }
        viewPager3.mo4866c(new C5909a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public static final void m26054I0(MySheetFolderActivityV2 mySheetFolderActivityV2, View view) {
        C7234l.m30617e(mySheetFolderActivityV2, "this$0");
        DialogC5405a0 dialogC5405a0 = mySheetFolderActivityV2.f21969w;
        if (dialogC5405a0 == null) {
            return;
        }
        dialogC5405a0.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_sheet_v2);
        m26053H0();
    }
}
