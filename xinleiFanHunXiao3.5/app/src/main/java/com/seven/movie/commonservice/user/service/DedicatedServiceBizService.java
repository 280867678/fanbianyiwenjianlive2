package com.seven.movie.commonservice.user.service;

import android.content.Context;
import com.seven.movie.commonservice.common.BizService;
import com.slzhibo.library.utils.LogConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/commonservice/user/service/DedicatedServiceBizService;", "Lcom/seven/movie/commonservice/common/BizService;", "normalService", "", LogConstants.SERVICE_TYPE, "", "openDedicatedService", "context", "Landroid/content/Context;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface DedicatedServiceBizService extends BizService {
    void normalService(int i);

    void openDedicatedService(@NotNull Context context, int i);
}
