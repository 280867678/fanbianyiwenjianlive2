package com.seven.movie.common.mvp.model.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.LongVideoListView;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB\u0005¢\u0006\u0002\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/LongVideoSearchItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "playType", "", "searchKey", "", "(ILjava/lang/String;)V", "()V", "convert", "", "holder", "item", "position", TtmlNode.TAG_LAYOUT, "onClick", "videoDataBean", "Lcom/seven/movie/commonservice/content/bean/VideoDataBean;", "setSearchKey", "viewType", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class LongVideoSearchItemProvider extends BaseItemProvider<MultiSearchItem, HLWBaseViewHolder> {
    private int playType;
    private String searchKey;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    public LongVideoSearchItemProvider() {
        this.playType = 4;
        this.searchKey = "";
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4053R.C4060layout.item_long_video;
    }

    public LongVideoSearchItemProvider(int i, @Nullable String str) {
        this();
        this.playType = i;
        this.searchKey = str;
    }

    public void convert(@NotNull HLWBaseViewHolder holder, @NotNull MultiSearchItem item, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final LongVideoListView longVideoListView = (LongVideoListView) holder.getView(C4053R.C4058id.lvlv);
        final VideoDataBean videoData = item.getVideoData();
        if (videoData != null && longVideoListView != null) {
            longVideoListView.setData(videoData, false);
            longVideoListView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.common.mvp.model.adapter.LongVideoSearchItemProvider$convert$$inlined$let$lambda$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2;
                    String str;
                    LongVideoListView longVideoListView2 = LongVideoListView.this;
                    int id = videoData.getId();
                    i2 = this.playType;
                    str = this.searchKey;
                    longVideoListView2.openVideoPlayFragment(id, i2, str);
                }
            });
            longVideoListView.setOnItemClick(new TagView.OnLabelClickListener<Object>() { // from class: com.seven.movie.common.mvp.model.adapter.LongVideoSearchItemProvider$convert$$inlined$let$lambda$2
                @Override // com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener
                public final void onLabelClick(TextView textView, Object obj, int i2) {
                    this.onClick(VideoDataBean.this, i2);
                }
            });
        }
    }

    public final void onClick(@Nullable VideoDataBean videoDataBean, int i) {
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNull(videoDataBean);
        bundle.putString(EventBusHub.SEARCH_TAG, videoDataBean.getTypeNameList().get(i));
        bundle.putString(EventBusHub.SEARCH_TITLE, videoDataBean.getTypeNameList().get(i));
        bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, true);
        PagerData pagerData = new PagerData(RouterHub.SEARCH_RESULT, bundle);
        SessionManager.getDefault().putCommonCache("key", videoDataBean.getType());
        EventBus.getDefault().post(pagerData, EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public final void setSearchKey(@Nullable String str) {
        this.searchKey = str;
    }
}
