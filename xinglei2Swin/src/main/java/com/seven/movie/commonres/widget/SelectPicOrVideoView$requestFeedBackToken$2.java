package com.seven.movie.commonres.widget;

import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/commonres/widget/SelectPicOrVideoView$requestFeedBackToken$2", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/user/bean/UploadTokenFeedBackResponse;", "onFail", "", "code", "", "onSuccess", "data", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SelectPicOrVideoView$requestFeedBackToken$2 implements NetModelCallback<UploadTokenFeedBackResponse> {
    final /* synthetic */ SelectPicOrVideoView this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    SelectPicOrVideoView$requestFeedBackToken$2(SelectPicOrVideoView selectPicOrVideoView) {
        this.this$0 = selectPicOrVideoView;
    }

    public void onSuccess(@NotNull UploadTokenFeedBackResponse uploadTokenFeedBackResponse) {
        Intrinsics.checkNotNullParameter(uploadTokenFeedBackResponse, "data");
        this.this$0.getMLoadingDialog().hiddenDialog();
        uploadTokenFeedBackResponse = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig();
        int i = -1;
        this.this$0.getPhoneMedia().setMaxDuration(uploadTokenFeedBackResponse != null ? uploadTokenFeedBackResponse.getUploadMaxDuration() : -1);
        this.this$0.getPhoneMedia().setMinDuration(uploadTokenFeedBackResponse != null ? uploadTokenFeedBackResponse.getUploadMinDuration() : -1);
        PhoneMedia phoneMedia = this.this$0.getPhoneMedia();
        if (uploadTokenFeedBackResponse != null) {
            i = uploadTokenFeedBackResponse.getUploadMaxSize();
        }
        phoneMedia.setFileMaxSize(i);
        this.this$0.selectPicture();
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        this.this$0.getMLoadingDialog().hiddenDialog();
    }
}
