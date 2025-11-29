package com.seven.movie.home.mvp.presenter;

import android.widget.Toast;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.player.mvp.model.entity.req.HistoryInfoq;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$uploadHistory$1$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "onErrorHandlerMsg", "", "msg", "", "onSuccessHandler", "e", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$uploadHistory$$inlined$let$lambda$1 extends ResultHandleSubscriber<Object> {
    final /* synthetic */ HistoryInfoq $history$inlined;
    final /* synthetic */ ColumnUpPresenter this$0;

    public void onSuccessHandler(@Nullable Object obj) {
    }

    ColumnUpPresenter$uploadHistory$$inlined$let$lambda$1(ColumnUpPresenter columnUpPresenter, HistoryInfoq historyInfoq) {
        this.this$0 = columnUpPresenter;
        this.$history$inlined = historyInfoq;
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        IView access$getMRootView$p = ColumnUpPresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, "mRootView");
        Toast.makeText(access$getMRootView$p.getHActivity(), str, 0).show();
    }
}
