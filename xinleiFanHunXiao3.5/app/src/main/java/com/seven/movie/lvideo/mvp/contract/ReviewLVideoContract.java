package com.seven.movie.lvideo.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.LongVideoView;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract;", "", ExifInterface.TAG_MODEL, "View", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public interface ReviewLVideoContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\u0007H&J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H&JH\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0017j\b\u0012\u0004\u0012\u00020\t`\u00182\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000bH&¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;", "Lcom/jess/arms/mvp/IView;", "getLongVideoView", "Lcom/seven/movie/player/mvp/ui/widget/player/LongVideoView;", "getVideView", "Lcom/seven/movie/lvideo/mvp/view/LVideoView;", "playVideo", "", "videoUrl", "", "rotate", "", "ipfsUrl", "videoId", "releasePlayer", "showReviewBtn", "show", "", "showVideoInfo", "reviewName", "author", "title", "tags", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "videoThumb", "watchTime", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public interface View extends IView {
        @Nullable
        LongVideoView getLongVideoView();

        @Nullable
        LVideoView getVideView();

        void playVideo(@NotNull String str, int i, @NotNull String str2, int i2);

        void releasePlayer();

        void showReviewBtn(boolean z);

        void showVideoInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ArrayList<String> arrayList, @NotNull String str4, int i);
    }
}
