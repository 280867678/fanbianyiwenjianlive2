package com.seven.movie.community.mvp.ui.fragment;

import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import kotlin.Metadata;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/community/mvp/ui/fragment/CommunityApplyMovieEditFragment$setTable$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "i", "", "onPageScrolled", "v", "", "i1", "onPageSelected", "position1", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieEditFragment$setTable$1 implements OnPageChangeListener {
    final /* synthetic */ CommunityApplyMovieEditFragment this$0;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    CommunityApplyMovieEditFragment$setTable$1(CommunityApplyMovieEditFragment communityApplyMovieEditFragment) {
        this.this$0 = communityApplyMovieEditFragment;
    }

    public void onPageSelected(int i) {
        this.this$0.setPosition(i);
        this.this$0.setStatus(false);
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.UPLOAD_EDIT);
    }
}
