package com.seven.movie.pay.app.service;

import android.os.Bundle;
import android.os.Parcelable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.service.PayService;
import com.seven.movie.pay.mvp.presenter.SelectPayPresenter;

@Route(name = "支付服务", path = "/pay/service/PayService")
public class PayServiceImpl extends HBizService implements PayService {
    private LVideoModelService mLVideoModelService;
    private PopupWindowService mPopupWindowService;

    public void startSelectPay(int i, String str, int i2, String str2) {
        Bundle bundle = new Bundle();
        Parcelable vIPInfop = new VIPInfop();
        vIPInfop.setId(i);
        vIPInfop.setName(str);
        vIPInfop.setBuyPrice(i2);
        vIPInfop.setPayType(SelectPayPresenter.CHARGE_LIVE);
        vIPInfop.setDefaultDepositWay(str2);
        bundle.putParcelable(ApiConstant.DATA, vIPInfop);
        SelectPayPresenter.startActivity(AppManager.getAppManager().getTopActivity(), bundle);
    }
}
