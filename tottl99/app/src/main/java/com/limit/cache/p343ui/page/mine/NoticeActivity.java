package com.limit.cache.p343ui.page.mine;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC0546j;
import androidx.fragment.app.AbstractC0566p;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.base.BaseFragment;
import com.flyco.tablayout.SlidingTabLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.NoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.NoticeUnReadNumberEvent;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.MessageFragment;
import com.limit.cache.p343ui.fragment.NoticeFragment;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.NoticeActivity */
/* loaded from: classes.dex */
public final class NoticeActivity extends BaseActivity {

    /* renamed from: u */
    private C5910a f21974u;

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$a */
    /* loaded from: classes.dex */
    public static final class C5910a extends AbstractC0566p {

        /* renamed from: j */
        private final List<BaseFragment> f21975j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5910a(AbstractC0546j abstractC0546j) {
            super(abstractC0546j);
            C7234l.m30615c(abstractC0546j);
            ArrayList arrayList = new ArrayList();
            this.f21975j = arrayList;
            BaseFragment m24725U = NoticeFragment.m24725U();
            C7234l.m30616d(m24725U, "instance()");
            arrayList.add(m24725U);
            BaseFragment m24664U = MessageFragment.m24664U();
            C7234l.m30616d(m24664U, "instance()");
            arrayList.add(m24664U);
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: e */
        public int mo4931e() {
            return 2;
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: g */
        public CharSequence mo4933g(int i) {
            return "";
        }

        @Override // androidx.fragment.app.AbstractC0566p
        /* renamed from: v */
        public Fragment mo3448v(int i) {
            return this.f21975j.get(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$b */
    /* loaded from: classes.dex */
    public static final class C5911b extends AbstractC5445c<NewMessageEntity> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5911b() {
            super(r2, false);
            NoticeActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(NewMessageEntity newMessageEntity) {
            if (newMessageEntity == null) {
                return;
            }
            NoticeActivity.this.m26063K0(newMessageEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.NoticeActivity$c */
    /* loaded from: classes.dex */
    public static final class C5912c implements ViewPager.AbstractC0811j {
        C5912c() {
            NoticeActivity.this = r1;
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
            if (i != 1 || !ApplicationC5319b.f20658h.mo12209l()) {
                return;
            }
            C5352i.m23846x(NoticeActivity.this, 1);
        }
    }

    /* renamed from: H0 */
    private final void m26060H0() {
        C5456i.m24297b().mo21040i().mo24599k(C1459v.m7424f(this)).mo24598d(new C5911b());
    }

    @SuppressLint({"WrongViewCast"})
    /* renamed from: I0 */
    private final void m26061I0() {
        mo12190F0(getString(R.string.notification_title));
        m26062J0();
    }

    /* renamed from: J0 */
    private final void m26062J0() {
        this.f21974u = new C5910a(mo3155c0());
        int i = R$id.view_pager;
        ViewPager viewPager = (ViewPager) findViewById(i);
        C7234l.m30615c(viewPager);
        viewPager.setAdapter(this.f21974u);
        SlidingTabLayout slidingTabLayout = (SlidingTabLayout) findViewById(R$id.id_indication);
        C7234l.m30615c(slidingTabLayout);
        slidingTabLayout.setViewPager((ViewPager) findViewById(i));
        ViewPager viewPager2 = (ViewPager) findViewById(i);
        C7234l.m30615c(viewPager2);
        viewPager2.mo4866c(new C5912c());
    }

    /* renamed from: K0 */
    public final void m26063K0(NewMessageEntity newMessageEntity) {
        View findViewById = findViewById(R$id.vw_activity_user_notification_notice);
        C7234l.m30615c(findViewById);
        int i = 0;
        findViewById.setVisibility(newMessageEntity.getNew_notice() == 1 ? 0 : 4);
        View findViewById2 = findViewById(R$id.vw_activity_user_notification_msg);
        C7234l.m30615c(findViewById2);
        if (newMessageEntity.getNew_message() != 1) {
            i = 4;
        }
        findViewById2.setVisibility(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            C5910a c5910a = this.f21974u;
            C7234l.m30615c(c5910a);
            ((MessageFragment) c5910a.mo3448v(1)).mo21226T();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_notification);
        mo12187B0(findViewById(R.id.toolbar));
        m26061I0();
        C7759c.m32683c().mo26426p(this);
        m26060H0();
        C1463x.f6874a.mo6790g("mine_msg");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C7759c.m32683c().mo26427r(this);
        super.onDestroy();
    }

    @AbstractC7775m
    public final void onNoticeMsgUnReadNumberEvent(NoticeMsgUnReadNumberEvent noticeMsgUnReadNumberEvent) {
        m26060H0();
    }

    @AbstractC7775m
    public final void onNoticeUnReadNumberEvent(NoticeUnReadNumberEvent noticeUnReadNumberEvent) {
        m26060H0();
    }
}
