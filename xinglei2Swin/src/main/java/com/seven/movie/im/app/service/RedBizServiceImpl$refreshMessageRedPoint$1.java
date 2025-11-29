package com.seven.movie.im.app.service;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\b\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/im/app/service/RedBizServiceImpl$refreshMessageRedPoint$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "", "", "onFail", "", "code", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RedBizServiceImpl$refreshMessageRedPoint$1 implements NetModelCallback<Map<String, ? extends Integer>> {
    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
    }

    public void onSuccess(@NotNull Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "data");
    }

    RedBizServiceImpl$refreshMessageRedPoint$1() {
    }
}
