package com.slzhibo.library.ui.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.activity.home.SearchActivity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.presenter.HomePresenter;
import com.slzhibo.library.ui.view.dialog.alert.LiveKickOutDialog;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.iview.IHomeView;
import com.slzhibo.library.ui.view.widget.ScaleTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.H265CheckPlayManage;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class MLLiveHomeFragment extends BaseFragment<HomePresenter> implements IHomeView {
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private H265CheckPlayManage h265CheckPlayManage;
    private boolean isEnableImmersionBar = true;
    private ImageView ivRank;
    private ImageView ivSearch;
    private List<LabelEntity> labelList = new ArrayList();
    private LiveKickOutDialog liveKickOutDialog;
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private HomeMenuTagAdapter menuTagAdapter;
    private MyKickOutBroadCastReceiver myKickOutBroadCastReceiver;
    private MyTokenInvalidBroadCastReceiver myTokenInvalidBroadCastReceiver;
    private TokenInvalidDialog tokenInvalidDialog;

    private class MyKickOutBroadCastReceiver extends BroadcastReceiver {
        private MyKickOutBroadCastReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (!(intent == null || TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_KICK_OUT_ACTION) == null)) {
                MLLiveHomeFragment.this.showKickOutDialog(intent.getStringExtra(ConstantUtils.RESULT_ITEM));
            }
        }
    }

    private class MyTokenInvalidBroadCastReceiver extends BroadcastReceiver {
        private MyTokenInvalidBroadCastReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (!(intent == null || TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_TOKEN_INVALID_ACTION) == null)) {
                MLLiveHomeFragment.this.showTokenInvalidDialog();
            }
        }
    }

    public void onResultError(int i) {
    }

    public void onTagListFail() {
    }

    public static MLLiveHomeFragment newInstance() {
        return newInstance(true);
    }

    public static MLLiveHomeFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        Fragment mLLiveHomeFragment = new MLLiveHomeFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        mLLiveHomeFragment.setArguments(bundle);
        return mLLiveHomeFragment;
    }

    protected HomePresenter createPresenter() {
        return new HomePresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isEnableImmersionBar = bundle.getBoolean(ConstantUtils.RESULT_FLAG, true);
    }

    public int getLayoutId() {
        return R.layout.fq_ml_fragment_live_home;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        initTitleBarStyle(view);
        this.ivSearch = (ImageView) view.findViewById(R.id.iv_search);
        this.ivRank = (ImageView) view.findViewById(R.id.iv_rank);
        this.magicIndicator = (MagicIndicator) view.findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R.id.view_pager);
        initViewPager();
        sendRequest();
        checkH265Play();
    }

    public void initListener(View view) {
        this.mStateView.setOnRetryClickListener(new -$$Lambda$MLLiveHomeFragment$XPo3shWP7pBkEzZkWYDEZHxjAkg());
        RxViewUtils.getInstance().throttleFirst(this.ivSearch, 500, new -$$Lambda$MLLiveHomeFragment$D_KcMNgja978hRe4M8kidsTu_f8());
        RxViewUtils.getInstance().throttleFirst(this.ivRank, 500, new -$$Lambda$MLLiveHomeFragment$ajQW_3Ny45QRQmB1C5z6uoaSgYs());
    }

    public /* synthetic */ void lambda$initListener$0$MLLiveHomeFragment() {
        sendRequest();
    }

    public /* synthetic */ void lambda$initListener$1$MLLiveHomeFragment(Object obj) {
        startActivity(SearchActivity.class);
        LogEventUtils.uploadSearchButtonClick();
    }

    public /* synthetic */ void lambda$initListener$2$MLLiveHomeFragment(Object obj) {
        LogManager.s("toRankingActivity");
        SLLiveSDK.getSingleton().toRankingActivity(this.mContext, 0);
    }

    private void initTitleBarStyle(android.view.View r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.isEnableImmersionBar;
        if (r0 == 0) goto L_0x001a;
    L_0x0004:
        r0 = com.slzhibo.library.R.id.title_top_view;	 Catch:{ Exception -> 0x001a }
        r2 = r2.findViewById(r0);	 Catch:{ Exception -> 0x001a }
        r0 = com.slzhibo.library.utils.immersionbar.ImmersionBar.with(r1);	 Catch:{ Exception -> 0x001a }
        r2 = r0.titleBar(r2);	 Catch:{ Exception -> 0x001a }
        r0 = 1;	 Catch:{ Exception -> 0x001a }
        r2 = r2.statusBarDarkFont(r0);	 Catch:{ Exception -> 0x001a }
        r2.init();	 Catch:{ Exception -> 0x001a }
    L_0x001a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.fragment.MLLiveHomeFragment.initTitleBarStyle(android.view.View):void");
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            public int getCount() {
                return MLLiveHomeFragment.this.fragmentList == null ? 0 : MLLiveHomeFragment.this.fragmentList.size();
            }

            public IPagerTitleView getTitleView(Context context, int i) {
                CharSequence charSequence = ((LabelEntity) MLLiveHomeFragment.this.labelList.get(i)).name;
                Object scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
                scaleTransitionPagerTitleView.setText(charSequence);
                scaleTransitionPagerTitleView.setTextSize(20.0f);
                scaleTransitionPagerTitleView.setNormalColor(MLLiveHomeFragment.this.getTabTextNormalColorRes());
                scaleTransitionPagerTitleView.setSelectedColor(MLLiveHomeFragment.this.getTabTextSelectedColorRes());
                scaleTransitionPagerTitleView.setOnClickListener(new -$$Lambda$MLLiveHomeFragment$1$j8OdWDPkjK4OZyE8PTijJ4K31JQ(this, i));
                return scaleTransitionPagerTitleView;
            }

            public /* synthetic */ void lambda$getTitleView$0$MLLiveHomeFragment$1(int i, View view) {
                MLLiveHomeFragment.this.mViewPager.setCurrentItem(i, false);
            }

            public IPagerIndicator getIndicator(Context context) {
                return MLLiveHomeFragment.this.getIPagerIndicator(context);
            }
        };
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    public void onStart() {
        super.onStart();
        registerKickDialogReceiver();
        registerTokenDialogReceiver();
    }

    public void onStop() {
        super.onStop();
        unRegisterKickDialogReceiver();
        unRegisterTokenDialogReceiver();
    }

    private void sendRequest() {
        ((HomePresenter) this.mPresenter).sendInitRequest(false, this.mStateView, true, bindToLifecycle());
    }

    private void registerKickDialogReceiver() {
        try {
            IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_KICK_OUT_ACTION);
            this.myKickOutBroadCastReceiver = new MyKickOutBroadCastReceiver();
            this.mContext.registerReceiver(this.myKickOutBroadCastReceiver, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showKickOutDialog(String str) {
        if (this.liveKickOutDialog == null) {
            this.liveKickOutDialog = LiveKickOutDialog.newInstance(str);
            this.liveKickOutDialog.show(getChildFragmentManager());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        this.liveKickOutDialog.setArguments(bundle);
        this.liveKickOutDialog.show(getChildFragmentManager());
    }

    private void unRegisterKickDialogReceiver() {
        try {
            if (this.myKickOutBroadCastReceiver != null) {
                this.mContext.unregisterReceiver(this.myKickOutBroadCastReceiver);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void registerTokenDialogReceiver() {
        try {
            IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_TOKEN_INVALID_ACTION);
            this.myTokenInvalidBroadCastReceiver = new MyTokenInvalidBroadCastReceiver();
            this.mContext.registerReceiver(this.myTokenInvalidBroadCastReceiver, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void unRegisterTokenDialogReceiver() {
        try {
            if (this.myTokenInvalidBroadCastReceiver != null) {
                this.mContext.unregisterReceiver(this.myTokenInvalidBroadCastReceiver);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initFragmentLabelList(List<LabelEntity> list) {
        list = this.fragmentList;
        if (list != null) {
            list.clear();
        }
        list = this.labelList;
        if (list != null) {
            list.clear();
        }
        addFragment(HomeAttentionFragment.newInstance(), getString(R.string.fq_home_attention));
        addFragment(MLHomeHotFragment.newInstance(), getString(R.string.fq_home_hot));
        addFragment(HomeAllFragment.newInstance(), getString(R.string.fq_home_all));
        if (SysConfigInfoManager.getInstance().isEnableLocation() != null) {
            addFragment(MLHomeNearbyFragment.newInstance(), getString(R.string.fq_ml_nearby));
        }
    }

    private void addFragment(BaseFragment baseFragment, String str) {
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            this.labelList.add(new LabelEntity(str));
        }
    }

    public void onTagListSuccess(List<LabelEntity> list) {
        try {
            initFragmentLabelList(list);
            notifyDataSetChangedViewPager();
        } catch (List<LabelEntity> list2) {
            list2.printStackTrace();
        }
    }

    private void notifyDataSetChangedViewPager() {
        this.commonNavigatorAdapter.notifyDataSetChanged();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(1, false);
        EventBus.getDefault().post(new ListDataUpdateEvent());
    }

    private void showTokenInvalidDialog() {
        BaseRxDialogFragment baseRxDialogFragment = this.tokenInvalidDialog;
        if (baseRxDialogFragment == null) {
            this.tokenInvalidDialog = TokenInvalidDialog.newInstance();
            this.tokenInvalidDialog.show(getChildFragmentManager());
            return;
        }
        baseRxDialogFragment.show(getChildFragmentManager());
    }

    private IPagerIndicator getIPagerIndicator(Context context) {
        IPagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setColors(new Integer[]{Integer.valueOf(ContextCompat.getColor(context, R.color.fq_ml_tag_indicator_1))});
        linePagerIndicator.setLineHeight((float) ConvertUtils.dp2px(4.0f));
        linePagerIndicator.setRoundRadius((float) UIUtil.dip2px(context, 3.0d));
        linePagerIndicator.setLineWidth((float) ConvertUtils.dp2px(8.0f));
        linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
        linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
        linePagerIndicator.setMode(2);
        return linePagerIndicator;
    }

    private int getTabTextNormalColorRes() {
        return ContextCompat.getColor(this.mContext, R.color.fq_msg_gray_AEAEAE);
    }

    private int getTabTextSelectedColorRes() {
        return ContextCompat.getColor(this.mContext, R.color.fq_tab_menu_text_select_color);
    }

    private void checkH265Play() {
        if (!SysConfigInfoManager.getInstance().isEnableH265checkPlay()) {
            this.h265CheckPlayManage = new H265CheckPlayManage();
            this.h265CheckPlayManage.startCheckPlay(this.mContext);
        }
    }
}
