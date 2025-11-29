package com.limit.cache.p348ui.page.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.dialog.DialogC5547f0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p348ui.fragment.collect.CollectLongVideoFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivityV2 */
/* loaded from: classes.dex */
public final class MySheetFolderActivityV2 extends BaseActivity {

    /* renamed from: A */
    private int f24766A;

    /* renamed from: w */
    private DialogC5547f0 f24769w;

    /* renamed from: x */
    private ViewPager f24770x;

    /* renamed from: z */
    private C5414t f24772z;

    /* renamed from: u */
    private final List<Fragment> f24767u = new ArrayList();

    /* renamed from: v */
    private final List<String> f24768v = new ArrayList();

    /* renamed from: y */
    private int f24771y = 1;

    /* renamed from: com.limit.cache.ui.page.mine.MySheetFolderActivityV2$a */
    /* loaded from: classes.dex */
    public static final class C6229a implements ViewPager.AbstractC0835j {
        C6229a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            if (i != 0 || !ApplicationC5437b.f23061h.m15534l()) {
                MySheetFolderActivityV2.this.f24771y = i;
            } else {
                C5477j.m8340C(MySheetFolderActivityV2.this, 1);
            }
        }
    }

    /* renamed from: R0 */
    private final void m6012R0() {
        m15551M0();
        m15548P0("我的收藏");
        TextView textView = (TextView) findViewById(R.id.tvRight);
        this.f24770x = (ViewPager) findViewById(R.id.viewPager);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R.id.tabs);
        this.f24768v.add("长视频");
        this.f24767u.add(CollectLongVideoFragment.f23904f.m7084a(0, ""));
        AbstractC0557j m25370m0 = m25370m0();
        C7603l.m1981d(m25370m0, "supportFragmentManager");
        this.f24772z = new C5414t(m25370m0, this.f24767u, this.f24768v);
        ViewPager viewPager = this.f24770x;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(2);
        }
        ViewPager viewPager2 = this.f24770x;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.f24772z);
        }
        slidingTabLayout.setViewPager(this.f24770x);
        slidingTabLayout.setCurrentTab(this.f24766A);
        this.f24769w = new DialogC5547f0(this);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MySheetFolderActivityV2.m6011S0(MySheetFolderActivityV2.this, view);
            }
        });
        ViewPager viewPager3 = this.f24770x;
        if (viewPager3 == null) {
            return;
        }
        viewPager3.addOnPageChangeListener(new C6229a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public static final void m6011S0(MySheetFolderActivityV2 mySheetFolderActivityV2, View view) {
        C7603l.m1980e(mySheetFolderActivityV2, "this$0");
        DialogC5547f0 dialogC5547f0 = mySheetFolderActivityV2.f24769w;
        if (dialogC5547f0 == null) {
            return;
        }
        dialogC5547f0.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_sheet_v2);
        m6012R0();
    }
}
