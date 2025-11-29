package com.seven.movie.community.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.common.util.UriUtil;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityDetailContract;", "", ExifInterface.TAG_MODEL, "View", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public interface CommunityDetailContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0007H&J\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0007H&¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$Model;", "Lcom/jess/arms/mvp/IModel;", "queryBookMenu", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "postsId", "", "queryNext", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "id", "queryPostsDetail", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<PostsMenuRep>> queryBookMenu(int i);

        @NotNull
        Observable<BaseRep<List<PageResponse>>> queryNext(int i);

        @NotNull
        Observable<BaseRep<PageResponse>> queryPostsDetail(int i);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\bH&¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;", "Lcom/jess/arms/mvp/IView;", "backViewToListView", "", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "clickSendComment", UriUtil.LOCAL_CONTENT_SCHEME, "", "onCancel", "setBookMenu", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "setDetailData", "pageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "setInputHint", "hintText", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface View extends IView {
        void backViewToListView(@NotNull UpPlayerVideoView upPlayerVideoView);

        void clickSendComment(@NotNull String str);

        void onCancel(@NotNull String str);

        void setBookMenu(@NotNull PostsMenuRep postsMenuRep);

        void setDetailData(@NotNull PageResponse pageResponse);

        void setInputHint(@NotNull String str);
    }
}
