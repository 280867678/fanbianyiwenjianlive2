package com.niming.weipa.p298ui.search.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment_ViewBinding */
/* loaded from: classes2.dex */
public class SearchFinallyResultFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private SearchFinallyResultFragment f31942b;

    @UiThread
    public SearchFinallyResultFragment_ViewBinding(SearchFinallyResultFragment searchFinallyResultFragment, View view) {
        this.f31942b = searchFinallyResultFragment;
        searchFinallyResultFragment.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        searchFinallyResultFragment.refreshLayout = (XRefreshLayout) Utils.m34300b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SearchFinallyResultFragment searchFinallyResultFragment = this.f31942b;
        if (searchFinallyResultFragment != null) {
            this.f31942b = null;
            searchFinallyResultFragment.recyclerView = null;
            searchFinallyResultFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
