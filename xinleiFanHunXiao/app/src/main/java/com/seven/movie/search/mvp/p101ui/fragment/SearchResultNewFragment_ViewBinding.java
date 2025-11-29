package com.seven.movie.search.mvp.p101ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.search.C5437R;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchResultNewFragment_ViewBinding */
/* loaded from: classes3.dex */
public class SearchResultNewFragment_ViewBinding implements Unbinder {
    private SearchResultNewFragment target;

    @UiThread
    public SearchResultNewFragment_ViewBinding(SearchResultNewFragment searchResultNewFragment, View view) {
        this.target = searchResultNewFragment;
        searchResultNewFragment.vpSearchResult = (ViewPager2) Utils.findRequiredViewAsType(view, C5437R.C5442id.vp_search_result, "field 'vpSearchResult'", ViewPager2.class);
        searchResultNewFragment.stmTabLayout = (SmartTabLayout) Utils.findRequiredViewAsType(view, C5437R.C5442id.stl_search_result_tab, "field 'stmTabLayout'", SmartTabLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SearchResultNewFragment searchResultNewFragment = this.target;
        if (searchResultNewFragment != null) {
            this.target = null;
            searchResultNewFragment.vpSearchResult = null;
            searchResultNewFragment.stmTabLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
