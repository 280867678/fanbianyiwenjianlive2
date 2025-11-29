package com.niming.weipa.ui.search.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class SearchFinallyResultFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private SearchFinallyResultFragment f9116b;

    @UiThread
    public SearchFinallyResultFragment_ViewBinding(SearchFinallyResultFragment searchFinallyResultFragment, View view) {
        this.f9116b = searchFinallyResultFragment;
        searchFinallyResultFragment.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        searchFinallyResultFragment.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SearchFinallyResultFragment searchFinallyResultFragment = this.f9116b;
        if (searchFinallyResultFragment != null) {
            this.f9116b = null;
            searchFinallyResultFragment.recyclerView = null;
            searchFinallyResultFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
