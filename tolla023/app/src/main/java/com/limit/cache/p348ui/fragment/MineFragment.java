package com.limit.cache.p348ui.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.EventType;
import com.basics.frame.bean.UpdateMineUiEvent;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserInfoNetworkEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.MarqueTextView;
import com.blankj.utilcode.util.C3476p;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MineAdapter;
import com.limit.cache.adapter.MySignInAdapter;
import com.limit.cache.bean.MineBean;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.WatchCountChangesEvent;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p341d.C5506z;
import com.limit.cache.p345g.C5624i;
import com.limit.cache.p347i.AbstractC5695e;
import com.limit.cache.p348ui.page.mine.NoticeActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1490t;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.MineFragment */
/* loaded from: classes.dex */
public final class MineFragment extends LazyFragment implements AbstractC5695e {

    /* renamed from: f */
    private C5624i f23693f;

    /* renamed from: g */
    private UserInfo f23694g;

    /* renamed from: h */
    private PayAmountEntity f23695h;

    /* renamed from: i */
    private boolean f23696i;

    /* renamed from: com.limit.cache.ui.fragment.MineFragment$a */
    /* loaded from: classes.dex */
    public static final class C5738a implements C3476p.AbstractC3478b {
        C5738a() {
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C7603l.m1980e(list, "permissionsGranted");
            C5477j.m8326Q(MineFragment.this.f13691b);
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "permissionsDeniedForever");
            C7603l.m1980e(list2, "permissionsDenied");
            C1467b0.m21713e(MineFragment.this.f13691b, "请打开相机和存储权限");
        }
    }

    /* renamed from: Q */
    private final void m7433Q() {
        C5506z c5506z = C5506z.f23208a;
        Context requireContext = requireContext();
        C7603l.m1981d(requireContext, "requireContext()");
        final MineAdapter mineAdapter = new MineAdapter(c5506z.m8167b(requireContext));
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.mMyRecyclerVIew))).setLayoutManager(new LinearLayoutManager(requireContext()));
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.mMyRecyclerVIew))).setAdapter(mineAdapter);
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.mMyRecyclerVIew);
        }
        ((RecyclerView) view2).setNestedScrollingEnabled(false);
        mineAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.v
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                MineFragment.m7432S(MineAdapter.this, this, baseQuickAdapter, view5, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public static final void m7432S(MineAdapter mineAdapter, MineFragment mineFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(mineAdapter, "$mAdapter");
        C7603l.m1980e(mineFragment, "this$0");
        C5506z.f23208a.m8168a((MineBean) mineAdapter.getItem(i), mineFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m7431T(MineFragment mineFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(mineFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        C5624i c5624i = mineFragment.f23693f;
        if (c5624i == null) {
            return;
        }
        c5624i.m7757e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m7430U(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        boolean m15534l = ApplicationC5437b.f23061h.m15534l();
        FragmentActivity requireActivity = mineFragment.requireActivity();
        if (m15534l) {
            C5477j.m8341B(requireActivity);
        } else {
            C5477j.m8322U(requireActivity, NoticeActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m7429V(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8339D(mineFragment.getContext());
            return;
        }
        C5624i c5624i = mineFragment.f23693f;
        if (c5624i == null) {
            return;
        }
        c5624i.m7755g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public static final void m7427X(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        C5477j.m8341B(mineFragment.requireActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public static final void m7426Y(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        C5477j.m8333J(mineFragment.f13691b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public static final void m7425Z(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        C5477j.m8313b0(mineFragment.f13691b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public static final void m7424a0(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        C5477j.m8313b0(mineFragment.f13691b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public static final void m7423b0(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(mineFragment.requireActivity());
        } else {
            C3476p.m15173x("CAMERA").m15183n(new C5738a()).m15171z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public static final void m7422c0(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        C5477j.m8329N(mineFragment);
        C1498z.f6887a.m21614g("mine_open_vip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d0 */
    public static final void m7421d0(MineFragment mineFragment, View view) {
        C7603l.m1980e(mineFragment, "this$0");
        PayAmountEntity payAmountEntity = mineFragment.f23695h;
        if (payAmountEntity == null) {
            View view2 = mineFragment.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.refreshLayout_mine))).m5249p();
        } else if (payAmountEntity == null) {
        } else {
            C5477j.m8318Y(mineFragment.getContext());
            C1498z.f6887a.m21614g("mine_km_wallet");
        }
    }

    /* renamed from: e0 */
    private final void m7420e0() {
        C5484n.m8226i((CardView) requireView().findViewById(R.id.cv_view_win), (BulletinView) requireView().findViewById(R.id.bulletin_view), "2");
    }

    /* renamed from: r0 */
    private final void m7405r0(String str) {
        UserInfo userInfo = this.f23694g;
        if (userInfo == null) {
            return;
        }
        if (userInfo != null) {
            userInfo.setRe_today_view_times(str);
        }
        m7403t0(this.f23694g);
    }

    /* renamed from: s0 */
    private final void m7404s0(String str) {
        TextView textView;
        String string;
        View view = null;
        if (ApplicationC5437b.f23061h.m15537i()) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.tv_watch_count);
            }
            textView = (TextView) view;
            string = "无限观影";
        } else {
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.tv_watch_count);
            }
            textView = (TextView) view;
            string = getString(R.string.view_number_hint, str);
        }
        textView.setText(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f6  */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m7403t0(UserInfo userInfo) {
        MarqueTextView marqueTextView;
        StringBuilder sb;
        String expire_time;
        ImageView imageView;
        int i;
        ImageView imageView2;
        int i2;
        if (userInfo == null) {
            return;
        }
        boolean m15534l = ApplicationC5437b.f23061h.m15534l();
        String re_today_view_times = userInfo.getRe_today_view_times();
        if (re_today_view_times == null) {
            re_today_view_times = "0";
        }
        m7404s0(re_today_view_times);
        int i3 = 8;
        View view = null;
        if (m15534l) {
            View view2 = getView();
            ((ImageView) (view2 == null ? null : view2.findViewById(R$id.iv_login_tips_vip))).setVisibility(8);
            View view3 = getView();
            MarqueTextView marqueTextView2 = (MarqueTextView) (view3 == null ? null : view3.findViewById(R$id.tv_expire_date));
            if (marqueTextView2 != null) {
                marqueTextView2.setText("开通会员 畅享无限次观影");
            }
        } else {
            boolean m15535k = ApplicationC5437b.f23061h.m15535k();
            boolean m15536j = ApplicationC5437b.f23061h.m15536j();
            View view4 = getView();
            ((TextView) (view4 == null ? null : view4.findViewById(R$id.tv_btn_now_open_vip))).setText(ApplicationC5437b.f23061h.m15537i() ? "立即续费" : "立即开通");
            if (m15536j) {
                View view5 = getView();
                marqueTextView = (MarqueTextView) (view5 == null ? null : view5.findViewById(R$id.tv_expire_date));
                if (marqueTextView != null) {
                    sb = new StringBuilder();
                    sb.append("SVIP至:");
                    expire_time = userInfo.getSuper_vip_expire_time();
                    sb.append((Object) expire_time);
                    sb.append("到期");
                    marqueTextView.setText(sb.toString());
                }
                View view6 = getView();
                if (!m15536j) {
                    imageView = (ImageView) (view6 == null ? null : view6.findViewById(R$id.iv_login_tips_vip));
                    i = R.drawable.super_vip;
                } else {
                    imageView = (ImageView) (view6 == null ? null : view6.findViewById(R$id.iv_login_tips_vip));
                    i = R.drawable.icon_mine_name_vip;
                }
                imageView.setImageResource(i);
                View view7 = getView();
                ImageView imageView3 = (ImageView) (view7 != null ? null : view7.findViewById(R$id.iv_login_tips_vip));
                if (ApplicationC5437b.f23061h.m15537i()) {
                    i3 = 0;
                }
                imageView3.setVisibility(i3);
            } else {
                if (m15535k) {
                    View view8 = getView();
                    marqueTextView = (MarqueTextView) (view8 == null ? null : view8.findViewById(R$id.tv_expire_date));
                    if (marqueTextView != null) {
                        sb = new StringBuilder();
                        sb.append("会员至:");
                        expire_time = userInfo.getExpire_time();
                        sb.append((Object) expire_time);
                        sb.append("到期");
                        marqueTextView.setText(sb.toString());
                    }
                } else {
                    View view9 = getView();
                    MarqueTextView marqueTextView3 = (MarqueTextView) (view9 == null ? null : view9.findViewById(R$id.tv_expire_date));
                    if (marqueTextView3 != null) {
                        marqueTextView3.setText("开通会员 畅享无限次观影");
                    }
                }
                View view62 = getView();
                if (!m15536j) {
                }
                imageView.setImageResource(i);
                View view72 = getView();
                ImageView imageView32 = (ImageView) (view72 != null ? null : view72.findViewById(R$id.iv_login_tips_vip));
                if (ApplicationC5437b.f23061h.m15537i()) {
                }
                imageView32.setVisibility(i3);
            }
        }
        if (this.f23696i) {
            View view10 = getView();
            if (view10 != null) {
                view = view10.findViewById(R$id.iv_msg);
            }
            imageView2 = (ImageView) view;
            i2 = R.drawable.wo_xiaoxi_liang;
        } else {
            View view11 = getView();
            if (view11 != null) {
                view = view11.findViewById(R$id.iv_msg);
            }
            imageView2 = (ImageView) view;
            i2 = R.drawable.wo_xiaoxi_hui;
        }
        imageView2.setImageResource(i2);
    }

    @Override // com.limit.cache.p347i.AbstractC5695e
    /* renamed from: H */
    public void mo7435H(String str) {
        C7603l.m1980e(str, "viewTimes");
        m7405r0(str);
    }

    @Override // com.limit.cache.p347i.AbstractC5695e
    /* renamed from: I */
    public void mo7434I(MySignInEntity mySignInEntity) {
        C7603l.m1980e(mySignInEntity, "signInEntity");
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.grid_view))).setLayoutManager(new GridLayoutManager(requireContext(), 7));
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.grid_view);
        }
        ((RecyclerView) view2).setAdapter(new MySignInAdapter(R.layout.item_mine_signin, mySignInEntity.getSign()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = getView();
        View view2 = null;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout_mine));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(false);
        }
        View view3 = getView();
        SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.refreshLayout_mine));
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.fragment.w
                @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
                /* renamed from: p */
                public final void mo5216p(AbstractC6532f abstractC6532f) {
                    MineFragment.m7431T(MineFragment.this, abstractC6532f);
                }
            });
        }
        View view4 = getView();
        ((ImageView) (view4 == null ? null : view4.findViewById(R$id.iv_msg))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                MineFragment.m7430U(MineFragment.this, view5);
            }
        });
        m7433Q();
        View view5 = getView();
        m15547M(view5 == null ? null : view5.findViewById(R$id.cly_top_bg));
        m7428W();
        m7403t0(this.f23694g);
        View view6 = getView();
        if (view6 != null) {
            view2 = view6.findViewById(R$id.tv_sign);
        }
        ((TextView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                MineFragment.m7429V(MineFragment.this, view7);
            }
        });
    }

    /* renamed from: W */
    public void m7428W() {
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_login_tip))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MineFragment.m7427X(MineFragment.this, view3);
            }
        });
        View view3 = getView();
        ((XBanner) (view3 == null ? null : view3.findViewById(R$id.mine_ad))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                MineFragment.m7426Y(MineFragment.this, view4);
            }
        });
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tv_nick))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                MineFragment.m7425Z(MineFragment.this, view5);
            }
        });
        View view5 = getView();
        ((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_head))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                MineFragment.m7424a0(MineFragment.this, view6);
            }
        });
        View view6 = getView();
        ((ImageView) (view6 == null ? null : view6.findViewById(R$id.iv_scan))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                MineFragment.m7423b0(MineFragment.this, view7);
            }
        });
        View view7 = getView();
        ((TextView) (view7 == null ? null : view7.findViewById(R$id.tv_btn_now_open_vip))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                MineFragment.m7422c0(MineFragment.this, view8);
            }
        });
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.rl_wallet);
        }
        ((RelativeLayout) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                MineFragment.m7421d0(MineFragment.this, view9);
            }
        });
    }

    @Override // com.limit.cache.p347i.AbstractC5695e
    /* renamed from: i */
    public void mo7416i(UserInfo userInfo) {
        ImageView imageView;
        int i;
        this.f23694g = userInfo;
        boolean m15534l = ApplicationC5437b.f23061h.m15534l();
        C1457d.C1458a c1458a = C1457d.f6844a;
        UserInfo userInfo2 = this.f23694g;
        View view = null;
        String avatar = userInfo2 == null ? null : userInfo2.getAvatar();
        View view2 = getView();
        View findViewById = view2 == null ? null : view2.findViewById(R$id.iv_head);
        C7603l.m1981d(findViewById, "iv_head");
        c1458a.m21749b(avatar, (ImageView) findViewById, R.drawable.ic_head_l);
        boolean z = false;
        if (this.f23694g == null || m15534l) {
            View view3 = getView();
            TextView textView = (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_nick));
            if (textView != null) {
                textView.setVisibility(4);
            }
            View view4 = getView();
            ImageView imageView2 = (ImageView) (view4 == null ? null : view4.findViewById(R$id.icon_sex));
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
            View view5 = getView();
            TextView textView2 = (TextView) (view5 == null ? null : view5.findViewById(R$id.tv_login_tip));
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            View view6 = getView();
            ((TextView) (view6 == null ? null : view6.findViewById(R$id.tv_watch_count))).setVisibility(8);
        } else {
            View view7 = getView();
            TextView textView3 = (TextView) (view7 == null ? null : view7.findViewById(R$id.tv_nick));
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            View view8 = getView();
            TextView textView4 = (TextView) (view8 == null ? null : view8.findViewById(R$id.tv_login_tip));
            if (textView4 != null) {
                textView4.setVisibility(4);
            }
            View view9 = getView();
            ((TextView) (view9 == null ? null : view9.findViewById(R$id.tv_watch_count))).setVisibility(0);
            String nick_name = userInfo == null ? null : userInfo.getNick_name();
            View view10 = getView();
            C1478j.m21679o(nick_name, (TextView) (view10 == null ? null : view10.findViewById(R$id.tv_nick)));
            if (!(userInfo != null && userInfo.getSex() == 0)) {
                View view11 = getView();
                ImageView imageView3 = (ImageView) (view11 == null ? null : view11.findViewById(R$id.icon_sex));
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                if (userInfo != null && userInfo.getSex() == 2) {
                    z = true;
                }
                View view12 = getView();
                if (z) {
                    imageView = (ImageView) (view12 == null ? null : view12.findViewById(R$id.icon_sex));
                    if (imageView != null) {
                        i = R.drawable.icon_sex_woman;
                        imageView.setImageResource(i);
                    }
                } else {
                    imageView = (ImageView) (view12 == null ? null : view12.findViewById(R$id.icon_sex));
                    if (imageView != null) {
                        i = R.drawable.icon_sex_male;
                        imageView.setImageResource(i);
                    }
                }
            } else {
                View view13 = getView();
                ImageView imageView4 = (ImageView) (view13 == null ? null : view13.findViewById(R$id.icon_sex));
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
            }
        }
        m7403t0(userInfo);
        View view14 = getView();
        if (view14 != null) {
            view = view14.findViewById(R$id.refreshLayout_mine);
        }
        ((SmartRefreshLayout) view).m5242w();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            C5624i c5624i = this.f23693f;
            if (c5624i != null) {
                c5624i.m7756f();
            }
            C5624i c5624i2 = this.f23693f;
            if (c5624i2 == null) {
                return;
            }
            c5624i2.m7760b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_mine, viewGroup, false);
        C8162c.m177c().m164p(this);
        this.f23694g = ApplicationC5437b.f23061h.m15538h();
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        C5624i c5624i;
        super.onHiddenChanged(z);
        if (z || (c5624i = this.f23693f) == null) {
            return;
        }
        c5624i.m7758d();
    }

    @AbstractC8178m
    /* renamed from: onMineNoticeMsgUnReadNumberEvent */
    public final void m7408x727f376b(MineNoticeMsgUnReadNumberEvent mineNoticeMsgUnReadNumberEvent) {
        ImageView imageView;
        int i;
        C7603l.m1980e(mineNoticeMsgUnReadNumberEvent, "event");
        C1474g.C1475a c1475a = C1474g.f6864a;
        c1475a.m21703b("test--MineFragment", mineNoticeMsgUnReadNumberEvent.getNumber() + "");
        boolean z = mineNoticeMsgUnReadNumberEvent.getNumber() > 0;
        this.f23696i = z;
        View view = null;
        if (z) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.iv_msg);
            }
            imageView = (ImageView) view;
            i = R.drawable.wo_xiaoxi_liang;
        } else {
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.iv_msg);
            }
            imageView = (ImageView) view;
            i = R.drawable.wo_xiaoxi_hui;
        }
        imageView.setImageResource(i);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUser(String str) {
        C5624i c5624i;
        if (!C7603l.m1984a(str, EventType.EVENT_REFRESH_OB_AMOUNT) || (c5624i = this.f23693f) == null) {
            return;
        }
        c5624i.m7756f();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C7603l.m1980e(updateUserClearInfoEvent, "e");
        View view = getView();
        View view2 = null;
        ((ImageView) (view == null ? null : view.findViewById(R$id.iv_login_tips_vip))).setVisibility(8);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.iv_scan);
        }
        ((ImageView) view2).setVisibility(0);
        C5624i c5624i = this.f23693f;
        if (c5624i != null) {
            c5624i.m7758d();
        }
        C5624i c5624i2 = this.f23693f;
        if (c5624i2 == null) {
            return;
        }
        c5624i2.m7759c();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserInfoNetworkEvent updateUserInfoNetworkEvent) {
        C7603l.m1980e(updateUserInfoNetworkEvent, "e");
        C5624i c5624i = this.f23693f;
        if (c5624i == null) {
            return;
        }
        c5624i.m7757e();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7603l.m1980e(updateUserLocalDataEvent, "e");
        C5624i c5624i = this.f23693f;
        if (c5624i != null) {
            c5624i.m7756f();
        }
        C5624i c5624i2 = this.f23693f;
        if (c5624i2 != null) {
            c5624i2.m7758d();
        }
        mo7416i(ApplicationC5437b.f23061h.m15538h());
        C5624i c5624i3 = this.f23693f;
        if (c5624i3 == null) {
            return;
        }
        c5624i3.m7759c();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onUpdateMineEvent(UpdateMineUiEvent updateMineUiEvent) {
        mo7416i(ApplicationC5437b.f23061h.m15538h());
        C5624i c5624i = this.f23693f;
        if (c5624i == null) {
            return;
        }
        c5624i.m7759c();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m7406q0(new C5624i(this));
        mo7416i(this.f23694g);
        C5624i c5624i = this.f23693f;
        if (c5624i != null) {
            c5624i.m7757e();
        }
        m7420e0();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onWatchCountChangesEvent(WatchCountChangesEvent watchCountChangesEvent) {
        C5624i c5624i = this.f23693f;
        if (c5624i == null) {
            return;
        }
        c5624i.m7758d();
    }

    /* renamed from: q0 */
    public void m7406q0(C5624i c5624i) {
        C7603l.m1980e(c5624i, "presenter");
        this.f23693f = c5624i;
    }

    @Override // com.limit.cache.p347i.AbstractC5695e
    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    /* renamed from: x */
    public void mo7402x(PayAmountEntity payAmountEntity) {
        C7603l.m1980e(payAmountEntity, "entity");
        this.f23695h = payAmountEntity;
        View view = getView();
        ((MarqueTextView) (view == null ? null : view.findViewById(R$id.tv_wallet_money))).setText(C1490t.m21646c(Double.valueOf(payAmountEntity.getAmount())));
    }
}
