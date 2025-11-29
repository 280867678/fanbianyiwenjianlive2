package com.seven.movie.community.mvp.ui.adapter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.recyclerview.HBOnItemClickListener;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.VideoListp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieAdapter$initShortRecyclerView$1", "Lcom/seven/movie/commonres/recyclerview/HBOnItemClickListener;", "onMultiItemClick", "", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityApplyMovieAdapter$initShortRecyclerView$1 extends HBOnItemClickListener {
    final /* synthetic */ ObjectRef $sAdapter;

    CommunityApplyMovieAdapter$initShortRecyclerView$1(ObjectRef objectRef) {
        this.$sAdapter = objectRef;
    }

    public void onMultiItemClick(@Nullable BaseQuickAdapter<?, ?> baseQuickAdapter, @Nullable View view, int i) {
        baseQuickAdapter = new Bundle();
        CommunityApplySMovieAdapter communityApplySMovieAdapter = (CommunityApplySMovieAdapter) this.$sAdapter.element;
        if (communityApplySMovieAdapter != null) {
            view = communityApplySMovieAdapter.getData();
            if (view != null) {
                VideoListp videoListp = (VideoListp) view.get(i);
                if (videoListp != null) {
                    view = videoListp.getVodId();
                    baseQuickAdapter.putInt(ApiConstant.VIDEO_ID, view);
                    view = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(view, "AppManager.getAppManager()");
                    Utils.navigation(view.getTopActivity(), LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, baseQuickAdapter);
                }
            }
        }
        view = null;
        baseQuickAdapter.putInt(ApiConstant.VIDEO_ID, view);
        view = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(view, "AppManager.getAppManager()");
        Utils.navigation(view.getTopActivity(), LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, baseQuickAdapter);
    }
}
