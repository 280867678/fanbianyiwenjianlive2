package com.seven.movie.share.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonservice.api.ApiConstant.WEB_SHARE;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.share.R;
import com.seven.movie.share.di.component.DaggerShareWebviewComponent;
import com.seven.movie.share.mvp.contract.ShareWebviewContract.View;
import com.seven.movie.share.mvp.presenter.ShareWebviewPresenter;
import org.simple.eventbus.EventBus;

@Route(path = "/share/ShareWebViewNewFragment")
public class ShareWebviewFragment extends BaseWebViewFragment<ShareWebviewPresenter> implements View {
    @BindView(2131427572)
    ImageView imgBuy;
    private boolean isActivity;
    @BindView(2131427833)
    RelativeLayout mRlBottom;
    @BindView(2131427846)
    RelativeLayout rlPromotion;
    private ShareUtils shareUtils;
    private long time;
    @BindView(2131428027)
    TextView tvDownload;
    @BindView(2131427580)
    ImageView tvPromotion;

    public boolean isWebViewTitle() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public static ShareWebviewFragment newInstance() {
        Fragment shareWebviewFragment = new ShareWebviewFragment();
        shareWebviewFragment.setArguments(new Bundle());
        return shareWebviewFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerShareWebviewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_share_webview, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    public void onLeftTitleClick() {
        ((ShareWebviewPresenter) this.mPresenter).onLeftTitleClick();
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        initView();
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("", "分享");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        ((ShareWebviewPresenter) this.mPresenter).onRightTitleClick();
    }

    public void initView() {
        this.tvDownload.getPaint().setFlags(8);
        this.tvDownload.getPaint().setAntiAlias(true);
        this.tvDownload.setText("下载app>");
        this.tvPromotion.setOnClickListener(new ShareWebviewFragment$1(this, 2000));
    }

    public void showPromotion() {
        this.mRlBottom.setVisibility(0);
        this.rlPromotion.setVisibility(0);
        this.imgBuy.setVisibility(8);
    }

    public void showBuy() {
        this.mRlBottom.setVisibility(0);
        this.rlPromotion.setVisibility(8);
        this.imgBuy.setVisibility(0);
    }

    public void hidePromotionAndBuy() {
        this.mRlBottom.setVisibility(8);
        this.rlPromotion.setVisibility(8);
        this.imgBuy.setVisibility(8);
    }

    public String getWebviewUrl() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(SessionManager.getDefault().getSessionBrand().getH5DownUrl());
        stringBuilder.append(WEB_SHARE.SHARE);
        return buildURI(stringBuilder.toString(), this.parameterMap).toString();
    }

    public void onLeftTitleClickEvent() {
        EventBus.getDefault().post("", PLAYER_CONTAINER.BACK_ACTIVITY);
    }

    @OnClick({2131428027, 2131427572})
    public void onClick(android.view.View view) {
        view = view.getId();
        if (view != R.id.tv_download) {
            if (view == R.id.img_buy) {
                StartActivityUtils.promotionVIPBuy();
            }
        }
    }

    public void shareUrl(String str) {
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        this.shareUtils.Share(getActivity(), ShareUtils.getShareContent(str));
    }

    public void onDestroy() {
        super.onDestroy();
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.onDestroy();
        }
    }

    public void showData() {
        super.showData();
        IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            ((ShareWebviewPresenter) iPresenter).initStatus(getArguments());
        }
    }

    public void killMyself() {
        getActivity().finish();
    }
}
