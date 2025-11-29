package com.seven.movie.commonservice.user.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.user.listener.AvatarListener;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonservice/user/service/AvatarServiceBizService;", "Lcom/seven/movie/commonservice/common/BizService;", "selectRechargeRecord", "", "avatarListener", "Lcom/seven/movie/commonservice/user/listener/AvatarListener;", "uploadAvatarIcon", "uploadRechargePic", "path", "", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface AvatarServiceBizService extends BizService {
    void selectRechargeRecord(@NotNull AvatarListener avatarListener);

    void uploadAvatarIcon(@NotNull AvatarListener avatarListener);

    void uploadRechargePic(@NotNull AvatarListener avatarListener, @NotNull String str);
}
