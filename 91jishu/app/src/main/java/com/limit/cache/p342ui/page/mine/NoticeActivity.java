package com.limit.cache.p342ui.page.mine;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.AbstractC0577p;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.base.BaseFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.NoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.NoticeUnReadNumberEvent;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.MessageFragment;
import com.limit.cache.p342ui.fragment.NoticeFragment;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.NoticeActivity */
/* loaded from: classes.dex */
public final class NoticeActivity extends BaseActivity {

    /* renamed from: u */
    private C5937a f24126u;

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$a */
    /* loaded from: classes.dex */
    public static final class C5937a extends AbstractC0577p {

        /* renamed from: j */
        private final List<BaseFragment> f24127j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5937a(AbstractC0557j abstractC0557j) {
            super(abstractC0557j);
            C7261l.m1865c(abstractC0557j);
            ArrayList arrayList = new ArrayList();
            this.f24127j = arrayList;
            BaseFragment m6784U = NoticeFragment.m6784U();
            C7261l.m1864d(m6784U, "instance()");
            arrayList.add(m6784U);
            BaseFragment m6835U = MessageFragment.m6835U();
            C7261l.m1864d(m6835U, "instance()");
            arrayList.add(m6835U);
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: e */
        public int mo4847e() {
            return 2;
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: g */
        public CharSequence mo5362g(int i) {
            return "";
        }

        @Override // androidx.fragment.app.AbstractC0577p
        /* renamed from: v */
        public Fragment mo5361v(int i) {
            return this.f24127j.get(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$b */
    /* loaded from: classes.dex */
    public static final class C5938b extends AbstractC5471c<NewMessageEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5938b() {
            super(r2, false);
            NoticeActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(NewMessageEntity newMessageEntity) {
            if (newMessageEntity == null) {
                return;
            }
            NoticeActivity.this.m5739K0(newMessageEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$c */
    /* loaded from: classes.dex */
    public static final class C5939c implements ViewPager.AbstractC0828j {
        C5939c() {
            NoticeActivity.this = r1;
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
            if (i != 1 || !ApplicationC5344b.f22811h.m14597l()) {
                return;
            }
            C5377i.m7490x(NoticeActivity.this, 1);
        }
    }

    /* renamed from: H0 */
    private final void m5742H0() {
        C5482i.m7101b().m7151i().m2454k(C1477v.m20621f(this)).mo2376d(new C5938b());
    }

    @SuppressLint({"WrongViewCast"})
    /* renamed from: I0 */
    private final void m5741I0() {
        m14612F0(getString(R.string.notification_title));
        m5740J0();
    }

    /* renamed from: J0 */
    private final void m5740J0() {
        this.f24126u = new C5937a(m24335c0());
        int i = R$id.view_pager;
        ViewPager viewPager = (ViewPager) findViewById(i);
        C7261l.m1865c(viewPager);
        viewPager.setAdapter(this.f24126u);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R$id.id_indication);
        C7261l.m1865c(slidingTabLayout);
        slidingTabLayout.setViewPager((ViewPager) findViewById(i));
        ViewPager viewPager2 = (ViewPager) findViewById(i);
        C7261l.m1865c(viewPager2);
        viewPager2.m22871c(new C5939c());
    }

    /* renamed from: K0 */
    public final void m5739K0(NewMessageEntity newMessageEntity) {
        View findViewById = findViewById(R$id.vw_activity_user_notification_notice);
        C7261l.m1865c(findViewById);
        int i = 0;
        findViewById.setVisibility(newMessageEntity.getNew_notice() == 1 ? 0 : 4);
        View findViewById2 = findViewById(R$id.vw_activity_user_notification_msg);
        C7261l.m1865c(findViewById2);
        if (newMessageEntity.getNew_message() != 1) {
            i = 4;
        }
        findViewById2.setVisibility(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            C5937a c5937a = this.f24126u;
            C7261l.m1865c(c5937a);
            ((MessageFragment) c5937a.mo5361v(1)).m6836T();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_notification);
        m14616B0(findViewById(R.id.toolbar));
        m5741I0();
        C7786c.m177c().m164p(this);
        m5742H0();
        C1481x.f6880a.m20602g("mine_msg");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C7786c.m177c().m162r(this);
        super.onDestroy();
    }

    @AbstractC7802m
    public final void onNoticeMsgUnReadNumberEvent(NoticeMsgUnReadNumberEvent noticeMsgUnReadNumberEvent) {
        m5742H0();
    }

    @AbstractC7802m
    public final void onNoticeUnReadNumberEvent(NoticeUnReadNumberEvent noticeUnReadNumberEvent) {
        m5742H0();
    }
}
