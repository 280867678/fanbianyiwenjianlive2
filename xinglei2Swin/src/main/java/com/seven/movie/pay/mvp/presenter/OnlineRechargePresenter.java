package com.seven.movie.pay.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.api.Constants;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.req.UploadPreviewBean;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract.Model;
import com.seven.movie.pay.mvp.contract.OnlineRechargeContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.GroupPaymentp;
import com.seven.movie.pay.mvp.model.entity.req.OrderRecordq;
import com.seven.movie.pay.mvp.ui.adapter.PurchaseOrderAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class OnlineRechargePresenter extends HLWBasePagePresenter<Model, View, List<GroupPaymentp>> {
    private FeedBackServiceBizService feedBackServiceBizService;
    private int mIndex = null;
    private PopupWindowService mPopupWindowService;
    private PurchaseOrderAdapter mPurchaseOrderAdapter;
    private OrderRecordq orderRecordq;

    public void init(Bundle bundle) {
        this.orderRecordq = (OrderRecordq) bundle.getParcelable(Constants.PAYMENT_TYPE);
        this.mIndex = bundle.getInt(Constants.VISIBLE_INDEX);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.feedBackServiceBizService = (FeedBackServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_FEEDBACK_SERVICE_MODEL_SERVICEIMPL);
        super.init(bundle);
    }

    @Inject
    public OnlineRechargePresenter(Model model, View view) {
        super(model, view);
    }

    protected BaseQuickAdapter providerAdapter() {
        this.mPurchaseOrderAdapter = new PurchaseOrderAdapter();
        this.mPurchaseOrderAdapter.setPayResult(this.mIndex);
        this.mPurchaseOrderAdapter.setOnItemChildClickListener(new -$$Lambda$OnlineRechargePresenter$U1_A9XUR3CyO1qCe3vqkuRXSVNQ(this));
        return this.mPurchaseOrderAdapter;
    }

    public /* synthetic */ void lambda$providerAdapter$0$OnlineRechargePresenter(BaseQuickAdapter baseQuickAdapter, android.view.View view, int i) {
        if (view.getId() == R.id.tv_upload_pic) {
            GroupPaymentp groupPaymentp = (GroupPaymentp) this.mPurchaseOrderAdapter.getData().get(i);
            if (this.mIndex == 1 && groupPaymentp.isNeedUpload() == null) {
                this.mPopupWindowService.centerPopupOneConfirm(((View) this.mRootView).getHActivity(), String.format(((View) this.mRootView).getHActivity().getResources().getString(R.string.service_order_tips), new Object[]{Integer.valueOf(groupPaymentp.getUpPhotoMinutes())}), "确定", null);
                return;
            }
            this.feedBackServiceBizService.validateWorkOrder(4, "充值", true, 0, "", groupPaymentp.getOrderId(), groupPaymentp.getDepositType(), "");
        }
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(this.orderRecordq);
        return ((Model) this.mModel).getPaymentInfo(this.mPageEngine.getmPage());
    }

    @Subscriber(tag = "charge_record_refresh")
    public void refresh(Bundle bundle) {
        int i = bundle.getInt(Constants.BUSINESS_TYPE);
        bundle = bundle.getInt(Constants.VISIBLE_INDEX);
        this.orderRecordq.setBussinessType(i);
        if (bundle == this.mIndex) {
            loadFirstData();
        }
    }

    @Subscriber(tag = "refresh_uplaod_review_data")
    public void refresh(UploadPreviewBean uploadPreviewBean) {
        if (this.mIndex == 1) {
            int position = uploadPreviewBean.getPosition();
            ((GroupPaymentp) this.mPurchaseOrderAdapter.getData().get(position)).setUpPhoto(uploadPreviewBean.getPath());
            ((GroupPaymentp) this.mPurchaseOrderAdapter.getData().get(position)).setUpPhotoSwitch(Boolean.valueOf(false));
            this.mPurchaseOrderAdapter.notifyItemChanged(position);
        }
    }
}
