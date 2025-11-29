package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.ChangeIconUtils;
import com.seven.movie.commonres.widget.SetIconView;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.SetIconContract;
import com.seven.movie.user.mvp.presenter.SetIconPresenter;
import com.seven.movie.user.p112di.component.DaggerSetIconComponent;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.user.mvp.ui.activity.SetIconActivity */
/* loaded from: classes6.dex */
public class SetIconActivity extends HLWBaseActivity<SetIconPresenter> implements SetIconContract.View {
    JumpDialog mJumpDialog;
    private PopupWindowService mPopupWindowService;
    @BindView(2131428434)
    SetIconView svFive;
    @BindView(2131428435)
    SetIconView svFour;
    @BindView(2131428436)
    SetIconView svOne;
    @BindView(2131428439)
    SetIconView svSix;
    @BindView(2131428440)
    SetIconView svThree;
    @BindView(2131428441)
    SetIconView svTwo;
    private List<SetIconView> mSetIconViewList = new ArrayList();
    private long time = 0;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerSetIconComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_set_icon;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("设置桌面图标");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        initSetIcon();
        ((SetIconPresenter) this.mPresenter).setSelectNormalStatus(this.mSetIconViewList.size());
        ((SetIconPresenter) this.mPresenter).setSelectIcon(ChangeIconUtils.getSetIconPosition());
    }

    public void initDialog(final int i) {
        if (this.mJumpDialog == null) {
            this.mJumpDialog = new JumpDialog(this, true, false);
            this.mJumpDialog.setContent("点击“确定”退出APP\n设置的图标将会生效");
            this.mJumpDialog.setLeftText("取消");
            this.mJumpDialog.setRightText("确定");
        }
        this.mJumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$SetIconActivity$_qFglbADyEwWmYH6bR41e0lgB8w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangeIconUtils.setIcon(AppManager.getAppManager().getTopActivity(), i);
            }
        });
        this.mJumpDialog.show();
    }

    public void initSetIcon() {
        this.mSetIconViewList.add(this.svOne);
        this.mSetIconViewList.add(this.svTwo);
        this.mSetIconViewList.add(this.svThree);
        this.mSetIconViewList.add(this.svFour);
        this.mSetIconViewList.add(this.svFive);
        this.mSetIconViewList.add(this.svSix);
        for (final int i = 0; i < this.mSetIconViewList.size(); i++) {
            this.mSetIconViewList.get(i).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$SetIconActivity$owFLQpATyC4vqkYPZsPWnP1niiU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SetIconActivity.this.lambda$initSetIcon$1$SetIconActivity(i, view);
                }
            });
        }
    }

    public /* synthetic */ void lambda$initSetIcon$1$SetIconActivity(int i, View view) {
        ((SetIconPresenter) this.mPresenter).setSelectNormalStatus(this.mSetIconViewList.size());
        ((SetIconPresenter) this.mPresenter).setSelectIcon(i);
        initDialog(i);
    }

    @Override // com.seven.movie.user.mvp.contract.SetIconContract.View
    public void setNormalIcon(int i) {
        this.mSetIconViewList.get(i).setCheck(false);
    }

    @Override // com.seven.movie.user.mvp.contract.SetIconContract.View
    public void setSelectIcon(int i) {
        this.mSetIconViewList.get(i).setCheck(true);
    }
}
