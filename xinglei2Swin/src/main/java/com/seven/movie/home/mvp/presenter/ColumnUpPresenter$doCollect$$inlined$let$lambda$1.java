package com.seven.movie.home.mvp.presenter;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.player.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$doCollect$1$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "(Ljava/lang/Boolean;)V", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$doCollect$$inlined$let$lambda$1 implements NetModelCallback<Boolean> {
    final /* synthetic */ DeleteLikeq $deleteLikeReq;
    final /* synthetic */ boolean $isCollect$inlined;
    final /* synthetic */ int $type$inlined;
    final /* synthetic */ ColumnUpPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ColumnUpPresenter$doCollect$$inlined$let$lambda$1(DeleteLikeq deleteLikeq, ColumnUpPresenter columnUpPresenter, boolean z, int i) {
        this.$deleteLikeReq = deleteLikeq;
        this.this$0 = columnUpPresenter;
        this.$isCollect$inlined = z;
        this.$type$inlined = i;
    }

    public void onSuccess(@Nullable Boolean bool) {
        bool = ColumnUpPresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(bool, "mRootView");
        ToastUtils.showShort(bool.getHActivity().getString(R.string.collect_cancel_success));
        EventBus.getDefault().post(Integer.valueOf(this.$deleteLikeReq.getLikesType()), COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        str = ColumnUpPresenter.access$getMVideoView$p(this.this$0);
        if (str != null) {
            str = str.getVideoView();
            if (str != null) {
                str.resetCollectState();
            }
        }
    }
}
