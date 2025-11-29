package com.seven.movie.pay.mvp.p097ui.activity;

import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.CashInOderContract;
import com.seven.movie.pay.mvp.presenter.CashInOderPresenter;
import com.seven.movie.pay.p096di.component.DaggerCashInOderComponent;

/* renamed from: com.seven.movie.pay.mvp.ui.activity.CashInOderActivity */
/* loaded from: classes2.dex */
public class CashInOderActivity extends HLWBasePageActivity<CashInOderPresenter> implements CashInOderContract.View {
    public static String TOTALDRAW = "totalDraw";
    String customLink = "";
    private FeedBackServiceBizService feedBackServiceBizService;
    @BindView(2131428168)
    TextView tvInfo;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerCashInOderComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_cash_in_oder;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(ArmsUtils.getString(this, C5080R.string.cash_record), ChannelInfoMgr.getChannelInfo().isShowDedicatedService() ? "专属客服" : "客服");
        this.mTitleBarView.chooseWhiteTheme();
        Drawable drawable = ContextCompat.getDrawable(getBaseContext(), C4053R.mipmap.rchg_nav_service);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getBaseContext(), 14.0f);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        this.feedBackServiceBizService.validateWorkOrder(5, "提现", true, 0, "", "", 0, "");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this.ptrRecyclerView).withRetry(new Runnable() { // from class: com.seven.movie.pay.mvp.ui.activity.CashInOderActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    CashInOderActivity.this.onLoadRetry();
                }
            });
            this.mGloadingHolder.withData(new LoadEntity("近10天无提现记录"));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            onBackPressed();
        }
        return super.onKeyUp(i, keyEvent);
    }
}
