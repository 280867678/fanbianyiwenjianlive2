package com.seven.movie.community.mvp.ui.activity;

import android.app.SharedElementCallback;
import android.view.View;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.fragment.ImagePreviewFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/ui/activity/CommunityPreviewActivity$initAdapter$1", "Landroid/app/SharedElementCallback;", "onMapSharedElements", "", "names", "", "", "sharedElements", "", "Landroid/view/View;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityPreviewActivity$initAdapter$1 extends SharedElementCallback {
    final /* synthetic */ int $selectPosition;
    final /* synthetic */ CommunityPreviewActivity this$0;

    CommunityPreviewActivity$initAdapter$1(CommunityPreviewActivity communityPreviewActivity, int i) {
        this.this$0 = communityPreviewActivity;
        this.$selectPosition = i;
    }

    public void onMapSharedElements(@NotNull List<String> list, @NotNull Map<String, View> map) {
        FragmentStatePagerAdapter access$getPreviewAdapter$p;
        Object instantiateItem;
        View sharedElement;
        Intrinsics.checkNotNullParameter(list, "names");
        Intrinsics.checkNotNullParameter(map, "sharedElements");
        list = this.this$0.getData();
        Intrinsics.checkNotNull(list);
        CommunityTypeItem communityTypeItem = (CommunityTypeItem) list.get(this.$selectPosition);
        if (communityTypeItem != null) {
            list = communityTypeItem.getImageShareKey();
            if (list != null) {
                access$getPreviewAdapter$p = CommunityPreviewActivity.access$getPreviewAdapter$p(this.this$0);
                if (access$getPreviewAdapter$p == null) {
                    ViewPager viewPager = (ViewPager) this.this$0._$_findCachedViewById(R.id.view_pager);
                    ViewPager viewPager2 = (ViewPager) this.this$0._$_findCachedViewById(R.id.view_pager);
                    Intrinsics.checkNotNullExpressionValue(viewPager2, "view_pager");
                    instantiateItem = access$getPreviewAdapter$p.instantiateItem(viewPager, viewPager2.getCurrentItem());
                } else {
                    instantiateItem = null;
                }
                if (instantiateItem == null) {
                    ImagePreviewFragment imagePreviewFragment = (ImagePreviewFragment) instantiateItem;
                    map.clear();
                    sharedElement = imagePreviewFragment.getSharedElement();
                    if (sharedElement != null) {
                        map.put(list, sharedElement);
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.ImagePreviewFragment");
            }
        }
        list = "";
        access$getPreviewAdapter$p = CommunityPreviewActivity.access$getPreviewAdapter$p(this.this$0);
        if (access$getPreviewAdapter$p == null) {
            instantiateItem = null;
        } else {
            ViewPager viewPager3 = (ViewPager) this.this$0._$_findCachedViewById(R.id.view_pager);
            ViewPager viewPager22 = (ViewPager) this.this$0._$_findCachedViewById(R.id.view_pager);
            Intrinsics.checkNotNullExpressionValue(viewPager22, "view_pager");
            instantiateItem = access$getPreviewAdapter$p.instantiateItem(viewPager3, viewPager22.getCurrentItem());
        }
        if (instantiateItem == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.fragment.ImagePreviewFragment");
        }
        ImagePreviewFragment imagePreviewFragment2 = (ImagePreviewFragment) instantiateItem;
        map.clear();
        sharedElement = imagePreviewFragment2.getSharedElement();
        if (sharedElement != null) {
            map.put(list, sharedElement);
        }
    }
}
