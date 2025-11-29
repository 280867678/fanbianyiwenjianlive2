package com.seven.movie.pay.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.Constants;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.req.UploadPreviewBean;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract;
import com.seven.movie.pay.mvp.model.entity.rep.GroupPaymentp;
import com.seven.movie.pay.mvp.model.entity.req.OrderRecordq;
import com.seven.movie.pay.mvp.p097ui.adapter.PurchaseOrderAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class OnlineRechargePresenter extends HLWBasePagePresenter<OnlineRechargeContract.Model, OnlineRechargeContract.View, List<GroupPaymentp>> {
    private FeedBackServiceBizService feedBackServiceBizService;
    private int mIndex = 0;
    private PopupWindowService mPopupWindowService;
    private PurchaseOrderAdapter mPurchaseOrderAdapter;
    private OrderRecordq orderRecordq;

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        this.orderRecordq = (OrderRecordq) bundle.getParcelable(Constants.PAYMENT_TYPE);
        this.mIndex = bundle.getInt(Constants.VISIBLE_INDEX);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        super.init(bundle);
    }

    @Inject
    public OnlineRechargePresenter(OnlineRechargeContract.Model model, OnlineRechargeContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mPurchaseOrderAdapter = new PurchaseOrderAdapter();
        this.mPurchaseOrderAdapter.setPayResult(this.mIndex);
        this.mPurchaseOrderAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.pay.mvp.presenter.-$$Lambda$OnlineRechargePresenter$U1_A9XUR3CyO1qCe3vqkuRXSVNQ
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                OnlineRechargePresenter.this.lambda$providerAdapter$0$OnlineRechargePresenter(baseQuickAdapter, view, i);
            }
        });
        return this.mPurchaseOrderAdapter;
    }

    public /* synthetic */ void lambda$providerAdapter$0$OnlineRechargePresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == C5080R.C5085id.tv_upload_pic) {
            GroupPaymentp groupPaymentp = this.mPurchaseOrderAdapter.getData().get(i);
            if (this.mIndex != 1 || groupPaymentp.isNeedUpload()) {
                this.feedBackServiceBizService.validateWorkOrder(4, "充值", true, 0, "", groupPaymentp.getOrderId(), groupPaymentp.getDepositType(), "");
            } else {
                this.mPopupWindowService.centerPopupOneConfirm(((OnlineRechargeContract.View) this.mRootView).getHActivity(), String.format(((OnlineRechargeContract.View) this.mRootView).getHActivity().getResources().getString(C5080R.string.service_order_tips), Integer.valueOf(groupPaymentp.getUpPhotoMinutes())), "确定", null);
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(this.orderRecordq);
        return ((OnlineRechargeContract.Model) this.mModel).getPaymentInfo(this.mPageEngine.getmPage());
    }

    @Subscriber(tag = EventBusHub.WALLET.CHARGE_RECORD_REFRESH)
    public void refresh(Bundle bundle) {
        int i = bundle.getInt(Constants.BUSINESS_TYPE);
        int i2 = bundle.getInt(Constants.VISIBLE_INDEX);
        this.orderRecordq.setBussinessType(i);
        if (i2 == this.mIndex) {
            loadFirstData();
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_UPLAOD_REVIEW_DATA)
    public void refresh(UploadPreviewBean uploadPreviewBean) {
        if (this.mIndex == 1) {
            int position = uploadPreviewBean.getPosition();
            this.mPurchaseOrderAdapter.getData().get(position).setUpPhoto(uploadPreviewBean.getPath());
            this.mPurchaseOrderAdapter.getData().get(position).setUpPhotoSwitch(false);
            this.mPurchaseOrderAdapter.notifyItemChanged(position);
        }
    }
}
