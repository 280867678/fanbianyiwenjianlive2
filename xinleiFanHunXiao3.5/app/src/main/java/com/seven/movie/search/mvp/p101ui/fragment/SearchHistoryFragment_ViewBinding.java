package com.seven.movie.search.mvp.p101ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.search.C5441R;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchHistoryFragment_ViewBinding */
/* loaded from: classes3.dex */
public class SearchHistoryFragment_ViewBinding implements Unbinder {
    private SearchHistoryFragment target;
    private View view7f0b0158;

    @UiThread
    public SearchHistoryFragment_ViewBinding(final SearchHistoryFragment searchHistoryFragment, View view) {
        this.target = searchHistoryFragment;
        View findRequiredView = Utils.findRequiredView(view, C5441R.C5446id.iv_search_delete, "field 'ivSearchDelete' and method 'onClick'");
        searchHistoryFragment.ivSearchDelete = (ImageView) Utils.castView(findRequiredView, C5441R.C5446id.iv_search_delete, "field 'ivSearchDelete'", ImageView.class);
        this.view7f0b0158 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.SearchHistoryFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                searchHistoryFragment.onClick(view2);
            }
        });
        searchHistoryFragment.mllHistory = (LinearLayout) Utils.findRequiredViewAsType(view, C5441R.C5446id.ll_history, "field 'mllHistory'", LinearLayout.class);
        searchHistoryFragment.tagSearchHistory = (TagView) Utils.findRequiredViewAsType(view, C5441R.C5446id.tag_search_history, "field 'tagSearchHistory'", TagView.class);
        searchHistoryFragment.rvSearchVideo = (RecyclerView) Utils.findRequiredViewAsType(view, C5441R.C5446id.rv_search_video, "field 'rvSearchVideo'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SearchHistoryFragment searchHistoryFragment = this.target;
        if (searchHistoryFragment != null) {
            this.target = null;
            searchHistoryFragment.ivSearchDelete = null;
            searchHistoryFragment.mllHistory = null;
            searchHistoryFragment.tagSearchHistory = null;
            searchHistoryFragment.rvSearchVideo = null;
            this.view7f0b0158.setOnClickListener(null);
            this.view7f0b0158 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
