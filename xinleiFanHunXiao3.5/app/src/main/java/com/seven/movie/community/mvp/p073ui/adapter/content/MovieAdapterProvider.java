package com.seven.movie.community.mvp.p073ui.adapter.content;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.CommunityMovieItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0011\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bJ\b\u0010\u0016\u001a\u00020\u0012H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "videoCallBack", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "(Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;)V", "isEdit", "", "movieCanClick", "getVideoCallBack", "()Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "setVideoCallBack", "convert", "", "holder", "model", "p2", "", TtmlNode.TAG_LAYOUT, "setEdit", "setMovieCanClick", "viewType", "VideoInitCallBack", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.content.MovieAdapterProvider */
/* loaded from: classes11.dex */
public final class MovieAdapterProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private boolean isEdit;
    private boolean movieCanClick;
    @Nullable
    private VideoInitCallBack videoCallBack;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "", "onVideoInitSuccess", "", "movieView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.adapter.content.MovieAdapterProvider$VideoInitCallBack */
    /* loaded from: classes11.dex */
    public interface VideoInitCallBack {
        void onVideoInitSuccess(@NotNull CommunityMovieItemView communityMovieItemView);
    }

    public MovieAdapterProvider() {
        this(null, 1, null);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 3;
    }

    public MovieAdapterProvider(@Nullable VideoInitCallBack videoInitCallBack) {
        this.videoCallBack = videoInitCallBack;
        this.movieCanClick = true;
    }

    public /* synthetic */ MovieAdapterProvider(VideoInitCallBack videoInitCallBack, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : videoInitCallBack);
    }

    @Nullable
    public final VideoInitCallBack getVideoCallBack() {
        return this.videoCallBack;
    }

    public final void setVideoCallBack(@Nullable VideoInitCallBack videoInitCallBack) {
        this.videoCallBack = videoInitCallBack;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4334R.C4341layout.item_content_movie;
    }

    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable MultiTypeItem multiTypeItem, int i) {
        CommunityMovieItemView communityMovieItemView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        PageResponse pageResponse = multiTypeItem != null ? (PageResponse) multiTypeItem.getData() : null;
        if (pageResponse != null && (communityMovieItemView = (CommunityMovieItemView) holder.getView(C4334R.C4339id.cmv_movie_view)) != null) {
            communityMovieItemView.setMovieClick(this.movieCanClick);
            communityMovieItemView.setEdit(this.isEdit);
            communityMovieItemView.bindData(pageResponse);
            VideoInitCallBack videoInitCallBack = this.videoCallBack;
            if (videoInitCallBack != null) {
                videoInitCallBack.onVideoInitSuccess(communityMovieItemView);
            }
        }
    }

    public final void setMovieCanClick(boolean z) {
        this.movieCanClick = z;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }
}
