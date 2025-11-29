package com.seven.movie.commonservice.uploadfile.service;

import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "Lcom/seven/movie/commonservice/common/ModelService;", "getPostsUploadMinioToken", "", "compose", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/commonservice/uploadfile/bean/UploadMinioTokenp;", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface UploadMinioService extends ModelService {
    void getPostsUploadMinioToken(@NotNull ObservableTransformer<BaseRep<UploadMinioTokenp>, BaseRep<UploadMinioTokenp>> observableTransformer, @NotNull NetModelCallback<UploadMinioTokenp> netModelCallback);
}
