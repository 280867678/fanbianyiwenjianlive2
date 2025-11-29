package com.limit.cache.p343ui.fragment;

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
import androidx.core.content.C0453b;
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
import com.blankj.utilcode.util.C3385p;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MineAdapter;
import com.limit.cache.adapter.MySignInAdapter;
import com.limit.cache.adapter.TopMenuAdapter;
import com.limit.cache.bean.MineBean;
import com.limit.cache.bean.MineNoticeMsgUnReadNumberEvent;
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.WatchCountChangesEvent;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p337d.C5376u;
import com.limit.cache.p340g.C5471g;
import com.limit.cache.p342i.AbstractC5531c;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1426b;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1456s;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p437x.p439c.C7234l;
import p478me.bakumon.library.view.BulletinView;

/* renamed from: com.limit.cache.ui.fragment.MineFragment */
/* loaded from: classes.dex */
public final class MineFragment extends LazyFragment implements AbstractC5531c {

    /* renamed from: f */
    private TopMenuAdapter f21154f;

    /* renamed from: g */
    private C5471g f21155g;

    /* renamed from: h */
    private UserInfo f21156h;

    /* renamed from: i */
    private PayAmountEntity f21157i;

    /* renamed from: j */
    private boolean f21158j;

    /* renamed from: com.limit.cache.ui.fragment.MineFragment$a */
    /* loaded from: classes.dex */
    public static final class C5552a implements C3385p.AbstractC3387b {
        C5552a() {
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: a */
        public void mo12682a(List<String> list) {
            C7234l.m30617e(list, "permissionsGranted");
            C5352i.m23809K(MineFragment.this.f13543b);
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: b */
        public void mo12683b(List<String> list, List<String> list2) {
            C7234l.m30617e(list, "permissionsDeniedForever");
            C7234l.m30617e(list2, "permissionsDenied");
            C1465z.m7463e(MineFragment.this.f13543b, "请打开相机和存储权限");
        }
    }

    /* renamed from: M */
    private final void m24678M() {
        C5376u c5376u = C5376u.f20772a;
        Context requireContext = requireContext();
        C7234l.m30616d(requireContext, "requireContext()");
        final MineAdapter mineAdapter = new MineAdapter(c5376u.mo20868c(requireContext));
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
                MineFragment.m24679N(MineAdapter.this, this, baseQuickAdapter, view5, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public static final void m24679N(MineAdapter mineAdapter, MineFragment mineFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(mineAdapter, "$mAdapter");
        C7234l.m30617e(mineFragment, "this$0");
        C5376u.f20772a.mo20866a((MineBean) mineAdapter.getItem(i), mineFragment);
    }

    /* renamed from: O */
    private final void m24680O() {
        C5376u c5376u = C5376u.f20772a;
        Context requireContext = requireContext();
        C7234l.m30616d(requireContext, "requireContext()");
        this.f21154f = new TopMenuAdapter(c5376u.mo20867b(requireContext), this.f21158j);
        View view = getView();
        View view2 = null;
        View findViewById = view == null ? null : view.findViewById(R$id.topRecyclerView);
        Context requireContext2 = requireContext();
        Context requireContext3 = requireContext();
        C7234l.m30616d(requireContext3, "requireContext()");
        ((RecyclerView) findViewById).setLayoutManager(new GridLayoutManager(requireContext2, c5376u.mo20867b(requireContext3).size()));
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.topRecyclerView);
        }
        ((RecyclerView) view2).setAdapter(this.f21154f);
        TopMenuAdapter topMenuAdapter = this.f21154f;
        if (topMenuAdapter == null) {
            return;
        }
        topMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.o
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                MineFragment.m24681P(MineFragment.this, baseQuickAdapter, view4, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public static final void m24681P(MineFragment mineFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(mineFragment, "this$0");
        C5376u c5376u = C5376u.f20772a;
        TopMenuAdapter topMenuAdapter = mineFragment.f21154f;
        c5376u.mo20866a(topMenuAdapter == null ? null : topMenuAdapter.getItem(i), mineFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public static final void m24682Q(MineFragment mineFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(mineFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        C5471g c5471g = mineFragment.f21155g;
        if (c5471g == null) {
            return;
        }
        c5471g.mo21113e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public static final void m24683R(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23847y(mineFragment.getContext());
            return;
        }
        C5471g c5471g = mineFragment.f21155g;
        if (c5471g == null) {
            return;
        }
        c5471g.mo21115g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m24684T(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        C5352i.m23845w(mineFragment.requireActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m24685U(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        C5352i.m23803E(mineFragment.f13543b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m24686V(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        C5352i.m23820V(mineFragment.f13543b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public static final void m24687W(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        C5352i.m23820V(mineFragment.f13543b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public static final void m24688X(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        C3385p.m15561x("CAMERA").mo12680n(new C5552a()).mo12681z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public static final void m24689Y(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        C5352i.m23806H(mineFragment);
        C1463x.f6874a.mo6790g("mine_open_vip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public static final void m24690Z(MineFragment mineFragment, View view) {
        C7234l.m30617e(mineFragment, "this$0");
        PayAmountEntity payAmountEntity = mineFragment.f21157i;
        if (payAmountEntity == null) {
            View view2 = mineFragment.getView();
            ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.refreshLayout_mine))).mo22380p();
        } else if (payAmountEntity == null) {
        } else {
            C5352i.m23816R(mineFragment.getContext());
            C1463x.f6874a.mo6790g("mine_km_wallet");
        }
    }

    /* renamed from: a0 */
    private final void m24691a0() {
        C5358m.m23901i((CardView) requireView().findViewById(R.id.cv_view_win), (BulletinView) requireView().findViewById(R.id.bulletin_view), "2");
    }

    /* renamed from: n0 */
    private final void m24703n0(String str) {
        UserInfo userInfo = this.f21156h;
        if (userInfo == null) {
            return;
        }
        if (userInfo != null) {
            userInfo.setRe_today_view_times(str);
        }
        m24705p0(this.f21156h);
    }

    /* renamed from: o0 */
    private final void m24704o0(String str, View view, TextView textView, TextView textView2, TextView textView3) {
        String str2;
        view.setVisibility(ApplicationC5319b.f20658h.mo12206i() ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            if (str.length() == 1) {
                str2 = "00";
            } else if (str.length() != 2) {
                if (str.length() > 3) {
                    str = "999";
                }
                Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                String substring = str.substring(0, 1);
                C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                textView.setText(substring);
                String substring2 = str.substring(1, 2);
                C7234l.m30616d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                textView2.setText(substring2);
                String substring3 = str.substring(2, 3);
                C7234l.m30616d(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                textView3.setText(substring3);
            } else {
                str2 = "0";
            }
            str = C7234l.m30623k(str2, str);
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            String substring4 = str.substring(0, 1);
            C7234l.m30616d(substring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            textView.setText(substring4);
            String substring22 = str.substring(1, 2);
            C7234l.m30616d(substring22, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            textView2.setText(substring22);
            String substring32 = str.substring(2, 3);
            C7234l.m30616d(substring32, "(this as java.lang.Strin…ing(startIndex, endIndex)");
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
    private final void m24705p0(UserInfo userInfo) {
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
        boolean mo12209l = ApplicationC5319b.f20658h.mo12209l();
        View view = getView();
        View view2 = null;
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) (view == null ? null : view.findViewById(R$id.lly_mine_top_entrance))).getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        View view3 = getView();
        TextView textView3 = (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_mine));
        if (textView3 != null) {
            textView3.setTextColor(C1426b.m7323a(requireContext(), R.color.white));
        }
        String re_today_view_times = userInfo.getRe_today_view_times();
        if (re_today_view_times == null) {
            re_today_view_times = "0";
        }
        String str = re_today_view_times;
        View view4 = getView();
        View findViewById = view4 == null ? null : view4.findViewById(R$id.lly_mine_time_un_vip);
        C7234l.m30616d(findViewById, "lly_mine_time_un_vip");
        View view5 = getView();
        KeyEvent.Callback findViewById2 = view5 == null ? null : view5.findViewById(R$id.tv_mine_time_un_vip1);
        C7234l.m30616d(findViewById2, "tv_mine_time_un_vip1");
        TextView textView4 = (TextView) findViewById2;
        View view6 = getView();
        KeyEvent.Callback findViewById3 = view6 == null ? null : view6.findViewById(R$id.tv_mine_time_un_vip2);
        C7234l.m30616d(findViewById3, "tv_mine_time_un_vip2");
        TextView textView5 = (TextView) findViewById3;
        View view7 = getView();
        KeyEvent.Callback findViewById4 = view7 == null ? null : view7.findViewById(R$id.tv_mine_time_un_vip3);
        C7234l.m30616d(findViewById4, "tv_mine_time_un_vip3");
        m24704o0(str, findViewById, textView4, textView5, (TextView) findViewById4);
        int i2 = R.drawable.mine_bg;
        int i3 = -1;
        if (mo12209l) {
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
            layoutParams2.setMargins(0, C1436b0.m7349a(requireContext(), 10), 0, 0);
            View view14 = getView();
            TextView textView7 = (TextView) (view14 == null ? null : view14.findViewById(R$id.tv_open_vip_hint));
            if (textView7 != null) {
                textView7.setText("开通VIP会员 畅享无限次观影");
            }
        } else {
            boolean mo12208k = ApplicationC5319b.f20658h.mo12208k();
            boolean mo12207j = ApplicationC5319b.f20658h.mo12207j();
            View view15 = getView();
            TextView textView8 = (TextView) (view15 == null ? null : view15.findViewById(R$id.tv_mine));
            if (textView8 != null) {
                textView8.setTextColor(C1426b.m7323a(requireContext(), ApplicationC5319b.f20658h.mo12206i() ? R.color.black : R.color.white));
            }
            View view16 = getView();
            ((TextView) (view16 == null ? null : view16.findViewById(R$id.tv_open_vip))).setText(ApplicationC5319b.f20658h.mo12206i() ? "立即续费" : "立即开通");
            if (mo12207j) {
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
                    if (ApplicationC5319b.f20658h.mo12206i()) {
                        i2 = R.drawable.mine_bg_vip;
                    }
                    constraintLayout.setBackgroundResource(i2);
                }
                View view23 = getView();
                ((TextView) (view23 != null ? null : view23.findViewById(R$id.tvFollow))).setTextColor(!ApplicationC5319b.f20658h.mo12206i() ? C0453b.m2466b(requireContext(), R.color.color_33) : C0453b.m2466b(requireContext(), R.color.white));
                View view24 = getView();
                ((TextView) (view24 != null ? null : view24.findViewById(R$id.tvFans))).setTextColor(!ApplicationC5319b.f20658h.mo12206i() ? C0453b.m2466b(requireContext(), R.color.color_33) : C0453b.m2466b(requireContext(), R.color.white));
                View view25 = getView();
                if (!mo12207j) {
                    imageView2 = (ImageView) (view25 == null ? null : view25.findViewById(R$id.iv_login_tips_vip));
                    i = R.drawable.super_vip;
                } else {
                    imageView2 = (ImageView) (view25 == null ? null : view25.findViewById(R$id.iv_login_tips_vip));
                    i = R.drawable.icon_mine_name_vip;
                }
                imageView2.setImageResource(i);
                View view26 = getView();
                ((LinearLayout) (view26 != null ? null : view26.findViewById(R$id.lly_mine_time_vip))).setVisibility(!ApplicationC5319b.f20658h.mo12206i() ? 0 : 8);
                View view27 = getView();
                ((ImageView) (view27 != null ? null : view27.findViewById(R$id.iv_login_tips_vip))).setVisibility(!ApplicationC5319b.f20658h.mo12206i() ? 0 : 8);
                View view28 = getView();
                View findViewById5 = view28 != null ? null : view28.findViewById(R$id.tv_login_tips);
                ApplicationC5319b.f20658h.mo12206i();
                ((TextView) findViewById5).setVisibility(8);
                View view29 = getView();
                imageView3 = (ImageView) (view29 != null ? null : view29.findViewById(R$id.icon_sex));
                if (imageView3 != null) {
                    ApplicationC5319b.f20658h.mo12206i();
                    imageView3.setColorFilter(-1);
                }
                View view30 = getView();
                textView2 = (TextView) (view30 != null ? null : view30.findViewById(R$id.tv_nick));
                if (textView2 != null) {
                    if (ApplicationC5319b.f20658h.mo12206i()) {
                        i3 = -16777216;
                    }
                    textView2.setTextColor(i3);
                }
                layoutParams2.setMargins(0, C1436b0.m7349a(requireContext(), 10), 0, 0);
            } else {
                if (mo12208k) {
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
                ((TextView) (view232 != null ? null : view232.findViewById(R$id.tvFollow))).setTextColor(!ApplicationC5319b.f20658h.mo12206i() ? C0453b.m2466b(requireContext(), R.color.color_33) : C0453b.m2466b(requireContext(), R.color.white));
                View view242 = getView();
                ((TextView) (view242 != null ? null : view242.findViewById(R$id.tvFans))).setTextColor(!ApplicationC5319b.f20658h.mo12206i() ? C0453b.m2466b(requireContext(), R.color.color_33) : C0453b.m2466b(requireContext(), R.color.white));
                View view252 = getView();
                if (!mo12207j) {
                }
                imageView2.setImageResource(i);
                View view262 = getView();
                ((LinearLayout) (view262 != null ? null : view262.findViewById(R$id.lly_mine_time_vip))).setVisibility(!ApplicationC5319b.f20658h.mo12206i() ? 0 : 8);
                View view272 = getView();
                ((ImageView) (view272 != null ? null : view272.findViewById(R$id.iv_login_tips_vip))).setVisibility(!ApplicationC5319b.f20658h.mo12206i() ? 0 : 8);
                View view282 = getView();
                if (view282 != null) {
                }
                ApplicationC5319b.f20658h.mo12206i();
                ((TextView) findViewById5).setVisibility(8);
                View view292 = getView();
                imageView3 = (ImageView) (view292 != null ? null : view292.findViewById(R$id.icon_sex));
                if (imageView3 != null) {
                }
                View view302 = getView();
                textView2 = (TextView) (view302 != null ? null : view302.findViewById(R$id.tv_nick));
                if (textView2 != null) {
                }
                layoutParams2.setMargins(0, C1436b0.m7349a(requireContext(), 10), 0, 0);
            }
        }
        View view33 = getView();
        if (view33 != null) {
            view2 = view33.findViewById(R$id.lly_mine_top_entrance);
        }
        ((LinearLayout) view2).setLayoutParams(layoutParams2);
        TopMenuAdapter topMenuAdapter = this.f21154f;
        if (topMenuAdapter != null) {
            C5376u c5376u = C5376u.f20772a;
            Context requireContext = requireContext();
            C7234l.m30616d(requireContext, "requireContext()");
            topMenuAdapter.setNewData(c5376u.mo20867b(requireContext));
        }
        TopMenuAdapter topMenuAdapter2 = this.f21154f;
        if (topMenuAdapter2 == null) {
            return;
        }
        topMenuAdapter2.mo19321b(this.f21158j);
    }

    @Override // com.limit.cache.p342i.AbstractC5531c
    /* renamed from: E */
    public void mo21188E(String str) {
        C7234l.m30617e(str, "viewTimes");
        m24703n0(str);
    }

    @Override // com.limit.cache.p342i.AbstractC5531c
    /* renamed from: F */
    public void mo21189F(MySignInEntity mySignInEntity) {
        C7234l.m30617e(mySignInEntity, "signInEntity");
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
    public void mo12193K() {
        View view = getView();
        View view2 = null;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout_mine));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22350I(false);
        }
        View view3 = getView();
        SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.refreshLayout_mine));
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.fragment.s
                @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
                /* renamed from: g */
                public final void mo20900g(AbstractC6163f abstractC6163f) {
                    MineFragment.m24682Q(MineFragment.this, abstractC6163f);
                }
            });
        }
        m24680O();
        m24678M();
        View view4 = getView();
        mo12192J(view4 == null ? null : view4.findViewById(R$id.cly_top_bg));
        mo21230S();
        m24705p0(this.f21156h);
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.tv_signin_btn);
        }
        ((TextView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                MineFragment.m24683R(MineFragment.this, view6);
            }
        });
    }

    /* renamed from: S */
    public void mo21230S() {
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_login_tip))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MineFragment.m24684T(MineFragment.this, view3);
            }
        });
        View view3 = getView();
        ((XBanner) (view3 == null ? null : view3.findViewById(R$id.mine_ad))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                MineFragment.m24685U(MineFragment.this, view4);
            }
        });
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tv_nick))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                MineFragment.m24686V(MineFragment.this, view5);
            }
        });
        View view5 = getView();
        ((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_head))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                MineFragment.m24687W(MineFragment.this, view6);
            }
        });
        View view6 = getView();
        ((ImageView) (view6 == null ? null : view6.findViewById(R$id.iv_scan))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                MineFragment.m24688X(MineFragment.this, view7);
            }
        });
        View view7 = getView();
        ((LinearLayout) (view7 == null ? null : view7.findViewById(R$id.ll_vip_parent))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                MineFragment.m24689Y(MineFragment.this, view8);
            }
        });
        View view8 = getView();
        if (view8 != null) {
            view2 = view8.findViewById(R$id.ll_recharge_parent);
        }
        ((LinearLayout) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                MineFragment.m24690Z(MineFragment.this, view9);
            }
        });
    }

    @Override // com.limit.cache.p342i.AbstractC5531c
    /* renamed from: j */
    public void mo21190j(UserInfo userInfo) {
        ImageView imageView;
        int i;
        this.f21156h = userInfo;
        boolean mo12209l = ApplicationC5319b.f20658h.mo12209l();
        C1427c.C1428a c1428a = C1427c.f6839a;
        UserInfo userInfo2 = this.f21156h;
        View view = null;
        String avatar = userInfo2 == null ? null : userInfo2.getAvatar();
        View view2 = getView();
        View findViewById = view2 == null ? null : view2.findViewById(R$id.iv_head);
        C7234l.m30616d(findViewById, "iv_head");
        c1428a.mo6738b(avatar, (ImageView) findViewById, R.drawable.ic_head_l);
        boolean z = false;
        if (this.f21156h == null || mo12209l) {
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
            C1444i.m7378k(nick_name, (TextView) (view10 == null ? null : view10.findViewById(R$id.tv_nick)));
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
        m24705p0(userInfo);
        View view14 = getView();
        if (view14 != null) {
            view = view14.findViewById(R$id.refreshLayout_mine);
        }
        ((SmartRefreshLayout) view).mo22393w();
    }

    /* renamed from: m0 */
    public void mo21231m0(C5471g c5471g) {
        C7234l.m30617e(c5471g, "presenter");
        this.f21155g = c5471g;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            C5471g c5471g = this.f21155g;
            if (c5471g != null) {
                c5471g.mo21114f();
            }
            C5471g c5471g2 = this.f21155g;
            if (c5471g2 == null) {
                return;
            }
            c5471g2.mo21110b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_mine, viewGroup, false);
        C7759c.m32683c().mo26426p(this);
        this.f21156h = ApplicationC5319b.f20658h.mo12205h();
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        C5471g c5471g;
        super.onHiddenChanged(z);
        if (z || (c5471g = this.f21155g) == null) {
            return;
        }
        c5471g.mo21112d();
    }

    @AbstractC7775m
    /* renamed from: onMineNoticeMsgUnReadNumberEvent */
    public final void m32924x727f376b(MineNoticeMsgUnReadNumberEvent mineNoticeMsgUnReadNumberEvent) {
        C7234l.m30617e(mineNoticeMsgUnReadNumberEvent, "event");
        C1441g.C1442a c1442a = C1441g.f6854a;
        c1442a.mo6766b("test--MineFragment", mineNoticeMsgUnReadNumberEvent.getNumber() + "");
        boolean z = mineNoticeMsgUnReadNumberEvent.getNumber() > 0;
        this.f21158j = z;
        TopMenuAdapter topMenuAdapter = this.f21154f;
        if (topMenuAdapter == null) {
            return;
        }
        topMenuAdapter.mo19321b(z);
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUser(String str) {
        C5471g c5471g;
        if (!C7234l.m30613a(str, EventType.EVENT_REFRESH_OB_AMOUNT) || (c5471g = this.f21155g) == null) {
            return;
        }
        c5471g.mo21114f();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        C7234l.m30617e(updateUserClearInfoEvent, "e");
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
        C5471g c5471g = this.f21155g;
        if (c5471g != null) {
            c5471g.mo21112d();
        }
        C5471g c5471g2 = this.f21155g;
        if (c5471g2 == null) {
            return;
        }
        c5471g2.mo21111c();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserInfoNetworkEvent updateUserInfoNetworkEvent) {
        C7234l.m30617e(updateUserInfoNetworkEvent, "e");
        C5471g c5471g = this.f21155g;
        if (c5471g == null) {
            return;
        }
        c5471g.mo21113e();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7234l.m30617e(updateUserLocalDataEvent, "e");
        C5471g c5471g = this.f21155g;
        if (c5471g != null) {
            c5471g.mo21114f();
        }
        C5471g c5471g2 = this.f21155g;
        if (c5471g2 != null) {
            c5471g2.mo21112d();
        }
        mo21190j(ApplicationC5319b.f20658h.mo12205h());
        C5471g c5471g3 = this.f21155g;
        if (c5471g3 == null) {
            return;
        }
        c5471g3.mo21111c();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onUpdateMineEvent(UpdateMineUiEvent updateMineUiEvent) {
        mo21190j(ApplicationC5319b.f20658h.mo12205h());
        C5471g c5471g = this.f21155g;
        if (c5471g == null) {
            return;
        }
        c5471g.mo21111c();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        mo21231m0(new C5471g(this));
        mo21190j(this.f21156h);
        C5471g c5471g = this.f21155g;
        if (c5471g != null) {
            c5471g.mo21113e();
        }
        m24691a0();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onWatchCountChangesEvent(WatchCountChangesEvent watchCountChangesEvent) {
        C5471g c5471g = this.f21155g;
        if (c5471g == null) {
            return;
        }
        c5471g.mo21112d();
    }

    @Override // com.limit.cache.p342i.AbstractC5531c
    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    /* renamed from: w */
    public void mo21191w(PayAmountEntity payAmountEntity) {
        C7234l.m30617e(payAmountEntity, "entity");
        this.f21157i = payAmountEntity;
        View view = getView();
        ((MarqueTextView) (view == null ? null : view.findViewById(R$id.tv_fragment_mine_wallet_kumi))).setText(C1456s.m7413c(Double.valueOf(payAmountEntity.getAmount())));
    }
}
