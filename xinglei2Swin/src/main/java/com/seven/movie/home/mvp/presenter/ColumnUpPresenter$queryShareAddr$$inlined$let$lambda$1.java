package com.seven.movie.home.mvp.presenter;

import com.common.use.util.StringUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.home.mvp.contract.ColumnUpContract$View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$queryShareAddr$1$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "Lcom/seven/movie/commonservice/wallet/bean/Sharep;", "onSuccessHandler", "", "sharep", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$queryShareAddr$$inlined$let$lambda$1 extends ResultHandleSubscriber<Sharep> {
    final /* synthetic */ String $name$inlined;
    final /* synthetic */ ColumnUpPresenter this$0;

    ColumnUpPresenter$queryShareAddr$$inlined$let$lambda$1(ColumnUpPresenter columnUpPresenter, String str) {
        this.this$0 = columnUpPresenter;
        this.$name$inlined = str;
    }

    public void onSuccessHandler(@Nullable Sharep sharep) {
        if (sharep != null) {
            ColumnUpContract$View access$getMRootView$p = ColumnUpPresenter.access$getMRootView$p(this.this$0);
            sharep = ShareUtils.getResultShareContent(StringUtils.emptyString(this.$name$inlined), StringUtils.emptyString(sharep.getShortAddr()));
            Intrinsics.checkNotNullExpressionValue(sharep, "ShareUtils.getResultShar…String(sharep.shortAddr))");
            access$getMRootView$p.shareUrl(sharep);
            return;
        }
        ColumnUpPresenter.access$getMRootView$p(this.this$0).showMessage("分享失败");
    }
}
