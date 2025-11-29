package com.seven.movie.pay.mvp.presenter;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View.DefaultImpls;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/pay/mvp/presenter/SVipBuyPresenter$requestVipData$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPListInfop;", "onFail", "", "code", "", "onSuccess", "data", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyPresenter$requestVipData$1 implements NetModelCallback<VIPListInfop> {
    final /* synthetic */ SVipBuyPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    SVipBuyPresenter$requestVipData$1(SVipBuyPresenter sVipBuyPresenter) {
        this.this$0 = sVipBuyPresenter;
    }

    public void onSuccess(@Nullable VIPListInfop vIPListInfop) {
        Collection collection = null;
        if ((vIPListInfop != null ? vIPListInfop.getVipDTOList() : null) != null) {
            if (vIPListInfop != null) {
                collection = vIPListInfop.getVipDTOList();
            }
            Intrinsics.checkNotNullExpressionValue(collection, "data?.vipDTOList");
            if ((collection.isEmpty() ^ 1) != 0) {
                SVipBuyPresenter sVipBuyPresenter = this.this$0;
                Object obj = vIPListInfop.getVipDTOList().get(0);
                Intrinsics.checkNotNullExpressionValue(obj, "data.vipDTOList[0]");
                SVipBuyPresenter.access$setVipGiveAwayDays$p(sVipBuyPresenter, ((VIPInfop) obj).getVipGiveAwayDays());
                ArrayList arrayList = new ArrayList();
                if (!(vIPListInfop.getRebateConfDTO() == null || TextUtils.isEmpty(vIPListInfop.getRebateConfDTO().getContent()))) {
                    arrayList.add(StringUtils.emptyString(vIPListInfop.getRebateConfDTO().getContent()));
                }
                if (SVipBuyPresenter.access$getVipGiveAwayDays$p(this.this$0) > 0) {
                    arrayList.add("限时活动：充值成功，立赠VIP无限观影！");
                }
                if (arrayList.size() > 0) {
                    SVipBuyPresenter.access$getMRootView$p(this.this$0).showVipMarquee(arrayList);
                } else {
                    SVipBuyPresenter.access$getMRootView$p(this.this$0).hiddenVipMarquee();
                }
                VIPInfop vIPInfop = (VIPInfop) vIPListInfop.getVipDTOList().get(0);
                this.this$0.setMVipInfop(vIPInfop);
                SVipBuyPresenter sVipBuyPresenter2 = this.this$0;
                Intrinsics.checkNotNullExpressionValue(vIPInfop, "vipInfop");
                SVipBuyPresenter.access$setSelectId$p(sVipBuyPresenter2, vIPInfop.getId());
                SVipBuyPresenter.access$getMRootView$p(this.this$0).setVipData(vIPListInfop);
                SVipBuyPresenter.access$getPaymentTypes(this.this$0, vIPInfop.getBuyPrice());
                SVipBuyPresenter.access$getMRootView$p(this.this$0).setDefualtPrice(vIPInfop.getBuyPrice(), vIPInfop.getGiveAwayQuantity(), vIPInfop.isHasFirstPay(), vIPInfop.isVipAndHalfYearSvip());
                vIPListInfop = SVipBuyPresenter.access$getMRootView$p(this.this$0);
                int buyPrice = vIPInfop.getBuyPrice();
                int access$getSelectId$p = SVipBuyPresenter.access$getSelectId$p(this.this$0);
                String name = vIPInfop.getName();
                Intrinsics.checkNotNullExpressionValue(name, "vipInfop.name");
                vIPListInfop.setDefualtInfo(buyPrice, access$getSelectId$p, name);
                return;
            }
        }
        SVipBuyPresenter.access$getMRootView$p(this.this$0).hiddenLoading();
        DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(this.this$0), 0, 0, false, false, 8, null);
    }

    public void onFail(@Nullable String str) {
        SVipBuyPresenter.access$getMRootView$p(this.this$0).showErrorView();
        DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(this.this$0), 0, 0, false, false, 8, null);
    }
}
