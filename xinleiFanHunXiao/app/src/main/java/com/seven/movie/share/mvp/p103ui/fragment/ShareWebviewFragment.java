package com.seven.movie.share.mvp.p103ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.share.C5494R;
import com.seven.movie.share.mvp.contract.ShareWebviewContract;
import com.seven.movie.share.mvp.presenter.ShareWebviewPresenter;
import com.seven.movie.share.p102di.component.DaggerShareWebviewComponent;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.SHARE_FRAGMENT_WEB)
/* renamed from: com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment */
/* loaded from: classes4.dex */
public class ShareWebviewFragment extends BaseWebViewFragment<ShareWebviewPresenter> implements ShareWebviewContract.View {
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

    @Override // com.seven.movie.share.mvp.p103ui.fragment.BaseWebViewFragment
    public boolean isWebViewTitle() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static ShareWebviewFragment newInstance() {
        ShareWebviewFragment shareWebviewFragment = new ShareWebviewFragment();
        shareWebviewFragment.setArguments(new Bundle());
        return shareWebviewFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerShareWebviewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5494R.C5501layout.fragment_share_webview, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        ((ShareWebviewPresenter) this.mPresenter).onLeftTitleClick();
    }

    @Override // com.seven.movie.share.mvp.p103ui.fragment.BaseWebViewFragment, com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        initView();
    }

    @Override // com.seven.movie.share.mvp.p103ui.fragment.BaseWebViewFragment, com.seven.movie.common.base.HLWBaseFragment
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("", "分享");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
        ((ShareWebviewPresenter) this.mPresenter).onRightTitleClick();
    }

    public void initView() {
        this.tvDownload.getPaint().setFlags(8);
        this.tvDownload.getPaint().setAntiAlias(true);
        this.tvDownload.setText("下载app>");
        this.tvPromotion.setOnClickListener(new HOnClickListener(2000) { // from class: com.seven.movie.share.mvp.ui.fragment.ShareWebviewFragment.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((ShareWebviewPresenter) ((BaseFragment) ShareWebviewFragment.this).mPresenter).queryShareAddr(ShareWebviewFragment.this.getWebviewUrl());
            }
        });
    }

    @Override // com.seven.movie.share.mvp.contract.ShareWebviewContract.View
    public void showPromotion() {
        this.mRlBottom.setVisibility(0);
        this.rlPromotion.setVisibility(0);
        this.imgBuy.setVisibility(8);
    }

    @Override // com.seven.movie.share.mvp.contract.ShareWebviewContract.View
    public void showBuy() {
        this.mRlBottom.setVisibility(0);
        this.rlPromotion.setVisibility(8);
        this.imgBuy.setVisibility(0);
    }

    @Override // com.seven.movie.share.mvp.contract.ShareWebviewContract.View
    public void hidePromotionAndBuy() {
        this.mRlBottom.setVisibility(8);
        this.rlPromotion.setVisibility(8);
        this.imgBuy.setVisibility(8);
    }

    @Override // com.seven.movie.share.mvp.contract.ShareWebviewContract.View
    public String getWebviewUrl() {
        return buildURI(SessionManager.getDefault().getSessionBrand().getH5DownUrl() + ApiConstant.WEB_SHARE.SHARE, this.parameterMap).toString();
    }

    @Override // com.seven.movie.share.mvp.contract.ShareWebviewContract.View
    public void onLeftTitleClickEvent() {
        EventBus.getDefault().post("", EventBusHub.PLAYER_CONTAINER.BACK_ACTIVITY);
    }

    @OnClick({2131428027, 2131427572})
    public void onClick(View view) {
        int id = view.getId();
        if (id != C5494R.C5499id.tv_download && id == C5494R.C5499id.img_buy) {
            StartActivityUtils.promotionVIPBuy();
        }
    }

    @Override // com.seven.movie.share.mvp.contract.ShareWebviewContract.View
    public void shareUrl(String str) {
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        this.shareUtils.Share(getActivity(), ShareUtils.getShareContent(str));
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.onDestroy();
        }
    }

    @Override // com.seven.movie.share.mvp.p103ui.fragment.BaseWebViewFragment
    public void showData() {
        super.showData();
        P p = this.mPresenter;
        if (p != 0) {
            ((ShareWebviewPresenter) p).initStatus(getArguments());
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        getActivity().finish();
    }
}
