package com.seven.movie.community.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.community.bean.TagRep;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/PostCommunityContract;", "", ExifInterface.TAG_MODEL, "View", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public interface PostCommunityContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/PostCommunityContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH&J \u0010\u0011\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/community/mvp/contract/PostCommunityContract$View;", "Lcom/jess/arms/mvp/IView;", "getPostfile", "", "Lcom/seven/movie/commonres/entity/PostFile;", "setApplyMovieStatus", "", "setPhoneMedia", "phoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "setTypeBtn", "check", "", "showSendPost", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "isPostContent", "showTag", "tags", "", "Lcom/seven/movie/commonservice/community/bean/TagRep;", "selectTagIds", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface View extends IView {
        @Nullable
        List<PostFile> getPostfile();

        void setApplyMovieStatus();

        void setPhoneMedia(@NotNull PhoneMedia phoneMedia);

        void setTypeBtn(boolean z);

        void showSendPost(@NotNull PostContent postContent, boolean z);

        void showTag(@NotNull List<TagRep> list, @Nullable int[] iArr);
    }
}
