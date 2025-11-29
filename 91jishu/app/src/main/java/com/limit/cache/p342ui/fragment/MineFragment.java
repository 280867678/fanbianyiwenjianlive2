package com.limit.cache.p342ui.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.C0464b;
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
import com.blankj.utilcode.util.C3403p;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MineAdapter;
import com.limit.cache.adapter.MySignInAdapter;
import com.limit.cache.adapter.TopMenuAdapter;
import com.limit.cache.bean.MineBean;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.WatchCountChangesEvent;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p336d.C5401u;
import com.limit.cache.p339g.C5497g;
import com.limit.cache.p341i.AbstractC5557c;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import java.util.Objects;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1444b;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1474s;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.MineFragment */
/* loaded from: classes.dex */
public final class MineFragment extends LazyFragment implements AbstractC5557c {

    /* renamed from: f */
    private TopMenuAdapter f23306f;

    /* renamed from: g */
    private C5497g f23307g;

    /* renamed from: h */
    private UserInfo f23308h;

    /* renamed from: i */
    private PayAmountEntity f23309i;

    /* renamed from: j */
    private boolean f23310j;

    /* renamed from: com.limit.cache.ui.fragment.MineFragment$a */
    /* loaded from: classes.dex */
    public static final class C5578a implements C3403p.AbstractC3405b {
        C5578a() {
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: a */
        public void mo5806a(List<String> list) {
            C7261l.m1863e(list, "permissionsGranted");
            C5377i.m7527K(MineFragment.this.f13549b);
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: b */
        public void mo5805b(List<String> list, List<String> list2) {
            C7261l.m1863e(list, "permissionsDeniedForever");
            C7261l.m1863e(list2, "permissionsDenied");
            C1483z.m20581e(MineFragment.this.f13549b, "请打开相机和存储权限");
        }
    }

    /* renamed from: M */
    private final void m6827M() {
        C5401u c5401u = C5401u.f22925a;
        Context requireContext = requireContext();
        C7261l.m1864d(requireContext, "requireContext()");
        final MineAdapter mineAdapter = new MineAdapter(c5401u.m7381c(requireContext));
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
        mineAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.r
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                MineFragment.m6826N(MineAdapter.this, this, baseQuickAdapter, view5, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m6826N(MineAdapter mineAdapter, MineFragment mineFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(mineAdapter, "$mAdapter");
        C7261l.m1863e(mineFragment, "this$0");
        C5401u.f22925a.m7383a((MineBean) mineAdapter.getItem(i), mineFragment);
    }

    /* renamed from: O */
    private final void m6825O() {
        C5401u c5401u = C5401u.f22925a;
        Context requireContext = requireContext();
        C7261l.m1864d(requireContext, "requireContext()");
        this.f23306f = new TopMenuAdapter(c5401u.m7382b(requireContext), this.f23310j);
        View view = getView();
        View view2 = null;
        View findViewById = view == null ? null : view.findViewById(R$id.topRecyclerView);
        Context requireContext2 = requireContext();
        Context requireContext3 = requireContext();
        C7261l.m1864d(requireContext3, "requireContext()");
        ((RecyclerView) findViewById).setLayoutManager(new GridLayoutManager(requireContext2, c5401u.m7382b(requireContext3).size()));
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.topRecyclerView);
        }
        ((RecyclerView) view2).setAdapter(this.f23306f);
        TopMenuAdapter topMenuAdapter = this.f23306f;
        if (topMenuAdapter == null) {
            return;
        }
        topMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.o
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                MineFragment.m6824P(MineFragment.this, baseQuickAdapter, view4, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m6824P(MineFragment mineFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(mineFragment, "this$0");
        C5401u c5401u = C5401u.f22925a;
        TopMenuAdapter topMenuAdapter = mineFragment.f23306f;
        c5401u.m7383a(topMenuAdapter == null ? null : topMenuAdapter.getItem(i), mineFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public static final void m6823Q(MineFragment mineFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(mineFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        C5497g c5497g = mineFragment.f23307g;
        if (c5497g == null) {
            return;
        }
        c5497g.m7065e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public static final void m6822R(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7489y(mineFragment.getContext());
            return;
        }
        C5497g c5497g = mineFragment.f23307g;
        if (c5497g == null) {
            return;
        }
        c5497g.m7063g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m6820T(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        C5377i.m7491w(mineFragment.requireActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m6819U(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        C5377i.m7533E(mineFragment.f13549b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m6818V(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        C5377i.m7516V(mineFragment.f13549b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public static final void m6817W(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        C5377i.m7516V(mineFragment.f13549b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public static final void m6816X(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        C3403p.m14262x("CAMERA").m14272n(new C5578a()).m14260z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public static final void m6815Y(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        C5377i.m7530H(mineFragment);
        C1481x.f6880a.m20602g("mine_open_vip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public static final void m6814Z(MineFragment mineFragment, View view) {
        C7261l.m1863e(mineFragment, "this$0");
        PayAmountEntity payAmountEntity = mineFragment.f23309i;
        if (payAmountEntity == null) {
            View view2 = mineFragment.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.refreshLayout_mine))).m5122p();
        } else if (payAmountEntity == null) {
        } else {
            C5377i.m7520R(mineFragment.getContext());
            C1481x.f6880a.m20602g("mine_km_wallet");
        }
    }

    /* renamed from: a0 */
    private final void m6813a0() {
        C5383m.m7434i((CardView) requireView().findViewById(R.id.cv_view_win), (BulletinView) requireView().findViewById(R.id.bulletin_view), "2");
    }

    /* renamed from: n0 */
    private final void m6799n0(String str) {
        UserInfo userInfo = this.f23308h;
        if (userInfo == null) {
            return;
        }
        if (userInfo != null) {
            userInfo.setRe_today_view_times(str);
        }
        m6796p0(this.f23308h);
    }

    /* renamed from: o0 */
    private final void m6798o0(String str, View view, TextView textView, TextView textView2, TextView textView3) {
        String str2;
        view.setVisibility(ApplicationC5344b.f22811h.m14600i() ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            if (str.length() == 1) {
                str2 = "00";
            } else if (str.length() != 2) {
                if (str.length() > 3) {
                    str = "999";
                }
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                String substring = str.substring(0, 1);
                C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                textView.setText(substring);
                String substring2 = str.substring(1, 2);
                C7261l.m1864d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                textView2.setText(substring2);
                String substring3 = str.substring(2, 3);
                C7261l.m1864d(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                textView3.setText(substring3);
            } else {
                str2 = "0";
            }
            str = C7261l.m1857k(str2, str);
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            String substring4 = str.substring(0, 1);
            C7261l.m1864d(substring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            textView.setText(substring4);
            String substring22 = str.substring(1, 2);
            C7261l.m1864d(substring22, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            textView2.setText(substring22);
            String substring32 = str.substring(2, 3);
            C7261l.m1864d(substring32, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            textView3.setText(substring32);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0223  */
    @SuppressLint({"SetTextI18n"})
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m6796p0(UserInfo userInfo) {
        TextView textView;
        StringBuilder sb;
        String expire_time;
        ImageView imageView;
        ConstraintLayout constraintLayout;
        ImageView imageView2;
        int i;
        ImageView imageView3;
        TextView textView2;
        if (userInfo == null) {
            return;
        }
        boolean m14597l = ApplicationC5344b.f22811h.m14597l();
        View view = getView();
        View view2 = null;
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) (view == null ? null : view.findViewById(R$id.lly_mine_top_entrance))).getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        View view3 = getView();
        TextView textView3 = (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_mine));
        if (textView3 != null) {
            textView3.setTextColor(C1444b.m20711a(requireContext(), R.color.white));
        }
        String re_today_view_times = userInfo.getRe_today_view_times();
        if (re_today_view_times == null) {
            re_today_view_times = "0";
        }
        String str = re_today_view_times;
        View view4 = getView();
        View findViewById = view4 == null ? null : view4.findViewById(R$id.lly_mine_time_un_vip);
        C7261l.m1864d(findViewById, "lly_mine_time_un_vip");
        View view5 = getView();
        KeyEvent.Callback findViewById2 = view5 == null ? null : view5.findViewById(R$id.tv_mine_time_un_vip1);
        C7261l.m1864d(findViewById2, "tv_mine_time_un_vip1");
        TextView textView4 = (TextView) findViewById2;
        View view6 = getView();
        KeyEvent.Callback findViewById3 = view6 == null ? null : view6.findViewById(R$id.tv_mine_time_un_vip2);
        C7261l.m1864d(findViewById3, "tv_mine_time_un_vip2");
        TextView textView5 = (TextView) findViewById3;
        View view7 = getView();
        KeyEvent.Callback findViewById4 = view7 == null ? null : view7.findViewById(R$id.tv_mine_time_un_vip3);
        C7261l.m1864d(findViewById4, "tv_mine_time_un_vip3");
        m6798o0(str, findViewById, textView4, textView5, (TextView) findViewById4);
        int i2 = R.drawable.mine_bg;
        int i3 = -1;
        if (m14597l) {
            View view8 = getView();
            ConstraintLayout constraintLayout2 = (ConstraintLayout) (view8 == null ? null : view8.findViewById(R$id.cly_top_bg));
            if (constraintLayout2 != null) {
                constraintLayout2.setBackgroundResource(R.drawable.mine_bg);
            }
            View view9 = getView();
            ((ImageView) (view9 == null ? null : view9.findViewById(R$id.iv_login_tips_vip))).setVisibility(8);
            View view10 = getView();
            ((LinearLayout) (view10 == null ? null : view10.findViewById(R$id.lly_mine_time_vip))).setVisibility(8);
            View view11 = getView();
            ((TextView) (view11 == null ? null : view11.findViewById(R$id.tv_login_tips))).setVisibility(0);
            View view12 = getView();
            TextView textView6 = (TextView) (view12 == null ? null : view12.findViewById(R$id.tv_nick));
            if (textView6 != null) {
                textView6.setTextColor(-1);
            }
            View view13 = getView();
            ImageView imageView4 = (ImageView) (view13 == null ? null : view13.findViewById(R$id.icon_sex));
            if (imageView4 != null) {
                imageView4.setColorFilter(-1);
            }
            layoutParams2.setMargins(0, C1454b0.m20689a(requireContext(), 10), 0, 0);
            View view14 = getView();
            TextView textView7 = (TextView) (view14 == null ? null : view14.findViewById(R$id.tv_open_vip_hint));
            if (textView7 != null) {
                textView7.setText("开通VIP会员 畅享无限次观影");
            }
        } else {
            boolean m14598k = ApplicationC5344b.f22811h.m14598k();
            boolean m14599j = ApplicationC5344b.f22811h.m14599j();
            View view15 = getView();
            TextView textView8 = (TextView) (view15 == null ? null : view15.findViewById(R$id.tv_mine));
            if (textView8 != null) {
                textView8.setTextColor(C1444b.m20711a(requireContext(), ApplicationC5344b.f22811h.m14600i() ? R.color.black : R.color.white));
            }
            View view16 = getView();
            ((TextView) (view16 == null ? null : view16.findViewById(R$id.tv_open_vip))).setText(ApplicationC5344b.f22811h.m14600i() ? "立即续费" : "立即开通");
            if (m14599j) {
                View view17 = getView();
                textView = (TextView) (view17 == null ? null : view17.findViewById(R$id.tv_open_vip_hint));
                if (textView != null) {
                    sb = new StringBuilder();
                    sb.append("SVIP会员至:");
                    expire_time = userInfo.getSuper_vip_expire_time();
                    sb.append((Object) expire_time);
                    sb.append("到期");
                    textView.setText(sb.toString());
                }
                View view18 = getView();
                ((LinearLayout) (view18 != null ? null : view18.findViewById(R$id.lly_mine_time_vip))).setVisibility(0);
                View view19 = getView();
                imageView = (ImageView) (view19 != null ? null : view19.findViewById(R$id.iv_login_tips_vip));
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                View view20 = getView();
                ((TextView) (view20 != null ? null : view20.findViewById(R$id.tvFollow))).setVisibility(0);
                View view21 = getView();
                ((TextView) (view21 != null ? null : view21.findViewById(R$id.tvFans))).setVisibility(0);
                View view22 = getView();
                constraintLayout = (ConstraintLayout) (view22 != null ? null : view22.findViewById(R$id.cly_top_bg));
                if (constraintLayout != null) {
                    if (ApplicationC5344b.f22811h.m14600i()) {
                        i2 = R.drawable.mine_bg_vip;
                    }
                    constraintLayout.setBackgroundResource(i2);
                }
                View view23 = getView();
                ((TextView) (view23 != null ? null : view23.findViewById(R$id.tvFollow))).setTextColor(!ApplicationC5344b.f22811h.m14600i() ? C0464b.m24647b(requireContext(), R.color.color_33) : C0464b.m24647b(requireContext(), R.color.white));
                View view24 = getView();
                ((TextView) (view24 != null ? null : view24.findViewById(R$id.tvFans))).setTextColor(!ApplicationC5344b.f22811h.m14600i() ? C0464b.m24647b(requireContext(), R.color.color_33) : C0464b.m24647b(requireContext(), R.color.white));
                View view25 = getView();
                if (!m14599j) {
                    imageView2 = (ImageView) (view25 == null ? null : view25.findViewById(R$id.iv_login_tips_vip));
                    i = R.drawable.super_vip;
                } else {
                    imageView2 = (ImageView) (view25 == null ? null : view25.findViewById(R$id.iv_login_tips_vip));
                    i = R.drawable.icon_mine_name_vip;
                }
                imageView2.setImageResource(i);
                View view26 = getView();
                ((LinearLayout) (view26 != null ? null : view26.findViewById(R$id.lly_mine_time_vip))).setVisibility(!ApplicationC5344b.f22811h.m14600i() ? 0 : 8);
                View view27 = getView();
                ((ImageView) (view27 != null ? null : view27.findViewById(R$id.iv_login_tips_vip))).setVisibility(!ApplicationC5344b.f22811h.m14600i() ? 0 : 8);
                View view28 = getView();
                View findViewById5 = view28 != null ? null : view28.findViewById(R$id.tv_login_tips);
                ApplicationC5344b.f22811h.m14600i();
                ((TextView) findViewById5).setVisibility(8);
                View view29 = getView();
                imageView3 = (ImageView) (view29 != null ? null : view29.findViewById(R$id.icon_sex));
                if (imageView3 != null) {
                    ApplicationC5344b.f22811h.m14600i();
                    imageView3.setColorFilter(-1);
                }
                View view30 = getView();
                textView2 = (TextView) (view30 != null ? null : view30.findViewById(R$id.tv_nick));
                if (textView2 != null) {
                    if (ApplicationC5344b.f22811h.m14600i()) {
                        i3 = -16777216;
                    }
                    textView2.setTextColor(i3);
                }
                layoutParams2.setMargins(0, C1454b0.m20689a(requireContext(), 10), 0, 0);
            } else {
                if (m14598k) {
                    View view31 = getView();
                    textView = (TextView) (view31 == null ? null : view31.findViewById(R$id.tv_open_vip_hint));
                    if (textView != null) {
                        sb = new StringBuilder();
                        sb.append("VIP会员至:");
                        expire_time = userInfo.getExpire_time();
                        sb.append((Object) expire_time);
                        sb.append("到期");
                        textView.setText(sb.toString());
                    }
                } else {
                    View view32 = getView();
                    TextView textView9 = (TextView) (view32 == null ? null : view32.findViewById(R$id.tv_open_vip_hint));
                    if (textView9 != null) {
                        textView9.setText("开通VIP会员 畅享无限次观影");
                    }
                }
                View view182 = getView();
                ((LinearLayout) (view182 != null ? null : view182.findViewById(R$id.lly_mine_time_vip))).setVisibility(0);
                View view192 = getView();
                imageView = (ImageView) (view192 != null ? null : view192.findViewById(R$id.iv_login_tips_vip));
                if (imageView != null) {
                }
                View view202 = getView();
                ((TextView) (view202 != null ? null : view202.findViewById(R$id.tvFollow))).setVisibility(0);
                View view212 = getView();
                ((TextView) (view212 != null ? null : view212.findViewById(R$id.tvFans))).setVisibility(0);
                View view222 = getView();
                constraintLayout = (ConstraintLayout) (view222 != null ? null : view222.findViewById(R$id.cly_top_bg));
                if (constraintLayout != null) {
                }
                View view232 = getView();
                ((TextView) (view232 != null ? null : view232.findViewById(R$id.tvFollow))).setTextColor(!ApplicationC5344b.f22811h.m14600i() ? C0464b.m24647b(requireContext(), R.color.color_33) : C0464b.m24647b(requireContext(), R.color.white));
                View view242 = getView();
                ((TextView) (view242 != null ? null : view242.findViewById(R$id.tvFans))).setTextColor(!ApplicationC5344b.f22811h.m14600i() ? C0464b.m24647b(requireContext(), R.color.color_33) : C0464b.m24647b(requireContext(), R.color.white));
                View view252 = getView();
                if (!m14599j) {
                }
                imageView2.setImageResource(i);
                View view262 = getView();
                ((LinearLayout) (view262 != null ? null : view262.findViewById(R$id.lly_mine_time_vip))).setVisibility(!ApplicationC5344b.f22811h.m14600i() ? 0 : 8);
                View view272 = getView();
                ((ImageView) (view272 != null ? null : view272.findViewById(R$id.iv_login_tips_vip))).setVisibility(!ApplicationC5344b.f22811h.m14600i() ? 0 : 8);
                View view282 = getView();
                if (view282 != null) {
                }
                ApplicationC5344b.f22811h.m14600i();
                ((TextView) findViewById5).setVisibility(8);
                View view292 = getView();
                imageView3 = (ImageView) (view292 != null ? null : view292.findViewById(R$id.icon_sex));
                if (imageView3 != null) {
                }
                View view302 = getView();
                textView2 = (TextView) (view302 != null ? null : view302.findViewById(R$id.tv_nick));
                if (textView2 != null) {
                }
                layoutParams2.setMargins(0, C1454b0.m20689a(requireContext(), 10), 0, 0);
            }
        }
        View view33 = getView();
        if (view33 != null) {
            view2 = view33.findViewById(R$id.lly_mine_top_entrance);
        }
        ((LinearLayout) view2).setLayoutParams(layoutParams2);
        TopMenuAdapter topMenuAdapter = this.f23306f;
        if (topMenuAdapter != null) {
            C5401u c5401u = C5401u.f22925a;
            Context requireContext = requireContext();
            C7261l.m1864d(requireContext, "requireContext()");
            topMenuAdapter.setNewData(c5401u.m7382b(requireContext));
        }
        TopMenuAdapter topMenuAdapter2 = this.f23306f;
        if (topMenuAdapter2 == null) {
            return;
        }
        topMenuAdapter2.m7718b(this.f23310j);
    }

    @Override // com.limit.cache.p341i.AbstractC5557c
    /* renamed from: E */
    public void mo6829E(String str) {
        C7261l.m1863e(str, "viewTimes");
        m6799n0(str);
    }

    @Override // com.limit.cache.p341i.AbstractC5557c
    /* renamed from: F */
    public void mo6828F(MySignInEntity mySignInEntity) {
        C7261l.m1863e(mySignInEntity, "signInEntity");
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.grid_view))).setLayoutManager(new GridLayoutManager(requireContext(), 5));
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.grid_view);
        }
        ((RecyclerView) view2).setAdapter(new MySignInAdapter(R.layout.item_mine_signin, mySignInEntity.getSign()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = getView();
        View view2 = null;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout_mine));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5142I(false);
        }
        View view3 = getView();
        SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.refreshLayout_mine));
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.fragment.s
                @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
                /* renamed from: g */
                public final void mo5089g(AbstractC6190f abstractC6190f) {
                    MineFragment.m6823Q(MineFragment.this, abstractC6190f);
                }
            });
        }
        m6825O();
        m6827M();
        View view4 = getView();
        m14610J(view4 == null ? null : view4.findViewById(R$id.cly_top_bg));
        m6821S();
        m6796p0(this.f23308h);
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.tv_signin_btn);
        }
        ((TextView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                MineFragment.m6822R(MineFragment.this, view6);
            }
        });
    }

    /* renamed from: S */
    public void m6821S() {
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_login_tip))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MineFragment.m6820T(MineFragment.this, view3);
            }
        });
        View view3 = getView();
        ((XBanner) (view3 == null ? null : view3.findViewById(R$id.mine_ad))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                MineFragment.m6819U(MineFragment.this, view4);
            }
        });
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tv_nick))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                MineFragment.m6818V(MineFragment.this, view5);
            }
        });
        View view5 = getView();
        ((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_head))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                MineFragment.m6817W(MineFragment.this, view6);
            }
        });
        View view6 = getView();
        ((ImageView) (view6 == null ? null : view6.findViewById(R$id.iv_scan))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                MineFragment.m6816X(MineFragment.this, view7);
            }
        });
        View view7 = getView();
        ((LinearLayout) (view7 == null ? null : view7.findViewById(R$id.ll_vip_parent))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                MineFragment.m6815Y(MineFragment.this, view8);
            }
        });
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.ll_recharge_parent);
        }
        ((LinearLayout) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                MineFragment.m6814Z(MineFragment.this, view9);
            }
        });
    }

    @Override // com.limit.cache.p341i.AbstractC5557c
    /* renamed from: j */
    public void mo6804j(UserInfo userInfo) {
        ImageView imageView;
        int i;
        this.f23308h = userInfo;
        boolean m14597l = ApplicationC5344b.f22811h.m14597l();
        C1445c.C1446a c1446a = C1445c.f6845a;
        UserInfo userInfo2 = this.f23308h;
        View view = null;
        String avatar = userInfo2 == null ? null : userInfo2.getAvatar();
        View view2 = getView();
        View findViewById = view2 == null ? null : view2.findViewById(R$id.iv_head);
        C7261l.m1864d(findViewById, "iv_head");
        c1446a.m20706b(avatar, (ImageView) findViewById, R.drawable.ic_head_l);
        boolean z = false;
        if (this.f23308h == null || m14597l) {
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
            ImageView imageView3 = (ImageView) (view5 == null ? null : view5.findViewById(R$id.level_anchor));
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            View view6 = getView();
            ImageView imageView4 = (ImageView) (view6 == null ? null : view6.findViewById(R$id.level));
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            View view7 = getView();
            TextView textView2 = (TextView) (view7 == null ? null : view7.findViewById(R$id.tv_login_tip));
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            View view8 = getView();
            TextView textView3 = (TextView) (view8 == null ? null : view8.findViewById(R$id.tv_nick));
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            View view9 = getView();
            TextView textView4 = (TextView) (view9 == null ? null : view9.findViewById(R$id.tv_login_tip));
            if (textView4 != null) {
                textView4.setVisibility(4);
            }
            String nick_name = userInfo == null ? null : userInfo.getNick_name();
            View view10 = getView();
            C1462i.m20662k(nick_name, (TextView) (view10 == null ? null : view10.findViewById(R$id.tv_nick)));
            if (!(userInfo != null && userInfo.getSex() == 0)) {
                View view11 = getView();
                ImageView imageView5 = (ImageView) (view11 == null ? null : view11.findViewById(R$id.icon_sex));
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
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
                ImageView imageView6 = (ImageView) (view13 == null ? null : view13.findViewById(R$id.icon_sex));
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
            }
        }
        m6796p0(userInfo);
        View view14 = getView();
        if (view14 != null) {
            view = view14.findViewById(R$id.refreshLayout_mine);
        }
        ((SmartRefreshLayout) view).m5115w();
    }

    /* renamed from: m0 */
    public void m6800m0(C5497g c5497g) {
        C7261l.m1863e(c5497g, "presenter");
        this.f23307g = c5497g;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            C5497g c5497g = this.f23307g;
            if (c5497g != null) {
                c5497g.m7064f();
            }
            C5497g c5497g2 = this.f23307g;
            if (c5497g2 == null) {
                return;
            }
            c5497g2.m7068b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_mine, viewGroup, false);
        C7786c.m177c().m164p(this);
        this.f23308h = ApplicationC5344b.f22811h.m14601h();
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        C5497g c5497g;
        super.onHiddenChanged(z);
        if (z || (c5497g = this.f23307g) == null) {
            return;
        }
        c5497g.m7066d();
    }

    @AbstractC7802m
    /* renamed from: onMineNoticeMsgUnReadNumberEvent */
    public final void m6797x727f376b(MineNoticeMsgUnReadNumberEvent mineNoticeMsgUnReadNumberEvent) {
        C7261l.m1863e(mineNoticeMsgUnReadNumberEvent, "event");
        C1459g.C1460a c1460a = C1459g.f6860a;
        c1460a.m20682b("test--MineFragment", mineNoticeMsgUnReadNumberEvent.getNumber() + "");
        boolean z = mineNoticeMsgUnReadNumberEvent.getNumber() > 0;
        this.f23310j = z;
        TopMenuAdapter topMenuAdapter = this.f23306f;
        if (topMenuAdapter == null) {
            return;
        }
        topMenuAdapter.m7718b(z);
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUser(String str) {
        C5497g c5497g;
        if (!C7261l.m1867a(str, EventType.EVENT_REFRESH_OB_AMOUNT) || (c5497g = this.f23307g) == null) {
            return;
        }
        c5497g.m7064f();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C7261l.m1863e(updateUserClearInfoEvent, "e");
        View view = getView();
        View view2 = null;
        ConstraintLayout constraintLayout = (ConstraintLayout) (view == null ? null : view.findViewById(R$id.cly_top_bg));
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(R.drawable.mine_bg);
        }
        View view3 = getView();
        ((ImageView) (view3 == null ? null : view3.findViewById(R$id.iv_login_tips_vip))).setVisibility(8);
        View view4 = getView();
        ((LinearLayout) (view4 == null ? null : view4.findViewById(R$id.lly_mine_time_vip))).setVisibility(8);
        View view5 = getView();
        ((ImageView) (view5 == null ? null : view5.findViewById(R$id.level))).setVisibility(8);
        View view6 = getView();
        ((TextView) (view6 == null ? null : view6.findViewById(R$id.tvFans))).setVisibility(8);
        View view7 = getView();
        ((TextView) (view7 == null ? null : view7.findViewById(R$id.tvFollow))).setVisibility(8);
        View view8 = getView();
        ((TextView) (view8 == null ? null : view8.findViewById(R$id.tv_login_tips))).setVisibility(0);
        View view9 = getView();
        TextView textView = (TextView) (view9 == null ? null : view9.findViewById(R$id.tv_nick));
        if (textView != null) {
            textView.setTextColor(-1);
        }
        View view10 = getView();
        ImageView imageView = (ImageView) (view10 == null ? null : view10.findViewById(R$id.icon_sex));
        if (imageView != null) {
            imageView.setColorFilter(-1);
        }
        View view11 = getView();
        if (view11 != null) {
            view2 = view11.findViewById(R$id.lly_mine_top_entrance);
        }
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) view2).getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).setMargins(0, 0, 0, 0);
        C5497g c5497g = this.f23307g;
        if (c5497g != null) {
            c5497g.m7066d();
        }
        C5497g c5497g2 = this.f23307g;
        if (c5497g2 == null) {
            return;
        }
        c5497g2.m7067c();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserInfoNetworkEvent updateUserInfoNetworkEvent) {
        C7261l.m1863e(updateUserInfoNetworkEvent, "e");
        C5497g c5497g = this.f23307g;
        if (c5497g == null) {
            return;
        }
        c5497g.m7065e();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7261l.m1863e(updateUserLocalDataEvent, "e");
        C5497g c5497g = this.f23307g;
        if (c5497g != null) {
            c5497g.m7064f();
        }
        C5497g c5497g2 = this.f23307g;
        if (c5497g2 != null) {
            c5497g2.m7066d();
        }
        mo6804j(ApplicationC5344b.f22811h.m14601h());
        C5497g c5497g3 = this.f23307g;
        if (c5497g3 == null) {
            return;
        }
        c5497g3.m7067c();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onUpdateMineEvent(UpdateMineUiEvent updateMineUiEvent) {
        mo6804j(ApplicationC5344b.f22811h.m14601h());
        C5497g c5497g = this.f23307g;
        if (c5497g == null) {
            return;
        }
        c5497g.m7067c();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m6800m0(new C5497g(this));
        mo6804j(this.f23308h);
        C5497g c5497g = this.f23307g;
        if (c5497g != null) {
            c5497g.m7065e();
        }
        m6813a0();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onWatchCountChangesEvent(WatchCountChangesEvent watchCountChangesEvent) {
        C5497g c5497g = this.f23307g;
        if (c5497g == null) {
            return;
        }
        c5497g.m7066d();
    }

    @Override // com.limit.cache.p341i.AbstractC5557c
    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    /* renamed from: w */
    public void mo6795w(PayAmountEntity payAmountEntity) {
        C7261l.m1863e(payAmountEntity, "entity");
        this.f23309i = payAmountEntity;
        View view = getView();
        ((MarqueTextView) (view == null ? null : view.findViewById(R$id.tv_fragment_mine_wallet_kumi))).setText(C1474s.m20632c(Double.valueOf(payAmountEntity.getAmount())));
    }
}
