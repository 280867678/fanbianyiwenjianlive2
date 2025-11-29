package com.seven.movie.search.mvp.ui.fragment;

import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/seven/movie/search/mvp/ui/fragment/SearchResultApplyMovieFragment$initViewPager$3", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "mPosition", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchResultApplyMovieFragment$initViewPager$3 implements OnPageChangeListener {
    final /* synthetic */ SearchResultApplyMovieFragment this$0;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    SearchResultApplyMovieFragment$initViewPager$3(SearchResultApplyMovieFragment searchResultApplyMovieFragment) {
        this.this$0 = searchResultApplyMovieFragment;
    }

    public void onPageSelected(int i) {
        SearchResultApplyMovieFragment.access$setPosition$p(this.this$0, i);
    }
}
