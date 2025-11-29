package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.kyleduo.switchbutton.SwitchButton;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.PatternLockSetttingActivity */
/* loaded from: classes6.dex */
public class PatternLockSetttingActivity extends HLWBaseActivity {
    JumpDialog jumpDialog;
    private NetModelService mNetModelService;
    LinearLayout sbLayout;
    SwitchButton sbLock;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_pattern_lock_setting;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("设置启动密码");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void checkState() {
        this.sbLock.setChecked(StringUtils.isNotEmpty(SessionManager.getDefault().getCommonCache("patternLock")) && StringUtils.isNotEmpty(SessionManager.getDefault().getSessionUser().getCellphone()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);
        this.sbLayout = (LinearLayout) findViewById(C5753R.C5758id.layout_sb);
        this.sbLock = (SwitchButton) findViewById(C5753R.C5758id.sb_lock);
        checkState();
        this.sbLock.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$PatternLockSetttingActivity$X1q6bPv0wzv7nfIMHA5ijbclpG8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PatternLockSetttingActivity.this.lambda$initWidget$2$PatternLockSetttingActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initWidget$2$PatternLockSetttingActivity(View view) {
        if (!this.sbLock.isChecked()) {
            if (this.jumpDialog == null) {
                this.jumpDialog = new JumpDialog(this);
                this.jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$PatternLockSetttingActivity$mstVYhusG__m57d6bI68rpP6b-Y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PatternLockSetttingActivity.this.lambda$null$0$PatternLockSetttingActivity(view2);
                    }
                });
                this.jumpDialog.onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$PatternLockSetttingActivity$QPt3WwQOQDtfCm9tjK4ypoOkWps
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PatternLockSetttingActivity.this.lambda$null$1$PatternLockSetttingActivity(view2);
                    }
                });
            }
            this.jumpDialog.setCanTouchOutSide();
            this.jumpDialog.show();
            this.jumpDialog.setOnlyContent("关闭开关将会清除手势密码\n是否继续？");
            return;
        }
        this.mNetModelService.showPatternLock(false, new NetModelCallback() { // from class: com.seven.movie.user.mvp.ui.activity.PatternLockSetttingActivity.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
                PatternLockSetttingActivity.this.checkState();
            }
        });
    }

    public /* synthetic */ void lambda$null$0$PatternLockSetttingActivity(View view) {
        SessionManager.getDefault().clearCommonKey("patternLock");
        this.jumpDialog.dismiss();
    }

    public /* synthetic */ void lambda$null$1$PatternLockSetttingActivity(View view) {
        this.jumpDialog.dismiss();
        this.sbLock.setChecked(true);
    }
}
