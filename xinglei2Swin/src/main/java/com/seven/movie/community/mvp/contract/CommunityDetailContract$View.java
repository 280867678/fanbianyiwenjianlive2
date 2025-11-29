package com.seven.movie.community.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\bH&¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;", "Lcom/jess/arms/mvp/IView;", "backViewToListView", "", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "clickSendComment", "content", "", "onCancel", "setBookMenu", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "setDetailData", "pageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "setInputHint", "hintText", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface CommunityDetailContract$View extends IView {
    void backViewToListView(@NotNull UpPlayerVideoView upPlayerVideoView);

    void clickSendComment(@NotNull String str);

    void onCancel(@NotNull String str);

    void setBookMenu(@NotNull PostsMenuRep postsMenuRep);

    void setDetailData(@NotNull PageResponse pageResponse);

    void setInputHint(@NotNull String str);
}
