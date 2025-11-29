package com.seven.movie.user.mvp.p113ui.activity;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.AvatarContract;
import com.seven.movie.user.mvp.presenter.AvatarPresenter;
import com.seven.movie.user.p112di.component.DaggerAvatarComponent;

@Route(path = RouterHub.USER_AVATAR)
/* renamed from: com.seven.movie.user.mvp.ui.activity.AvatarActivity */
/* loaded from: classes6.dex */
public class AvatarActivity extends HLWBasePageActivity<AvatarPresenter> implements AvatarContract.View {
    private boolean isRightBtnEnable = false;
    private RecyclerView.LayoutManager mLayoutManager;

    @Override // com.seven.movie.user.mvp.contract.AvatarContract.View
    public void setData() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerAvatarComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_avatar;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("更换头像", "保存");
        this.mTitleBarView.setRightTextColor(C5753R.C5756color.text_9f);
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        if (this.isRightBtnEnable) {
            P p = this.mPresenter;
            ((AvatarPresenter) p).setUserAvatar(((AvatarPresenter) p).getSelectAvatarId());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initRecyclerView();
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity
    public void initRecyclerView() {
        this.mLayoutManager = new GridLayoutManager(this, 3);
        this.ptrRecyclerView.configRecyclerView(this.mLayoutManager);
    }

    @Override // com.seven.movie.user.mvp.contract.AvatarContract.View
    public void setRightEnable(boolean z) {
        this.isRightBtnEnable = z;
        this.mTitleBarView.updateRightTxtColor(z ? C5753R.C5756color.text_title : C5753R.C5756color.text_9f);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
