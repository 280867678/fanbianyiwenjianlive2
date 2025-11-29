package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.MypromotionContract;
import com.seven.movie.user.mvp.presenter.MypromotionPresenter;
import com.seven.movie.user.p112di.component.DaggerMypromotionComponent;
import com.seven.movie.user.p112di.module.MypromotionModule;

@Route(path = RouterHub.USER_MY_PROMOTION)
/* renamed from: com.seven.movie.user.mvp.ui.activity.MypromotionActivity */
/* loaded from: classes6.dex */
public class MypromotionActivity extends HLWBasePageActivity<MypromotionPresenter> implements MypromotionContract.View {
    @BindView(2131428853)
    TextView tvUserTitleMobile;
    @BindView(2131428854)
    TextView tvUserTitleName;
    @BindView(2131428855)
    TextView tvUserTitleTime;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerMypromotionComponent.builder().appComponent(appComponent).mypromotionModule(new MypromotionModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5749R.C5756layout.activity_mypromotion;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getBaseContext(), C5749R.string.user_my_promotion));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4089Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity().providerEmptyMyPromotion());
        }
    }

    @OnClick({2131427673})
    public void onClick(View view) {
        if (view.getId() == C5749R.C5754id.fl_search) {
            StartActivityUtils.mySearchPromotion();
        }
    }
}
