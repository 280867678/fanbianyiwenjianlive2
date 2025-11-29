package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.HelpCenterActivity;
import com.blmvl.blvl.bean.GameBannerDataBean;
import com.blmvl.blvl.bean.GameBean;
import com.blmvl.blvl.bean.GameInfoBean;
import com.blmvl.blvl.bean.GameTipsBean;
import com.blmvl.blvl.event.GetGameInfoEvent;
import com.blmvl.blvl.fragment.GameFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.GameAdBannerVHDelegate;
import p067e.p103c.p104a.p107e.GameTipsVHDelegate;
import p067e.p103c.p104a.p107e.HotGameVHDelegate;
import p067e.p103c.p104a.p107e.MoreGameVHDelegate;
import p067e.p103c.p104a.p108f.GameActivityDialog;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ApiUrlUtil;
import p067e.p130f.p131a.p135d.C4326m;
import p067e.p130f.p131a.p135d.ListUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class GameFragment extends AbsLazyFragment {

    /* renamed from: e */
    public String f1177e;

    /* renamed from: f */
    public RecyclerViewHelper f1178f;

    /* renamed from: g */
    public boolean f1179g = false;

    /* renamed from: h */
    public boolean f1180h = false;

    /* renamed from: i */
    public int f1181i;

    /* renamed from: j */
    public LinearLayout f1182j;

    /* renamed from: k */
    public ImageView f1183k;

    /* renamed from: b */
    public static GameFragment m20456b(String str, int i) {
        GameFragment gameFragment = new GameFragment();
        Bundle bundle = new Bundle();
        bundle.putString("data_bean", str);
        bundle.putInt("key_type", i);
        gameFragment.setArguments(bundle);
        return gameFragment;
    }

    /* renamed from: c */
    public /* synthetic */ void m20455c(View view) {
        HelpCenterActivity.m21108a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f1177e = getArguments().getString("data_bean");
            this.f1181i = getArguments().getInt("key_type", 1);
            if (!TextUtils.isEmpty(this.f1177e)) {
                m20457b(view);
                if (this.f1181i == 2) {
                    this.f1182j.setVisibility(0);
                    this.f1183k.setVisibility(0);
                    this.f1183k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            GameFragment.this.m20455c(view2);
                        }
                    });
                } else {
                    this.f1182j.setVisibility(8);
                    this.f1183k.setVisibility(8);
                }
                this.f1178f = new C0755a(getContext(), view);
                LogUtil.m9410a("BL_GAME_PAGE");
                EventBus.m309d().m310c(this);
            }
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f1178f)) {
            this.f1178f.m9392C();
        }
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onGetGameInfoEvent(GetGameInfoEvent getGameInfoEvent) {
        try {
            if (this.f1181i == 1 && ObjUtil.m9224a(this.f1178f) && !this.f1180h) {
                this.f1178f.m9390E();
                this.f1180h = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (this.f1181i == 2 && ObjUtil.m9224a(this.f1178f) && !this.f1180h) {
            this.f1178f.m9390E();
            this.f1180h = true;
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_game;
    }

    /* renamed from: a */
    public final void m20458a(List list, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey("tips")) {
                    String string = parseObject.getString("tips");
                    if (!TextUtils.isEmpty(string)) {
                        GameTipsBean gameTipsBean = new GameTipsBean();
                        gameTipsBean.setTips(string);
                        gameTipsBean.setViewRenderType(4);
                        list.add(gameTipsBean);
                    }
                }
                GameBannerDataBean gameBannerDataBean = new GameBannerDataBean();
                gameBannerDataBean.setShowVipIcon(parseObject.getBoolean("vipIcon").booleanValue());
                gameBannerDataBean.setShowMoneyIcon(parseObject.getBoolean("iconIcon").booleanValue());
                gameBannerDataBean.setBalance(parseObject.getString("balance"));
                gameBannerDataBean.setTipsText(parseObject.getString("iconText"));
                gameBannerDataBean.setHasPhone(parseObject.getIntValue("hasPhone"));
                gameBannerDataBean.setActivityUrl(parseObject.getString("active_url"));
                gameBannerDataBean.setViewRenderType(3);
                list.add(gameBannerDataBean);
                if (parseObject.containsKey("hotGame")) {
                    String string2 = parseObject.getString("hotGame");
                    if (!TextUtils.isEmpty(string2)) {
                        List<GameBean> parseArray = JSON.parseArray(string2, GameBean.class);
                        if (ListUtil.m9075b(parseArray)) {
                            GameInfoBean gameInfoBean = new GameInfoBean();
                            gameInfoBean.setTitle("热门游戏");
                            gameInfoBean.setGameBeanList(parseArray);
                            gameInfoBean.setViewRenderType(1);
                            list.add(gameInfoBean);
                        }
                    }
                }
                String m = SpUtil.m9573D().m9527m();
                if (!TextUtils.isEmpty(m)) {
                    List<GameBean> parseArray2 = JSON.parseArray(m, GameBean.class);
                    if (ListUtil.m9075b(parseArray2)) {
                        GameInfoBean gameInfoBean2 = new GameInfoBean();
                        gameInfoBean2.setTitle("最近在玩");
                        gameInfoBean2.setGameBeanList(parseArray2);
                        gameInfoBean2.setViewRenderType(2);
                        list.add(gameInfoBean2);
                    }
                }
                if (parseObject.containsKey("moreGame")) {
                    String string3 = parseObject.getString("moreGame");
                    if (!TextUtils.isEmpty(string3)) {
                        List<GameBean> parseArray3 = JSON.parseArray(string3, GameBean.class);
                        if (ListUtil.m9075b(parseArray3)) {
                            GameInfoBean gameInfoBean3 = new GameInfoBean();
                            gameInfoBean3.setTitle("更多游戏");
                            gameInfoBean3.setGameBeanList(parseArray3);
                            gameInfoBean3.setViewRenderType(2);
                            list.add(gameInfoBean3);
                        }
                    }
                }
                if (parseObject.containsKey("notice")) {
                    String string4 = parseObject.getString("notice");
                    if (!TextUtils.isEmpty(string4)) {
                        m20459a(string4, parseObject.getString("active_url"));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.GameFragment$a */
    /* loaded from: classes.dex */
    public class C0755a extends RecyclerViewHelper {
        public C0755a(Context context, View view) {
            super(context, view);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                GameFragment.this.m20458a(arrayList, str);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return arrayList;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl mo9376b(int i) {
            if (i == 1) {
                return new HotGameVHDelegate();
            }
            if (i == 2) {
                return new MoreGameVHDelegate();
            }
            if (i == 3) {
                return new GameAdBannerVHDelegate();
            }
            if (i == 4) {
                return new GameTipsVHDelegate();
            }
            return new MoreGameVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return 0;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getGameListInfo";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: s */
        public boolean mo9354s() {
            return true;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: v */
        public boolean mo9351v() {
            return false;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return ApiUrlUtil.m9219a(CustomWordUtil.m9462a(GameFragment.this.f1177e));
        }
    }

    /* renamed from: b */
    public final void m20457b(View view) {
        this.f1182j = (LinearLayout) view.findViewById(R.id.layout_title);
        this.f1183k = (ImageView) view.findViewById(R.id.img_float_customer_service);
    }

    /* renamed from: a */
    public final void m20459a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !this.f1179g) {
            C4326m.m9108a(getActivity(), new GameActivityDialog((Context) Objects.requireNonNull(getActivity()), str, str2));
            this.f1179g = true;
        }
    }
}
