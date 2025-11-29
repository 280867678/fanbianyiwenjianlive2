package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.lvideo.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemChildClick"}, k = 3, mv = {1, 4, 0})
final class SearchResultShortVideoPresenter$providerAdapter$1 implements BaseQuickAdapter$OnItemChildClickListener {
    final /* synthetic */ SearchResultShortVideoPresenter this$0;

    SearchResultShortVideoPresenter$providerAdapter$1(SearchResultShortVideoPresenter searchResultShortVideoPresenter) {
        this.this$0 = searchResultShortVideoPresenter;
    }

    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullExpressionValue(view, "view");
        int i2 = 0;
        Log.e("id", String.valueOf(view.getId() == R.id.layout_all ? true : null));
        baseQuickAdapter = view.getId();
        if (AntiShake.check(Integer.valueOf(baseQuickAdapter)) == null && baseQuickAdapter == R.id.layout_all) {
            PlayerManager.getInstance().onRelease();
            EventBus.getDefault().post("", PLAY_SCREEN.CLOSE_VIDEO);
            baseQuickAdapter = new Bundle();
            MultiSearchItem multiSearchItem = (MultiSearchItem) SearchResultShortVideoPresenter.access$getBaseCardAdapter$p(this.this$0).getItem(i);
            if (multiSearchItem != null) {
                view = multiSearchItem.getVideoPage();
                if (view != null) {
                    i2 = view.getId();
                }
            }
            baseQuickAdapter.putInt(ApiConstant.VIDEO_ID, i2);
            if (this.this$0.isNoData() != null) {
                i--;
            }
            baseQuickAdapter.putInt("position", i);
            baseQuickAdapter.putString("type", "searchShortVodOptScoll");
            view = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(view, "MMKVSessionManager.getDefault()");
            view = view.getSessionUser();
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNullExpressionValue(view, "MMKVSessionManager.getDefault().sessionUser!!");
            baseQuickAdapter.putInt(ApiConstant.DATA, view.getUserId());
            if (this.this$0.isSearchKey == null) {
                baseQuickAdapter.putString(ApiConstant.SEARCH_CONTENT_DATA, this.this$0.content);
            }
            baseQuickAdapter.putBoolean(ApiConstant.SEARCH_RESULT_DATA, this.this$0.isNoData());
            view = SessionManager.getDefault();
            i = this.this$0;
            List data = SearchResultShortVideoPresenter.access$getBaseCardAdapter$p(i).getData();
            Intrinsics.checkNotNullExpressionValue(data, "baseCardAdapter.data");
            view.putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(i.convertShortList(data)));
            view = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(view, "AppManager.getAppManager()");
            Utils.navigation(view.getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, baseQuickAdapter);
        }
    }
}
