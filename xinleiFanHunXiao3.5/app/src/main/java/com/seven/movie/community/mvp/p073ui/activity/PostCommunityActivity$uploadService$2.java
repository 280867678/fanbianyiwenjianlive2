package com.seven.movie.community.mvp.p073ui.activity;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "kotlin.jvm.PlatformType", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.PostCommunityActivity$uploadService$2 */
/* loaded from: classes11.dex */
final class PostCommunityActivity$uploadService$2 extends Lambda implements Function0<UploadService> {
    public static final PostCommunityActivity$uploadService$2 INSTANCE = new PostCommunityActivity$uploadService$2();

    PostCommunityActivity$uploadService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final UploadService invoke() {
        return (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
    }
}
