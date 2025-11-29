package com.mhlw.library.slide;

import android.view.View;
import com.seven.movie.commonres.widget.floatView.refresh.RefreshViewLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshViewLayout;", "invoke"}, k = 3, mv = {1, 4, 0})
final class SlideLayout$refreshPresenter$1 extends Lambda implements Function0<RefreshViewLayout> {
    final /* synthetic */ SlideLayout this$0;

    SlideLayout$refreshPresenter$1(SlideLayout slideLayout) {
        this.this$0 = slideLayout;
        super(0);
    }

    @Nullable
    public final RefreshViewLayout invoke() {
        View access$refreshView = this.this$0.refreshView();
        if (!(access$refreshView instanceof RefreshViewLayout)) {
            access$refreshView = null;
        }
        return (RefreshViewLayout) access$refreshView;
    }
}
