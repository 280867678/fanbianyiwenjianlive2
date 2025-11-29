package com.seven.movie.uploadfilm.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.data.UploadCommunityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import com.seven.movie.commonservice.uploadfile.service.UploadMinioService;
import com.seven.movie.uploadfilm.mvp.model.api.Api;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(name = "上传接口", path = RouterHub.UploadComponent.UPLOAD_INFO_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/uploadfilm/app/service/UploadInfoServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "()V", "getPostsUploadMinioToken", "", "compose", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/commonservice/uploadfile/bean/UploadMinioTokenp;", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes5.dex */
public final class UploadInfoServiceImpl extends HModelService implements UploadMinioService {
    @Override // com.seven.movie.commonservice.uploadfile.service.UploadMinioService
    public void getPostsUploadMinioToken(@NotNull ObservableTransformer<BaseRep<UploadMinioTokenp>, BaseRep<UploadMinioTokenp>> compose, @NotNull final NetModelCallback<UploadMinioTokenp> netModelCallback) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "netModelCallback");
        ((Api) getApi(Api.class)).getPostsUploadMinioToken(convertBaseReq()).compose(compose).subscribe(new ResultHandleSubscriber<UploadMinioTokenp>() { // from class: com.seven.movie.uploadfilm.app.service.UploadInfoServiceImpl$getPostsUploadMinioToken$1
            public void onSuccessHandler(@NotNull UploadMinioTokenp uploadMinioTokenp) {
                Intrinsics.checkNotNullParameter(uploadMinioTokenp, "uploadMinioTokenp");
                UploadCommunityUtils.INSTANCE.saveUploadConfig(uploadMinioTokenp);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(uploadMinioTokenp);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(msg);
                }
            }
        });
    }
}
