package com.seven.movie.p084im.app;

import com.seven.movie.p084im.mvp.model.p086db.service.IMService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/im/app/WatchMsgInterceptor;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.WatchMsgInterceptor */
/* loaded from: classes13.dex */
public final class WatchMsgInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        boolean contains$default;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) request.url().toString(), (CharSequence) "im/watch/watchChatMsg", false, 2, (Object) null);
        if (contains$default) {
            return chain.withConnectTimeout(IMService.INSTANCE.getWATCH_CHAT_MSG_TIMEOUT(), TimeUnit.SECONDS).withReadTimeout(IMService.INSTANCE.getWATCH_CHAT_MSG_TIMEOUT(), TimeUnit.SECONDS).withWriteTimeout(IMService.INSTANCE.getWATCH_CHAT_MSG_TIMEOUT(), TimeUnit.SECONDS).proceed(request);
        }
        return chain.proceed(request);
    }
}
