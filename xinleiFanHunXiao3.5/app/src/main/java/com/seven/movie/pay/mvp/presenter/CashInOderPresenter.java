package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.CashInOderContract;
import com.seven.movie.pay.mvp.model.entity.rep.CashInOrderp;
import com.seven.movie.pay.mvp.p097ui.activity.CashInOderActivity;
import com.seven.movie.pay.mvp.p097ui.adapter.CashInOderAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class CashInOderPresenter extends HLWBasePagePresenter<CashInOderContract.Model, CashInOderContract.View, List<CashInOrderp>> {
    static int walletType;
    private CashInOderAdapter cashInOderAdapter;
    DedicatedServiceBizService mDedicatedServiceBizService = (DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);
    PayModelService mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);

    @Inject
    public CashInOderPresenter(CashInOderContract.Model model, CashInOderContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context, double d) {
        Intent intent = new Intent(context, CashInOderActivity.class);
        intent.putExtra(CashInOderActivity.TOTALDRAW, d);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.cashInOderAdapter = new CashInOderAdapter(C5080R.C5087layout.item_withdraw_order);
        this.cashInOderAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.pay.mvp.presenter.CashInOderPresenter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
                final CashInOrderp cashInOrderp = CashInOderPresenter.this.cashInOderAdapter.getData().get(i);
                if (view.getId() != C5080R.C5085id.tv_reason) {
                    return;
                }
                if (cashInOrderp.isShow()) {
                    JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
                    jumpDialog.setTtitle("查看原因");
                    jumpDialog.setContent(cashInOrderp.getResultMsg());
                    jumpDialog.show();
                    jumpDialog.setStatus(1);
                } else if (cashInOrderp.isCancel()) {
                    JumpDialog jumpDialog2 = new JumpDialog(AppManager.getAppManager().getTopActivity());
                    jumpDialog2.setTtitle("USDT取消申请");
                    jumpDialog2.setContentSize(14);
                    jumpDialog2.setContentColor(C5080R.C5083color.text_66);
                    jumpDialog2.setContentSpannable(TextStyleUtils.getSelectStyleText(((CashInOderContract.View) ((BasePresenter) CashInOderPresenter.this).mRootView).getHActivity(), "您本次申请的款项将于" + cashInOrderp.getTime() + "处理打款请问您是否需要取消申请?", cashInOrderp.getTime(), C5080R.C5083color.red));
                    jumpDialog2.setLeftText("关闭");
                    jumpDialog2.setRightText("取消申请");
                    jumpDialog2.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.presenter.CashInOderPresenter.1.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            CashInOderPresenter.this.cancelOrderForUsdt(cashInOrderp.getOrderId(), i);
                        }
                    });
                    jumpDialog2.show();
                }
            }
        });
        return this.cashInOderAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam("");
        return ((CashInOderContract.Model) this.mModel).getCashInOrderInfo(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        if (this.requestDataType == 1 && list.size() > 0) {
            addFooter();
        }
        return super.convertPageHiddenData(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(6);
    }

    public void setDedicatedService() {
        this.mDedicatedServiceBizService.openDedicatedService(((CashInOderContract.View) this.mRootView).getHActivity(), 5);
    }

    public void cancelOrderForUsdt(String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            ((CashInOderContract.View) this.mRootView).showMessage("订单id不能为空");
        } else {
            this.mPayModelService.cancelOrderForUsdt(composeHasLoading(this.mRootView), new NetModelCallback<String>() { // from class: com.seven.movie.pay.mvp.presenter.CashInOderPresenter.2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str2) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str2, String str3) {
                    NetModelCallback.CC.$default$onFail(this, str2, str3);
                }

                public void onSuccess(String str2) {
                    CashInOderPresenter.this.cashInOderAdapter.getData().get(i).setState(4);
                    CashInOderPresenter.this.cashInOderAdapter.getData().get(i).setCancel(false);
                    CashInOderPresenter.this.cashInOderAdapter.notifyItemChanged(i);
                    ((CashInOderContract.View) ((BasePresenter) CashInOderPresenter.this).mRootView).showMessage("取消申请成功");
                }
            }, str);
        }
    }

    public void addFooter() {
        if (this.mAdapter != null) {
            FrameLayout frameLayout = new FrameLayout(((CashInOderContract.View) this.mRootView).getHActivity());
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((CashInOderContract.View) this.mRootView).getHActivity(), 60.0f)));
            TextView textView = new TextView(((CashInOderContract.View) this.mRootView).getHActivity());
            textView.setText("只能查询近10天的记录");
            textView.setTextSize(12.0f);
            textView.setTextColor(ContextCompat.getColor(((CashInOderContract.View) this.mRootView).getHActivity(), C5080R.C5083color.color_999));
            textView.setGravity(17);
            frameLayout.addView(textView);
            this.mAdapter.addFooterView(frameLayout);
        }
    }
}
