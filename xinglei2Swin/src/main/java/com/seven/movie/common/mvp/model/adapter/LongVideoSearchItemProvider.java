package com.seven.movie.common.mvp.model.adapter;

import android.os.Bundle;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.LongVideoListView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\u0005¢\u0006\u0002\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/common/mvp/model/adapter/LongVideoSearchItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "playType", "", "searchKey", "", "(ILjava/lang/String;)V", "()V", "convert", "", "holder", "item", "position", "layout", "onClick", "videoDataBean", "Lcom/seven/movie/commonservice/content/bean/VideoDataBean;", "setSearchKey", "viewType", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LongVideoSearchItemProvider extends BaseItemProvider<MultiSearchItem, HLWBaseViewHolder> {
    private int playType;
    private String searchKey;

    public int viewType() {
        return 1;
    }

    public LongVideoSearchItemProvider() {
        this.playType = 4;
        this.searchKey = "";
    }

    public int layout() {
        return R$layout.item_long_video;
    }

    public LongVideoSearchItemProvider(int i, @Nullable String str) {
        this();
        this.playType = i;
        this.searchKey = str;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull MultiSearchItem multiSearchItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(multiSearchItem, "item");
        LongVideoListView longVideoListView = (LongVideoListView) hLWBaseViewHolder.getView(R$id.lvlv);
        multiSearchItem = multiSearchItem.getVideoData();
        if (multiSearchItem != null && longVideoListView != null) {
            longVideoListView.setData(multiSearchItem, 0);
            longVideoListView.setOnClickListener(new LongVideoSearchItemProvider$convert$$inlined$let$lambda$1(longVideoListView, multiSearchItem, this, longVideoListView));
            longVideoListView.setOnItemClick(new LongVideoSearchItemProvider$convert$$inlined$let$lambda$2(multiSearchItem, this, longVideoListView));
        }
    }

    public final void onClick(@Nullable VideoDataBean videoDataBean, int i) {
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNull(videoDataBean);
        bundle.putString(EventBusHub.SEARCH_TAG, (String) videoDataBean.getTypeNameList().get(i));
        bundle.putString(EventBusHub.SEARCH_TITLE, (String) videoDataBean.getTypeNameList().get(i));
        bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, true);
        i = new PagerData(RouterHub.SEARCH_RESULT, bundle);
        SessionManager.getDefault().putCommonCache("key", videoDataBean.getType());
        EventBus.getDefault().post(i, PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public final void setSearchKey(@Nullable String str) {
        this.searchKey = str;
    }
}
