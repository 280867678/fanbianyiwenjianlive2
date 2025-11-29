package com.limit.cache.p348ui.page.mine;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0577p;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.base.BaseFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.NoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.NoticeUnReadNumberEvent;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.fragment.MessageFragment;
import com.limit.cache.p348ui.fragment.NoticeFragment;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.NoticeActivity */
/* loaded from: classes.dex */
public final class NoticeActivity extends BaseActivity {

    /* renamed from: u */
    private C6230a f24774u;

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$a */
    /* loaded from: classes.dex */
    public static final class C6230a extends AbstractC0577p {

        /* renamed from: j */
        private final List<BaseFragment> f24775j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6230a(AbstractC0557j abstractC0557j) {
            super(abstractC0557j);
            C7603l.m1982c(abstractC0557j);
            ArrayList arrayList = new ArrayList();
            this.f24775j = arrayList;
            BaseFragment m7382Z = NoticeFragment.m7382Z();
            C7603l.m1981d(m7382Z, "instance()");
            arrayList.add(m7382Z);
            BaseFragment m7441Z = MessageFragment.m7441Z();
            C7603l.m1981d(m7441Z, "instance()");
            arrayList.add(m7441Z);
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: e */
        public int mo4974e() {
            return 2;
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: g */
        public CharSequence mo5493g(int i) {
            return "";
        }

        @Override // androidx.fragment.app.AbstractC0577p
        /* renamed from: v */
        public Fragment mo5492v(int i) {
            return this.f24775j.get(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$b */
    /* loaded from: classes.dex */
    public static final class C6231b extends AbstractC5583c<NewMessageEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6231b() {
            super(r2, false);
            NoticeActivity.this = r2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(NewMessageEntity newMessageEntity) {
            if (newMessageEntity == null) {
                return;
            }
            NoticeActivity.this.m6005U0(newMessageEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$c */
    /* loaded from: classes.dex */
    public static final class C6232c implements ViewPager.AbstractC0835j {
        C6232c() {
            NoticeActivity.this = r1;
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
            if (i != 1) {
                ((TextView) NoticeActivity.this.findViewById(R$id.tv_notice)).setTextColor(C5677p.m7640f(NoticeActivity.this.getBaseContext(), R.color.color_33));
                ((TextView) NoticeActivity.this.findViewById(R$id.tv_msg)).setTextColor(C5677p.m7640f(NoticeActivity.this.getBaseContext(), R.color.color_999999));
                return;
            }
            ((TextView) NoticeActivity.this.findViewById(R$id.tv_notice)).setTextColor(C5677p.m7640f(NoticeActivity.this.getBaseContext(), R.color.color_999999));
            ((TextView) NoticeActivity.this.findViewById(R$id.tv_msg)).setTextColor(C5677p.m7640f(NoticeActivity.this.getBaseContext(), R.color.color_33));
            if (!ApplicationC5437b.f23061h.m15534l()) {
                return;
            }
            C5477j.m8340C(NoticeActivity.this, 1);
        }
    }

    /* renamed from: R0 */
    private final void m6008R0() {
        C5594i.m7839b().m7898i().m2583k(C1493w.m21634f(this)).mo2505d(new C6231b());
    }

    @SuppressLint({"WrongViewCast"})
    /* renamed from: S0 */
    private final void m6007S0() {
        m15548P0(getString(R.string.notification_title));
        m6006T0();
    }

    /* renamed from: T0 */
    private final void m6006T0() {
        this.f24774u = new C6230a(m25370m0());
        int i = R$id.view_pager;
        ViewPager viewPager = (ViewPager) findViewById(i);
        C7603l.m1982c(viewPager);
        viewPager.setAdapter(this.f24774u);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R$id.id_indication);
        C7603l.m1982c(slidingTabLayout);
        slidingTabLayout.setViewPager((ViewPager) findViewById(i));
        ViewPager viewPager2 = (ViewPager) findViewById(i);
        C7603l.m1982c(viewPager2);
        viewPager2.addOnPageChangeListener(new C6232c());
    }

    /* renamed from: U0 */
    public final void m6005U0(NewMessageEntity newMessageEntity) {
        View findViewById = findViewById(R$id.vw_activity_user_notification_notice);
        C7603l.m1982c(findViewById);
        int i = 0;
        findViewById.setVisibility(newMessageEntity.getNew_notice() == 1 ? 0 : 4);
        View findViewById2 = findViewById(R$id.vw_activity_user_notification_msg);
        C7603l.m1982c(findViewById2);
        if (newMessageEntity.getNew_message() != 1) {
            i = 4;
        }
        findViewById2.setVisibility(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            C6230a c6230a = this.f24774u;
            C7603l.m1982c(c6230a);
            ((MessageFragment) c6230a.mo5492v(1)).m7442Y();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_notification);
        m15552L0(findViewById(R.id.toolbar));
        m6007S0();
        C8162c.m177c().m164p(this);
        m6008R0();
        C1498z.f6887a.m21614g("mine_msg");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C8162c.m177c().m162r(this);
        super.onDestroy();
    }

    @AbstractC8178m
    public final void onNoticeMsgUnReadNumberEvent(NoticeMsgUnReadNumberEvent noticeMsgUnReadNumberEvent) {
        m6008R0();
    }

    @AbstractC8178m
    public final void onNoticeUnReadNumberEvent(NoticeUnReadNumberEvent noticeUnReadNumberEvent) {
        m6008R0();
    }
}
