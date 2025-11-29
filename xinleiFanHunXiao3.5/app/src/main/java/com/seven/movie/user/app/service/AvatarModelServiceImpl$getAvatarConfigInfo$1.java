package com.seven.movie.user.app.service;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.uploadfile.bean.UploadMinioTokenp;
import com.seven.movie.commonservice.user.listener.AvatarListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, m104d2 = {"com/seven/movie/user/app/service/AvatarModelServiceImpl$getAvatarConfigInfo$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/uploadfile/bean/UploadMinioTokenp;", "onFail", "", "code", "", "onSuccess", "data", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class AvatarModelServiceImpl$getAvatarConfigInfo$1 implements NetModelCallback<UploadMinioTokenp> {
    final /* synthetic */ AvatarListener $avatarListener;
    final /* synthetic */ AvatarModelServiceImpl this$0;

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onError(Throwable th) {
        NetModelCallback.CC.$default$onError(this, th);
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public void onFail(@NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
    }

    @Override // com.seven.movie.commonservice.common.NetModelCallback
    public /* synthetic */ void onFail(String str, String str2) {
        NetModelCallback.CC.$default$onFail(this, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AvatarModelServiceImpl$getAvatarConfigInfo$1(AvatarModelServiceImpl avatarModelServiceImpl, AvatarListener avatarListener) {
        this.this$0 = avatarModelServiceImpl;
        this.$avatarListener = avatarListener;
    }

    public void onSuccess(@NotNull UploadMinioTokenp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.this$0.selectAvatar(new AvatarListener() { // from class: com.seven.movie.user.app.service.AvatarModelServiceImpl$getAvatarConfigInfo$1$onSuccess$1
            @Override // com.seven.movie.commonservice.user.listener.AvatarListener
            public void onFail(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.seven.movie.commonservice.user.listener.AvatarListener
            public void getAvatarPath(@NotNull String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                AvatarModelServiceImpl$getAvatarConfigInfo$1 avatarModelServiceImpl$getAvatarConfigInfo$1 = AvatarModelServiceImpl$getAvatarConfigInfo$1.this;
                avatarModelServiceImpl$getAvatarConfigInfo$1.this$0.uploadPic(avatarModelServiceImpl$getAvatarConfigInfo$1.$avatarListener, path, 4, 102);
            }
        }, true, false);
    }
}
