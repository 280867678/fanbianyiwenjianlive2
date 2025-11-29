package com.seven.movie.home.mvp.presenter;

import android.content.Context;
import android.widget.Toast;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.player.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$getPlayAddress$1$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "onErrorHandlerMsg", "", "msg", "", "onSuccessHandler", "pVideoAddr", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$getPlayAddress$$inlined$let$lambda$1 extends ResultHandleSubscriber<PVideoAddr> {
    final /* synthetic */ ObjectRef $addressInfop$inlined;
    final /* synthetic */ PVideoDetail $detail;
    final /* synthetic */ int $playPosition$inlined;
    final /* synthetic */ ColumnUpPresenter this$0;

    ColumnUpPresenter$getPlayAddress$$inlined$let$lambda$1(PVideoDetail pVideoDetail, Context context, ColumnUpPresenter columnUpPresenter, ObjectRef objectRef, int i) {
        this.$detail = pVideoDetail;
        this.this$0 = columnUpPresenter;
        this.$addressInfop$inlined = objectRef;
        this.$playPosition$inlined = i;
        super(context);
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        if (StringsKt.contains$default(str, ResultCode.VOD_VIDEO_NO_WATCH, false, 2, null) != null) {
            ColumnUpPresenter.access$showShareTips(this.this$0);
        } else {
            str = ColumnUpPresenter.access$getMRootView$p(this.this$0);
            Intrinsics.checkNotNullExpressionValue(str, "mRootView");
            Toast.makeText(str.getHActivity(), ColumnUpPresenter.access$getMApplication$p(this.this$0).getString(R.string.hplayer_server_error), 0).show();
        }
        this.this$0.setCanPlay(false);
    }

    public void onSuccessHandler(@Nullable PVideoAddr pVideoAddr) {
        if (pVideoAddr != null) {
            ColumnUpPresenter.access$setpVideoAddr(this.this$0, pVideoAddr);
            this.this$0.setCanPlay(true);
            int i = 0;
            ColumnUpPresenter.access$getPlayAddressSuccess(this.this$0, this.$playPosition$inlined, false);
            if (this.$detail.isNeedDeductTimes() != null) {
                pVideoAddr = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(pVideoAddr, "MMKVSessionManager.getDefault()");
                pVideoAddr = pVideoAddr.getSessionUser();
                if (pVideoAddr != null) {
                    i = pVideoAddr.getViewElse();
                }
                SessionManager.getDefault().setLongVideoCount(i - 1);
                EventBus.getDefault().post(Integer.valueOf(8), EventBusHub.REFRESH_USERINFO);
            }
        }
    }
}
