package com.seven.movie.share.mvp.ui.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.utils.data.ShareDataHelper;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.R;
import com.slzhibo.library.utils.ConstantUtils;

@Route(path = "/common/NormalWebFragment")
public class NormalWebFragment extends BaseWebViewFragment {
    private boolean hasRightIcon;
    private boolean isActivity;
    private boolean isShowTitle = true;
    private boolean isVideoMakeMoney;
    LinearLayout llWebview;

    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_normal, viewGroup, false);
    }

    protected void initTitleBarView() {
        super.initTitleBarView();
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY);
        if (this.isShowTitleBar) {
            this.isShowTitle = getArguments().getBoolean(ApiConstant.SHOW_TITLE, true);
            this.isVideoMakeMoney = getArguments().getBoolean(ApiConstant.IS_VIDEO_MAKE_MONEY, false);
            this.hasRightIcon = getArguments().getBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, false);
            boolean z = this.isVideoMakeMoney;
            String str = ConstantUtils.PLACEHOLDER_STR_ONE;
            String str2 = "";
            Drawable drawable;
            int dpToPixel;
            if (z) {
                this.mTitleBarView.hasBackAndTitleAndRTxt(str2, str);
                drawable = ContextCompat.getDrawable(getActivity(), R.mipmap.common_nav_icon_share_black);
                dpToPixel = (int) DeviceUtils.dpToPixel(getActivity(), 24.0f);
                drawable.setBounds(0, 0, dpToPixel, dpToPixel);
                this.mTitleBarView.setRightTxtDrawable2(drawable);
            } else if (this.hasRightIcon) {
                this.mTitleBarView.hasBackAndTitleAndRTxt(str2, str);
                drawable = ContextCompat.getDrawable(getActivity(), R.mipmap.common_nav_browser);
                dpToPixel = (int) DeviceUtils.dpToPixel(getActivity(), 24.0f);
                drawable.setBounds(0, 0, dpToPixel, dpToPixel);
                this.mTitleBarView.setRightTxtDrawable2(drawable);
            } else {
                this.mTitleBarView.hasBackAndTitle(str2);
            }
            this.mTitleBarView.chooseWhiteTheme();
            return;
        }
        this.mTitleBarView.hasNoTitle();
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        if (this.isVideoMakeMoney) {
            ShareDataHelper.getInstance().initRequest();
            ShareDataHelper.getInstance().queryShareAddr(HLWurlUtils.getWebSiteUrl(), true);
        }
        if (this.hasRightIcon) {
            WebViewUtils.startWebViewActivity(getContext(), this.webUrl, "您的地址已经不存在了");
        }
    }

    public void onLeftTitleClick() {
        if (this.isActivity) {
            getActivity().finish();
        } else {
            super.onLeftTitleClick();
        }
    }

    public void initWidget() {
        super.initWidget();
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.llWebview = (LinearLayout) findViewById(R.id.ll_webview);
        if (this.isShowTitleBar == null) {
            bundle = new LayoutParams(-1, -1);
            bundle.setMargins(0, (int) DeviceUtils.dpToPixel(getActivity(), 24.0f), 0, 0);
            this.llWebview.setLayoutParams(bundle);
            ImmersionBar.with(getActivity()).statusBarDarkFont(true, 0.2f).init();
        }
    }

    public boolean isWebViewTitle() {
        return this.isShowTitle;
    }
}
