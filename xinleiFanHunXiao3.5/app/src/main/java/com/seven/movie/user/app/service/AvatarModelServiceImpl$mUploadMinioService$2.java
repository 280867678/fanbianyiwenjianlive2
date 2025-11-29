package com.seven.movie.user.app.service;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.uploadfile.service.UploadMinioService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/uploadfile/service/UploadMinioService;", "kotlin.jvm.PlatformType", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
final class AvatarModelServiceImpl$mUploadMinioService$2 extends Lambda implements Function0<UploadMinioService> {
    public static final AvatarModelServiceImpl$mUploadMinioService$2 INSTANCE = new AvatarModelServiceImpl$mUploadMinioService$2();

    AvatarModelServiceImpl$mUploadMinioService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final UploadMinioService invoke() {
        return (UploadMinioService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_INFO_SERVICE);
    }
}
