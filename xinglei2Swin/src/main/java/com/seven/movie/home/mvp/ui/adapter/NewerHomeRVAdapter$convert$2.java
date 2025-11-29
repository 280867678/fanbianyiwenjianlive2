package com.seven.movie.home.mvp.ui.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.home.mvp.ui.view.IDispatch;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class NewerHomeRVAdapter$convert$2 implements OnClickListener {
    final /* synthetic */ int $position;
    final /* synthetic */ NewerHomeRVAdapter this$0;

    NewerHomeRVAdapter$convert$2(NewerHomeRVAdapter newerHomeRVAdapter, int i) {
        this.this$0 = newerHomeRVAdapter;
        this.$position = i;
    }

    public final void onClick(View view) {
        if (NewerHomeRVAdapter.access$getSelectPosition$p(this.this$0) != this.$position) {
            view = NewerHomeRVAdapter.access$getVpAdapter$p(this.this$0);
            if (view != null) {
                view = view.getListFragment();
                if (view != null) {
                    IDispatch iDispatch = (IDispatch) view.get(this.$position);
                    if (iDispatch != null) {
                        iDispatch.initPosition();
                    }
                }
            }
        }
        NewerHomeRVAdapter.access$getViewPager2$p(this.this$0).setCurrentItem(this.$position, Math.abs(NewerHomeRVAdapter.access$getSelectPosition$p(this.this$0) - this.$position) < 3);
    }
}
