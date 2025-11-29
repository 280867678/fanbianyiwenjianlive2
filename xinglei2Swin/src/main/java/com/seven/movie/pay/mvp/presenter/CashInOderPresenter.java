package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.CashInOderContract.Model;
import com.seven.movie.pay.mvp.contract.CashInOderContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.CashInOrderp;
import com.seven.movie.pay.mvp.ui.activity.CashInOderActivity;
import com.seven.movie.pay.mvp.ui.adapter.CashInOderAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class CashInOderPresenter extends HLWBasePagePresenter<Model, View, List<CashInOrderp>> {
    static int walletType;
    private CashInOderAdapter cashInOderAdapter;
    DedicatedServiceBizService mDedicatedServiceBizService = ((DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL));
    PayModelService mPayModelService = ((PayModelService) ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE));

    @Inject
    public CashInOderPresenter(Model model, View view) {
        super(model, view);
    }

    public static void startActivity(Context context, double d) {
        Intent intent = new Intent(context, CashInOderActivity.class);
        intent.putExtra(CashInOderActivity.TOTALDRAW, d);
        context.startActivity(intent);
    }

    protected BaseQuickAdapter providerAdapter() {
        this.cashInOderAdapter = new CashInOderAdapter(R.layout.item_withdraw_order);
        this.cashInOderAdapter.setOnItemChildClickListener(new BaseQuickAdapter$OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, android.view.View view, final int i) {
                final CashInOrderp cashInOrderp = (CashInOrderp) CashInOderPresenter.this.cashInOderAdapter.getData().get(i);
                if (view.getId() != R.id.tv_reason) {
                    return;
                }
                if (cashInOrderp.isShow() != null) {
                    view = new JumpDialog(AppManager.getAppManager().getTopActivity());
                    view.setTtitle("查看原因");
                    view.setContent(cashInOrderp.getResultMsg());
                    view.show();
                    view.setStatus(1);
                } else if (cashInOrderp.isCancel() != null) {
                    view = new JumpDialog(AppManager.getAppManager().getTopActivity());
                    view.setTtitle("USDT取消申请");
                    view.setContentSize(14);
                    view.setContentColor(R.color.text_66);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("您本次申请的款项将于");
                    stringBuilder.append(cashInOrderp.getTime());
                    stringBuilder.append("处理打款请问您是否需要取消申请?");
                    view.setContentSpannable(TextStyleUtils.getSelectStyleText(((View) CashInOderPresenter.this.mRootView).getHActivity(), stringBuilder.toString(), cashInOrderp.getTime(), R.color.red));
                    view.setLeftText("关闭");
                    view.setRightText("取消申请");
                    view.onConfirmClickListener(new OnClickListener() {
                        public void onClick(android.view.View view) {
                            CashInOderPresenter.this.cancelOrderForUsdt(cashInOrderp.getOrderId(), i);
                        }
                    });
                    view.show();
                }
            }
        });
        return this.cashInOderAdapter;
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam("");
        return ((Model) this.mModel).getCashInOrderInfo(this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        if (this.requestDataType == 1 && list.size() > 0) {
            addFooter();
        }
        return super.convertPageHiddenData(list);
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(6);
    }

    public void setDedicatedService() {
        this.mDedicatedServiceBizService.openDedicatedService(((View) this.mRootView).getHActivity(), 5);
    }

    public void cancelOrderForUsdt(String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            ((View) this.mRootView).showMessage("订单id不能为空");
        } else {
            this.mPayModelService.cancelOrderForUsdt(composeHasLoading(this.mRootView), new NetModelCallback<String>() {
                public /* synthetic */ void onError(Throwable th) {
                    -CC.$default$onError(this, th);
                }

                public void onFail(String str) {
                }

                public void onSuccess(String str) {
                    ((CashInOrderp) CashInOderPresenter.this.cashInOderAdapter.getData().get(i)).setState(4);
                    ((CashInOrderp) CashInOderPresenter.this.cashInOderAdapter.getData().get(i)).setCancel(Boolean.valueOf(false));
                    CashInOderPresenter.this.cashInOderAdapter.notifyItemChanged(i);
                    ((View) CashInOderPresenter.this.mRootView).showMessage("取消申请成功");
                }
            }, str);
        }
    }

    public void addFooter() {
        if (this.mAdapter != null) {
            android.view.View frameLayout = new FrameLayout(((View) this.mRootView).getHActivity());
            frameLayout.setLayoutParams(new LayoutParams(-1, (int) DeviceUtils.dpToPixel(((View) this.mRootView).getHActivity(), 60.0f)));
            android.view.View textView = new TextView(((View) this.mRootView).getHActivity());
            textView.setText("只能查询近10天的记录");
            textView.setTextSize(12.0f);
            textView.setTextColor(ContextCompat.getColor(((View) this.mRootView).getHActivity(), R.color.color_999));
            textView.setGravity(17);
            frameLayout.addView(textView);
            this.mAdapter.addFooterView(frameLayout);
        }
    }
}
