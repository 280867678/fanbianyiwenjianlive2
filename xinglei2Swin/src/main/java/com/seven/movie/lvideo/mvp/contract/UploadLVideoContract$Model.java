package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.lvideo.bean.UploadTokenResponse;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import okhttp3.MultipartBody.Part;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\u0003H&J\u001a\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$Model;", "Lcom/jess/arms/mvp/IModel;", "getToken", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/lvideo/bean/UploadTokenResponse;", "path", "", "file", "Lokhttp3/MultipartBody$Part;", "queryHotShortVideoTagList", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/lvideo/mvp/model/entity/TagBean;", "videoTitleCheck", "title", "Lcom/seven/movie/commonservice/lvideo/bean/TitleCheckBean;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface UploadLVideoContract$Model extends IModel {
    @NotNull
    Observable<UploadTokenResponse> getToken(@NotNull String str, @NotNull Part part);

    @NotNull
    Observable<BaseRep<List<TagBean>>> queryHotShortVideoTagList();

    @NotNull
    Observable<BaseRep<?>> videoTitleCheck(@NotNull TitleCheckBean titleCheckBean);
}
