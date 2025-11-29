package com.blmvl.blvl.fragment;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p001v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.AppCenterActivity;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.CoinRechargeActivity;
import com.blmvl.blvl.activity.CreateCourseActivity;
import com.blmvl.blvl.activity.FansActivity;
import com.blmvl.blvl.activity.FollowActivity;
import com.blmvl.blvl.activity.HelpCenterActivity;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.activity.LiveCenterActivity;
import com.blmvl.blvl.activity.MyBoughtActivity;
import com.blmvl.blvl.activity.MyIncomeActivity;
import com.blmvl.blvl.activity.MyLikeActivity;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.activity.MyTicketActivity;
import com.blmvl.blvl.activity.PromoteEarnActivity;
import com.blmvl.blvl.activity.RegisterLoginActivity;
import com.blmvl.blvl.activity.SettingActivity;
import com.blmvl.blvl.activity.SystemNoticeActivity;
import com.blmvl.blvl.activity.WorkManageActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.blmvl.blvl.event.UserInfoChangeEvent;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p103c.p104a.p113k.VipMakerMarkUtil;
import p067e.p130f.p131a.p135d.DateFormatUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.LayoutParamsUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.WebViewUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import org1.greenrobot.eventbus.EventBus;
import org1.greenrobot.eventbus.Subscribe;

/* loaded from: classes.dex */
public class MineFragment extends AbsLazyFragment implements View.OnClickListener, OnRefreshListener {

    /* renamed from: A */
    public LinearLayout f1230A;

    /* renamed from: B */
    public LinearLayout f1231B;

    /* renamed from: C */
    public CustomTextView f1232C;

    /* renamed from: D */
    public LinearLayout f1233D;

    /* renamed from: E */
    public CustomTextView f1234E;

    /* renamed from: F */
    public LinearLayout f1235F;

    /* renamed from: G */
    public LinearLayout f1236G;

    /* renamed from: H */
    public LinearLayout f1237H;

    /* renamed from: I */
    public LinearLayout f1238I;

    /* renamed from: J */
    public ImageView f1239J;

    /* renamed from: K */
    public SmartRefreshLayout f1240K;

    /* renamed from: L */
    public TextView f1241L;

    /* renamed from: M */
    public LinearLayout f1242M;

    /* renamed from: N */
    public LinearLayout f1243N;

    /* renamed from: O */
    public TextView f1244O;

    /* renamed from: P */
    public LinearLayout f1245P;

    /* renamed from: Q */
    public LinearLayout f1246Q;

    /* renamed from: R */
    public LinearLayout f1247R;

    /* renamed from: S */
    public LinearLayout f1248S;

    /* renamed from: T */
    public ImageView f1249T;

    /* renamed from: U */
    public FrameLayout f1250U;

    /* renamed from: V */
    public LinearLayout f1251V;

    /* renamed from: W */
    public LinearLayout f1252W;

    /* renamed from: e */
    public RoundedImageView f1253e;

    /* renamed from: f */
    public TextView f1254f;

    /* renamed from: g */
    public ImageView f1255g;

    /* renamed from: h */
    public TextView f1256h;

    /* renamed from: i */
    public LinearLayout f1257i;

    /* renamed from: j */
    public LinearLayout f1258j;

    /* renamed from: k */
    public CustomTextView f1259k;

    /* renamed from: l */
    public TextView f1260l;

    /* renamed from: m */
    public LinearLayout f1261m;

    /* renamed from: n */
    public CustomTextView f1262n;

    /* renamed from: o */
    public CustomTextView f1263o;

    /* renamed from: p */
    public LinearLayout f1264p;

    /* renamed from: q */
    public CustomTextView f1265q;

    /* renamed from: r */
    public LinearLayout f1266r;

    /* renamed from: s */
    public CustomTextView f1267s;

    /* renamed from: t */
    public TextView f1268t;

    /* renamed from: u */
    public CustomTextView f1269u;

    /* renamed from: v */
    public TextView f1270v;

    /* renamed from: w */
    public CustomTextView f1271w;

    /* renamed from: x */
    public LinearLayout f1272x;

    /* renamed from: y */
    public CustomTextView f1273y;

    /* renamed from: z */
    public LinearLayout f1274z;

    /* renamed from: com.blmvl.blvl.fragment.MineFragment$a */
    /* loaded from: classes.dex */
    public class C0763a extends CommonCallback<UserBean> {
        public C0763a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(UserBean userBean) {
            MineFragment.this.f1240K.m18524d();
            MineFragment.this.m20399a(userBean);
        }
    }

    public static Fragment newInstance() {
        return new MineFragment();
    }

    /* renamed from: b */
    public final void m20396b(View view) {
        try {
            int b = ScreenUtil.m9202b((Context) Objects.requireNonNull(getContext()));
            this.f1249T = (ImageView) view.findViewById(R.id.img_top_b);
            LayoutParamsUtil.m9077a(this.f1249T, b, 125, 16);
            ViewGroup.LayoutParams layoutParams = ((ImageView) view.findViewById(R.id.img_bg_top_b)).getLayoutParams();
            layoutParams.width = b;
            layoutParams.height = (((b * 16) / 125) * 16) / 19;
            this.f1250U = (FrameLayout) view.findViewById(R.id.layout_top_b);
            LayoutParamsUtil.m9077a(this.f1250U, b, 125, 16);
            this.f1251V = (LinearLayout) view.findViewById(R.id.layout_vip_hint);
            int a = (b / 11) + DpUtil.m9101a(getContext(), 5);
            this.f1251V.setPadding(a, 0, a, 0);
            this.f1252W = (LinearLayout) view.findViewById(R.id.layout_vip_hint_left);
            ViewGroup.LayoutParams layoutParams2 = this.f1252W.getLayoutParams();
            layoutParams2.width = (b * 19) / 80;
            layoutParams2.height = -1;
            this.f1239J = (ImageView) view.findViewById(R.id.img_setting);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f1239J.getLayoutParams();
            layoutParams3.topMargin = ScreenUtil.m9201c(getContext());
            this.f1239J.setLayoutParams(layoutParams3);
            this.f1253e = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.f1254f = (TextView) view.findViewById(R.id.tv_name);
            this.f1255g = (ImageView) view.findViewById(R.id.img_vip);
            this.f1255g.setVisibility(8);
            this.f1256h = (TextView) view.findViewById(R.id.tv_video_maker_level);
            this.f1257i = (LinearLayout) view.findViewById(R.id.layout_video_maker_level);
            this.f1258j = (LinearLayout) view.findViewById(R.id.layout_mark);
            this.f1258j.setVisibility(8);
            this.f1259k = (CustomTextView) view.findViewById(R.id.tv_uid);
            this.f1260l = (TextView) view.findViewById(R.id.tv_register_or_login);
            this.f1261m = (LinearLayout) view.findViewById(R.id.layout_user_info);
            this.f1262n = (CustomTextView) view.findViewById(R.id.tv_watch_num);
            this.f1263o = (CustomTextView) view.findViewById(R.id.tv_fans_num);
            this.f1264p = (LinearLayout) view.findViewById(R.id.layout_fans);
            this.f1265q = (CustomTextView) view.findViewById(R.id.tv_follow_num);
            this.f1266r = (LinearLayout) view.findViewById(R.id.layout_follow);
            this.f1267s = (CustomTextView) view.findViewById(R.id.tv_like_num);
            this.f1268t = (TextView) view.findViewById(R.id.tv_vip_hint);
            this.f1269u = (CustomTextView) view.findViewById(R.id.tv_expire_date);
            this.f1270v = (TextView) view.findViewById(R.id.tv_renew);
            this.f1271w = (CustomTextView) view.findViewById(R.id.tv_work_num);
            this.f1272x = (LinearLayout) view.findViewById(R.id.layout_work_manage);
            this.f1273y = (CustomTextView) view.findViewById(R.id.tv_coin_num);
            this.f1274z = (LinearLayout) view.findViewById(R.id.layout_gold_recharge);
            this.f1230A = (LinearLayout) view.findViewById(R.id.layout_share);
            this.f1231B = (LinearLayout) view.findViewById(R.id.layout_promote_earn);
            this.f1232C = (CustomTextView) view.findViewById(R.id.tv_today_video_income);
            this.f1233D = (LinearLayout) view.findViewById(R.id.layout_today_video_income);
            this.f1234E = (CustomTextView) view.findViewById(R.id.tv_today_promote_income);
            this.f1235F = (LinearLayout) view.findViewById(R.id.layout_today_promote_income);
            this.f1236G = (LinearLayout) view.findViewById(R.id.layout_help);
            this.f1237H = (LinearLayout) view.findViewById(R.id.layout_group);
            this.f1238I = (LinearLayout) view.findViewById(R.id.layout_app_center);
            this.f1240K = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f1241L = (TextView) view.findViewById(R.id.tv_msg_num);
            this.f1241L.setVisibility(8);
            this.f1242M = (LinearLayout) view.findViewById(R.id.layout_system_notice);
            this.f1243N = (LinearLayout) view.findViewById(R.id.layout_live_center);
            if (SpUtil.m9573D().m9515y()) {
                this.f1243N.setVisibility(0);
            } else {
                this.f1243N.setVisibility(8);
            }
            this.f1240K.m18540a(SmartRefreshLayoutUtil.m9580a(getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.color_fcd935));
            this.f1240K.m18537a(this);
            this.f1244O = (TextView) view.findViewById(R.id.tv_coin_recharge);
            this.f1244O.setText("鑽石充值");
            this.f1245P = (LinearLayout) view.findViewById(R.id.layout_my_collect);
            this.f1246Q = (LinearLayout) view.findViewById(R.id.layout_my_bought);
            this.f1247R = (LinearLayout) view.findViewById(R.id.layout_my_ticket);
            this.f1248S = (LinearLayout) view.findViewById(R.id.layout_creation_tutorial);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        EventBus.m309d().m310c(this);
        m20396b(view);
        m20394w();
        m20399a(AppUser.getInstance().getUser());
        LogUtil.m9410a("BL_MINE_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == R.id.layout_user_info) {
                HomePageActivity.m21102a(getContext(), AppUser.getInstance().getUser().getUid());
            } else if (view.getId() == R.id.layout_fans) {
                FansActivity.m21147a(getContext(), AppUser.getInstance().getUser().getUid());
            } else if (view.getId() == R.id.layout_follow) {
                FollowActivity.m21146a(getContext(), AppUser.getInstance().getUser().getUid());
            } else if (view.getId() == R.id.img_setting) {
                SettingActivity.m20874a(getContext());
            } else if (view.getId() == R.id.layout_share) {
                MyQRCodeActivity.m21004a(getContext());
            } else if (view.getId() == R.id.layout_work_manage) {
                WorkManageActivity.m20607a(getContext());
            } else if (view.getId() == R.id.layout_gold_recharge) {
                CoinRechargeActivity.m21240a(getContext());
            } else if (view.getId() == R.id.layout_help) {
                HelpCenterActivity.m21108a(getContext());
            } else if (view.getId() == R.id.layout_group) {
                WebViewUtil.m9087a((Context) Objects.requireNonNull(getContext()), AppConfig.getInstance().getConfig().getTg());
            } else if (view.getId() == R.id.layout_promote_earn) {
                PromoteEarnActivity.m20970a(getContext());
            } else if (view.getId() == R.id.layout_today_video_income) {
                MyIncomeActivity.m21014a(getContext(), 0);
            } else if (view.getId() == R.id.layout_today_promote_income) {
                MyIncomeActivity.m21014a(getContext(), 1);
            } else if (view.getId() == R.id.layout_system_notice) {
                if (this.f1241L.getVisibility() == 0) {
                    this.f1241L.setVisibility(8);
                }
                SystemNoticeActivity.m20802a(getContext());
            } else if (view.getId() == R.id.tv_renew) {
                BuyMemberActivity.m21257a(getContext());
            } else if (view.getId() == R.id.tv_register_or_login) {
                RegisterLoginActivity.m20956a(getContext());
            } else if (view.getId() == R.id.layout_app_center) {
                AppCenterActivity.m21268a(getContext());
            } else if (view.getId() == R.id.layout_live_center) {
                IntentUtil.m9081a(getContext(), LiveCenterActivity.class);
            } else if (view.getId() == R.id.layout_my_collect) {
                IntentUtil.m9081a(getContext(), MyLikeActivity.class);
            } else if (view.getId() == R.id.layout_my_bought) {
                IntentUtil.m9081a(getContext(), MyBoughtActivity.class);
            } else if (view.getId() == R.id.layout_my_ticket) {
                IntentUtil.m9081a(getContext(), MyTicketActivity.class);
            } else if (view.getId() == R.id.layout_creation_tutorial) {
                CreateCourseActivity.m21219a(getContext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        m20395v();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRegSuccessEvent(RegSuccessEvent regSuccessEvent) {
        try {
            m20395v();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUserInfoChangeEvent(UserInfoChangeEvent userInfoChangeEvent) {
        try {
            m20399a(AppUser.getInstance().getUser());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_mine;
    }

    /* renamed from: v */
    public final void m20395v() {
        HttpUtil.m9737b(new C0763a());
    }

    /* renamed from: w */
    public final void m20394w() {
        try {
            this.f1261m.setOnClickListener(this);
            this.f1264p.setOnClickListener(this);
            this.f1266r.setOnClickListener(this);
            this.f1239J.setOnClickListener(this);
            this.f1230A.setOnClickListener(this);
            this.f1272x.setOnClickListener(this);
            this.f1274z.setOnClickListener(this);
            this.f1231B.setOnClickListener(this);
            this.f1237H.setOnClickListener(this);
            this.f1236G.setOnClickListener(this);
            this.f1233D.setOnClickListener(this);
            this.f1235F.setOnClickListener(this);
            this.f1242M.setOnClickListener(this);
            this.f1270v.setOnClickListener(this);
            this.f1260l.setOnClickListener(this);
            this.f1238I.setOnClickListener(this);
            this.f1243N.setOnClickListener(this);
            this.f1245P.setOnClickListener(this);
            this.f1246Q.setOnClickListener(this);
            this.f1247R.setOnClickListener(this);
            this.f1248S.setOnClickListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m20399a(UserBean userBean) {
        try {
            this.f1254f.setText(CustomWordUtil.m9462a(userBean.getNickname()));
            this.f1259k.setText(String.format("ID:%s", Integer.valueOf(userBean.getUid())));
            ImgLoader.m9424b(CustomWordUtil.m9462a(userBean.getAvatar_url()), this.f1253e, (int) R.mipmap.img_square_default);
            this.f1263o.setText(NumberUtil.m9067a(userBean.getFans_count(), 2));
            this.f1265q.setText(NumberUtil.m9067a(userBean.getFollowed_count(), 2));
            this.f1267s.setText(NumberUtil.m9067a(userBean.getFabulous_count(), 2));
            if (userBean.getIs_vip() == 1) {
                this.f1262n.setText("無限次");
            } else {
                this.f1262n.setText(String.format("%s/%s", Integer.valueOf(SpUtil.m9573D().m9529l()), Integer.valueOf(SpUtil.m9573D().m9520t())));
            }
            if (userBean.getMessage_tip() > 0) {
                this.f1241L.setVisibility(0);
                if (userBean.getMessage_tip() < 100) {
                    this.f1241L.setText(String.valueOf(userBean.getMessage_tip()));
                } else {
                    this.f1241L.setText(getString(R.string.str_more_msg_count));
                }
            } else {
                this.f1241L.setVisibility(8);
            }
            if (userBean.getIs_vip() == 1) {
                String format = String.format("到期時間：%s", DateFormatUtil.m9131a(userBean.getExpired_str()));
                if (userBean.getVip_level() == 4) {
                    format = "永久無限觀看";
                } else {
                    this.f1270v.setVisibility(0);
                }
                this.f1268t.setText(VipMakerMarkUtil.m9492c(userBean.getVip_level()));
                this.f1269u.setText(format);
                this.f1270v.setText(CustomWordUtil.m9463a((int) R.string.str_renew));
            } else {
                this.f1255g.setVisibility(8);
                this.f1268t.setText("普通用戶");
                this.f1269u.setText("成為會員即可無限觀看");
                this.f1270v.setText(CustomWordUtil.m9463a((int) R.string.str_open));
            }
            this.f1271w.setText(String.format("%s部", NumberUtil.m9067a(userBean.getVideos_count(), 2)));
            this.f1273y.setText(String.format("%s%s", NumberUtil.m9067a(userBean.getCoins(), 2), "鑽石"));
            this.f1232C.setText(NumberUtil.m9067a(userBean.getToday_mv_score(), 2));
            this.f1234E.setText(NumberUtil.m9067a(userBean.getToday_tui_coins(), 2));
            if (!SpUtil.m9573D().m9514z() || userBean.getIs_reg() != 1) {
                this.f1260l.setVisibility(0);
            } else {
                this.f1260l.setVisibility(4);
            }
            VipMakerMarkUtil.m9495a(this.f1258j, this.f1255g, this.f1257i, this.f1256h, userBean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20395v();
    }
}
