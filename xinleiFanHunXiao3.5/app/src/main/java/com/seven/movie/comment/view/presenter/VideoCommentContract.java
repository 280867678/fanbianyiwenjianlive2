package com.seven.movie.comment.view.presenter;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/comment/view/presenter/VideoCommentContract;", "", ExifInterface.TAG_MODEL, "View", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public interface VideoCommentContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/comment/view/presenter/VideoCommentContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H&¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/comment/view/presenter/VideoCommentContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "showAddCommentResult", "", "addStatus", "", "showCommentInfo", "replyCount", "showInput", "hintText", "", "addCommentType", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public interface View extends IPageView {
        void showAddCommentResult(int i);

        void showCommentInfo(int i);

        void showInput(@NotNull String str, int i);
    }
}
