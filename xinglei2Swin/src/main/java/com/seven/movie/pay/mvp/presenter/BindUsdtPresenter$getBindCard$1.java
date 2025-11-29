package com.seven.movie.pay.mvp.presenter;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.pay.mvp.contract.BindUsdtContract.View;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/pay/mvp/presenter/BindUsdtPresenter$getBindCard$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/pay/bean/rep/BindBankAlipayInfop;", "onFail", "", "code", "", "onSuccess", "data", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class BindUsdtPresenter$getBindCard$1 implements NetModelCallback<BindBankAlipayInfop> {
    final /* synthetic */ BindUsdtPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    BindUsdtPresenter$getBindCard$1(BindUsdtPresenter bindUsdtPresenter) {
        this.this$0 = bindUsdtPresenter;
    }

    public void onSuccess(@Nullable BindBankAlipayInfop bindBankAlipayInfop) {
        String str = null;
        SessionManager.getDefault().putCommonCache(ApiConstant.USDT_CREATE_HELP, StringUtils.emptyString(bindBankAlipayInfop != null ? bindBankAlipayInfop.getUsdtHelp() : null));
        if (TextUtils.isEmpty(bindBankAlipayInfop != null ? bindBankAlipayInfop.getErc20() : null)) {
            ((View) this.this$0.mRootView).showUnBindErc();
            ((View) this.this$0.mRootView).initWalletTips();
            bindBankAlipayInfop = this.this$0.mLiveConfigIncomep;
            if (bindBankAlipayInfop != null) {
                bindBankAlipayInfop = bindBankAlipayInfop.getUsdt();
                if (bindBankAlipayInfop != null) {
                    ((View) this.this$0.mRootView).setPayFree(this.this$0.getPayFree(bindBankAlipayInfop));
                    ((View) this.this$0.mRootView).setUnBindTips(bindBankAlipayInfop.getRealPayTime());
                    return;
                }
                return;
            }
            return;
        }
        View access$getMRootView$p = ((View) this.this$0.mRootView);
        if (bindBankAlipayInfop != null) {
            str = bindBankAlipayInfop.getErc20();
        }
        access$getMRootView$p.showBindErc(str);
        bindBankAlipayInfop = this.this$0.mLiveConfigIncomep;
        if (bindBankAlipayInfop != null) {
            access$getMRootView$p = ((View) this.this$0.mRootView);
            bindBankAlipayInfop = bindBankAlipayInfop.getUsdt();
            access$getMRootView$p.setBindPayFree(bindBankAlipayInfop != null ? bindBankAlipayInfop.getPerTaxRate() : null);
            ((View) this.this$0.mRootView).setLiveConfig(this.this$0.mLiveConfigIncomep);
        }
    }

    public void onFail(@Nullable String str) {
        ((View) this.this$0.mRootView).showErrorView();
    }
}
