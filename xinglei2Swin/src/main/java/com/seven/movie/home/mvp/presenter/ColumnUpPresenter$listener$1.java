package com.seven.movie.home.mvp.presenter;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$listener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$listener$1 extends OnScrollListener {
    final /* synthetic */ ColumnUpPresenter this$0;

    ColumnUpPresenter$listener$1(ColumnUpPresenter columnUpPresenter) {
        this.this$0 = columnUpPresenter;
    }

    public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ColumnUpPresenter.access$refreshPlayerStatus(this.this$0, this.this$0.getLayoutManager().findFirstVisibleItemPosition(), this.this$0.getLayoutManager().findLastVisibleItemPosition(), i);
    }
}
