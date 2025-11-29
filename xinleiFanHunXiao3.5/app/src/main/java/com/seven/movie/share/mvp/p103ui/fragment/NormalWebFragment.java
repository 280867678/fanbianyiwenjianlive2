package com.seven.movie.share.mvp.p103ui.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.utils.data.ShareDataHelper;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.C5497R;
import com.slzhibo.library.utils.ConstantUtils;

@Route(path = RouterHub.COMMON_WEB)
/* renamed from: com.seven.movie.share.mvp.ui.fragment.NormalWebFragment */
/* loaded from: classes3.dex */
public class NormalWebFragment extends BaseWebViewFragment {
    private boolean hasRightIcon;
    private boolean isActivity;
    private boolean isShowTitle = true;
    private boolean isVideoMakeMoney;
    LinearLayout llWebview;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5497R.C5504layout.fragment_normal, viewGroup, false);
    }

    @Override // com.seven.movie.share.mvp.p103ui.fragment.BaseWebViewFragment, com.seven.movie.common.base.HLWBaseFragment
    protected void initTitleBarView() {
        super.initTitleBarView();
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY);
        if (!this.isShowTitleBar) {
            this.mTitleBarView.hasNoTitle();
            return;
        }
        this.isShowTitle = getArguments().getBoolean(ApiConstant.SHOW_TITLE, true);
        this.isVideoMakeMoney = getArguments().getBoolean(ApiConstant.IS_VIDEO_MAKE_MONEY, false);
        this.hasRightIcon = getArguments().getBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, false);
        if (this.isVideoMakeMoney) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("", ConstantUtils.PLACEHOLDER_STR_ONE);
            Drawable drawable = ContextCompat.getDrawable(getActivity(), C5497R.mipmap.common_nav_icon_share_black);
            int dpToPixel = (int) DeviceUtils.dpToPixel(getActivity(), 24.0f);
            drawable.setBounds(0, 0, dpToPixel, dpToPixel);
            this.mTitleBarView.setRightTxtDrawable2(drawable);
        } else if (this.hasRightIcon) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("", ConstantUtils.PLACEHOLDER_STR_ONE);
            Drawable drawable2 = ContextCompat.getDrawable(getActivity(), C5497R.mipmap.common_nav_browser);
            int dpToPixel2 = (int) DeviceUtils.dpToPixel(getActivity(), 24.0f);
            drawable2.setBounds(0, 0, dpToPixel2, dpToPixel2);
            this.mTitleBarView.setRightTxtDrawable2(drawable2);
        } else {
            this.mTitleBarView.hasBackAndTitle("");
        }
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
        if (this.isVideoMakeMoney) {
            ShareDataHelper.getInstance().initRequest();
            ShareDataHelper.getInstance().queryShareAddr(HLWurlUtils.getWebSiteUrl(), true);
        }
        if (this.hasRightIcon) {
            WebViewUtils.startWebViewActivity(getContext(), this.webUrl, "您的地址已经不存在了");
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        if (this.isActivity) {
            getActivity().finish();
        } else {
            super.onLeftTitleClick();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.share.mvp.p103ui.fragment.BaseWebViewFragment, com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.llWebview = (LinearLayout) findViewById(C5497R.C5502id.ll_webview);
        if (!this.isShowTitleBar) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(0, (int) DeviceUtils.dpToPixel(getActivity(), 24.0f), 0, 0);
            this.llWebview.setLayoutParams(layoutParams);
            ImmersionBar.with(getActivity()).statusBarDarkFont(true, 0.2f).init();
        }
    }

    @Override // com.seven.movie.share.mvp.p103ui.fragment.BaseWebViewFragment
    public boolean isWebViewTitle() {
        return this.isShowTitle;
    }
}
