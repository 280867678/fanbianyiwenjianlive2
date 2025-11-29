package com.wasai.apk.fragment;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.support.p025v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.connect.common.Constants;
import com.tencent.open.SocialConstants;
import com.wasai.apk.R;
import com.wasai.apk.activity.SearchActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AdBean;
import com.wasai.apk.bean.ConfigBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.SystemMessageBean;
import com.wasai.apk.fragment.near.DistanceFragment;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.LabelViewHolder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.tab.TabPagerLayout;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class HomeFragment extends BaseFragment {
    private boolean isGetData;
    private ViewPager mContentVp;
    private TextView retryTv;
    TranslateAnimation reverse1;
    TranslateAnimation reverse2;
    private TabPagerLayout tabPagerLayout;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_home;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mContentVp = (ViewPager) view.findViewById(R.id.content_vp);
        this.tabPagerLayout = (TabPagerLayout) view.findViewById(R.id.home_one_labels_ll);
        this.retryTv = (TextView) view.findViewById(R.id.retry_tv);
        this.retryTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.HomeFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!HomeFragment.this.isGetData) {
                    HomeFragment.this.loadAd();
                }
            }
        });
        view.findViewById(R.id.category_iv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.HomeFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                HomeFragment.this.startActivity(new Intent(HomeFragment.this.getContext(), SearchActivity.class));
            }
        });
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        setOperateTop();
    }

    private void setOperateTop() {
        if (getView() != null) {
            int i = 0;
            boolean z = AppManager.m4489h().m4491f().isWomenActor() || AppManager.m4489h().m4491f().isVipOrSVipMan();
            View findViewById = getView().findViewById(R.id.operate_top_iv);
            if (!z) {
                i = 8;
            }
            findViewById.setVisibility(i);
            if (findViewById.getVisibility() == 0 && findViewById.getTag() == null) {
                findViewById.setTag("");
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(findViewById, "translationY", 0.0f, 15.0f);
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.setRepeatCount(-1);
                ofFloat.setRepeatMode(2);
                ofFloat.setDuration(1000L);
                ofFloat.start();
            }
            if (z) {
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.HomeFragment.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        view.setClickable(false);
                        HomeFragment.this.translateTop((ImageView) view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void translateTop(ImageView imageView) {
        imageView.setImageResource(R.drawable.actor_to_top);
        imageView.getTop();
        imageView.getHeight();
        toTop(imageView);
    }

    private void translateReverse(final ImageView imageView, boolean z) {
        imageView.setVisibility(0);
        if (z) {
            imageView.setClickable(true);
            imageView.setImageResource(R.drawable.actor_to_top);
            int height = imageView.getHeight();
            if (this.reverse1 == null) {
                this.reverse1 = new TranslateAnimation(0.0f, 0.0f, height, 0.0f);
                this.reverse1.setDuration(500L);
                this.reverse1.setInterpolator(new DecelerateInterpolator());
            }
            imageView.startAnimation(this.reverse1);
            return;
        }
        imageView.setImageResource(R.drawable.actor_to_bottom);
        int top = imageView.getTop() + imageView.getHeight();
        if (this.reverse2 == null) {
            this.reverse2 = new TranslateAnimation(0.0f, 0.0f, -top, 0.0f);
            this.reverse2.setDuration(1500L);
            this.reverse2.setInterpolator(new AccelerateInterpolator());
        }
        this.reverse2.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.fragment.HomeFragment.6
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                imageView.setClickable(true);
                imageView.setImageResource(R.drawable.actor_to_top);
            }
        });
        imageView.startAnimation(this.reverse2);
    }

    private void toTop(final ImageView imageView) {
        if (getActivity() != null && !getActivity().isFinishing()) {
            String str = AppManager.m4489h().m4491f().isWomenActor() ? ChatApi.f21889cE : ChatApi.f21890cF;
            HashMap hashMap = new HashMap();
            hashMap.put("userId", this.mContext.getUserId());
            OkHttpUtils.m387e().m380a(str).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.fragment.HomeFragment.7
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i) {
                    if (HomeFragment.this.getActivity() != null && !HomeFragment.this.getActivity().isFinishing()) {
                        if (baseResponse == null) {
                            ToastUtil.m3822a(HomeFragment.this.mContext, (int) R.string.operate_top_fail);
                        } else if (baseResponse.m_istatus == 1) {
                            ToastUtil.m3822a(HomeFragment.this.mContext, (int) R.string.operate_top_success);
                        } else if (!TextUtils.isEmpty(baseResponse.m_strMessage)) {
                            ToastUtil.m3821a(HomeFragment.this.mContext, baseResponse.m_strMessage);
                        } else {
                            ToastUtil.m3822a(HomeFragment.this.mContext, (int) R.string.operate_top_fail);
                        }
                        imageView.setImageResource(R.drawable.actor_to_top);
                        imageView.setClickable(true);
                    }
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    if (HomeFragment.this.getActivity() != null && !HomeFragment.this.getActivity().isFinishing()) {
                        super.onError(eVar, exc, i);
                        ToastUtil.m3822a(HomeFragment.this.mContext, (int) R.string.operate_top_fail);
                        imageView.setImageResource(R.drawable.actor_to_top);
                        imageView.setClickable(true);
                    }
                }
            });
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        loadAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        this.retryTv.setVisibility(8);
        OkHttpUtils.m388d().m380a(ChatApi.f21925co).m383a("userId", AppManager.m4489h().m4491f().t_id + "").m383a("type", "2").m383a("page", "1").m383a("size", "100").m384a().m350b(new AjaxCallback<BaseResponse<List<AdBean>>>() { // from class: com.wasai.apk.fragment.HomeFragment.8
            /* renamed from: a */
            public void onResponse(BaseResponse<List<AdBean>> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1 || baseResponse.m_object == null || baseResponse.m_object.size() <= 0) {
                    HomeFragment.this.retryTv.setVisibility(0);
                    HomeFragment.this.mContentVp.setVisibility(8);
                } else if (!HomeFragment.this.isGetData) {
                    HomeFragment.this.isGetData = true;
                    HomeFragment.this.initLabels(baseResponse.m_object);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                HomeFragment.this.retryTv.setVisibility(0);
                HomeFragment.this.mContentVp.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initLabels(List<AdBean> list) {
        list.clear();
        AdBean adBean = new AdBean();
        adBean.t_ad_table_target = "1";
        adBean.t_ad_table_name = "推荐";
        list.add(adBean);
        AdBean adBean2 = new AdBean();
        adBean2.t_ad_table_target = "3";
        adBean2.t_ad_table_name = "女神";
        list.add(adBean2);
        AdBean adBean3 = new AdBean();
        adBean3.t_ad_table_target = "2";
        adBean3.t_ad_table_name = "活跃";
        list.add(adBean3);
        AdBean adBean4 = new AdBean();
        adBean4.t_ad_table_target = "0";
        adBean4.t_ad_table_name = "新人";
        list.add(adBean4);
        AdBean adBean5 = new AdBean();
        adBean5.t_ad_table_target = "7";
        adBean5.t_ad_table_name = "附近";
        list.add(adBean5);
        if (AppManager.m4489h().m4491f().t_sex == 0) {
            AdBean adBean6 = new AdBean();
            adBean6.t_ad_table_target = "4";
            adBean6.t_ad_table_name = "男神";
            list.add(adBean6);
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (AdBean adBean7 : list) {
            FragmentParamBuilder a = FragmentParamBuilder.m3451a();
            if ("0".equals(adBean7.t_ad_table_target)) {
                Bundle bundle = new Bundle();
                bundle.putString("queryType", "0");
                a.m3448a(HomeContentFragment.class).m3450a(bundle);
            } else if ("1".equals(adBean7.t_ad_table_target)) {
                a.m3448a(HomeBannerFragment.class);
            } else if ("2".equals(adBean7.t_ad_table_target)) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("queryType", "2");
                a.m3448a(HomeContentFragment.class).m3450a(bundle2);
            } else if ("3".equals(adBean7.t_ad_table_target)) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("queryType", "3");
                a.m3448a(HomeContentFragment.class).m3450a(bundle3);
            } else if ("4".equals(adBean7.t_ad_table_target)) {
                a.m3448a(FansFragment.class);
            } else if ("5".equals(adBean7.t_ad_table_target)) {
                a.m3448a(FocusFragment.class);
            } else if (Constants.VIA_SHARE_TYPE_INFO.equals(adBean7.t_ad_table_target)) {
                a.m3448a(VideoFragment.class);
            } else if ("7".equals(adBean7.t_ad_table_target)) {
                a.m3448a(DistanceFragment.class);
            } else if (Constants.VIA_SHARE_TYPE_PUBLISHVIDEO.equals(adBean7.t_ad_table_target)) {
                a.m3448a(RandomChatFragment.class);
            } else if ("9".equals(adBean7.t_ad_table_target)) {
                a.m3448a(HomeLabelFragment.class);
                i = i2;
            } else if (Constants.VIA_REPORT_TYPE_SHARE_TO_QQ.equals(adBean7.t_ad_table_target)) {
                a.m3448a(ActiveFragment.class);
            } else if (!TextUtils.isEmpty(adBean7.t_ad_table_target) && adBean7.t_ad_table_target.startsWith("http")) {
                Bundle bundle4 = new Bundle();
                bundle4.putString(SocialConstants.PARAM_URL, adBean7.t_ad_table_target);
                a.m3448a(WebFragment.class).m3450a(bundle4);
            }
            if (a.m3446b()) {
                a.m3447a(adBean7.t_ad_table_name);
                a.m3449a(new LabelViewHolder(this.tabPagerLayout));
                arrayList.add(a.m3445c());
                i2++;
            }
        }
        try {
            new TabFragmentAdapter(getChildFragmentManager(), this.mContentVp).m3440a(i, arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.tabPagerLayout.m3461a(this.mContentVp);
        this.mContentVp.setVisibility(0);
    }

    private void checkConfigs() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("platform", "android");
        OkHttpUtils.m387e().m380a(ChatApi.f21907cW).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ConfigBean>>() { // from class: com.wasai.apk.fragment.HomeFragment.9
            /* renamed from: a */
            public void onResponse(BaseResponse<ConfigBean> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    ConfigBean configBean = baseResponse.m_object;
                }
            }
        });
    }

    private void checkNotices() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21908cX).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<SystemMessageBean>>>() { // from class: com.wasai.apk.fragment.HomeFragment.10
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<SystemMessageBean>> baseResponse, int i) {
                PageBean<SystemMessageBean> pageBean;
                final List<SystemMessageBean> list;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (pageBean = baseResponse.m_object) != null && (list = pageBean.data) != null && list.size() > 0 && !TextUtils.isEmpty(list.get(0).t_message_content) && HomeFragment.this.getActivity() != null) {
                    HomeFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.wasai.apk.fragment.HomeFragment.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HomeFragment.this.showUpdateDialog((SystemMessageBean) list.get(0));
                        }
                    });
                }
            }
        });
    }

    public String getUserId() {
        return String.valueOf(AppManager.m4489h().m4491f().t_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpdateDialog(SystemMessageBean systemMessageBean) {
        Dialog dialog = new Dialog(getActivity(), R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_notice_layout, (ViewGroup) null);
        setNoticesDialogView(inflate, dialog, systemMessageBean);
        dialog.setContentView(inflate);
        Point point = new Point();
        getActivity().getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        if (!getActivity().isFinishing()) {
            dialog.show();
        }
    }

    private void setNoticesDialogView(View view, final Dialog dialog, final SystemMessageBean systemMessageBean) {
        TextView textView = (TextView) view.findViewById(R.id.des_tv);
        if (systemMessageBean != null && !TextUtils.isEmpty(systemMessageBean.t_message_content)) {
            textView.setText(systemMessageBean.t_message_content);
        }
        ((TextView) view.findViewById(R.id.title_tv)).setText(getString(R.string.new_notice_des));
        ((TextView) view.findViewById(R.id.read_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.HomeFragment.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                SystemMessageBean systemMessageBean2 = systemMessageBean;
                if (systemMessageBean2 == null || TextUtils.isEmpty(String.valueOf(systemMessageBean2.t_id))) {
                    ToastUtil.m3822a(HomeFragment.this.getActivity(), (int) R.string.fail_one);
                } else {
                    HomeFragment.this.setRead(dialog, String.valueOf(systemMessageBean.t_id));
                }
            }
        });
        ((TextView) view.findViewById(R.id.click_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.HomeFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRead(final Dialog dialog, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("messageId", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21909cY).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.fragment.HomeFragment.3
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    HomeFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.wasai.apk.fragment.HomeFragment.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            dialog.dismiss();
                            ToastUtil.m3822a(HomeFragment.this.getActivity(), (int) R.string.fail_one);
                        }
                    });
                } else if (HomeFragment.this.getActivity() != null) {
                    HomeFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.wasai.apk.fragment.HomeFragment.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            dialog.dismiss();
                        }
                    });
                }
            }
        });
    }
}
