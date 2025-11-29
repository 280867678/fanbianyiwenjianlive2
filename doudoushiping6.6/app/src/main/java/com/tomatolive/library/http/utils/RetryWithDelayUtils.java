package com.tomatolive.library.http.utils;

import com.tomatolive.library.http.exception.ApiException;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class RetryWithDelayUtils implements AbstractC17774h<AbstractC18590z<? extends Throwable>, AbstractC18590z<?>> {
    private int maxRetries;
    private int retryCount = 0;
    private int retryDelaySecond;

    public RetryWithDelayUtils(int i, int i2) {
        this.maxRetries = i;
        this.retryDelaySecond = i2;
    }

    public AbstractC18590z<?> apply(AbstractC18590z<? extends Throwable> zVar) {
        return zVar.m15097o(new AbstractC17774h() { // from class: com.tomatolive.library.http.utils.-$$Lambda$RetryWithDelayUtils$HQiTDEfSs7y7BepC5x8y0BMKATw
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return RetryWithDelayUtils.this.lambda$apply$0$RetryWithDelayUtils((Throwable) obj);
            }
        });
    }

    public /* synthetic */ AbstractC17740ae lambda$apply$0$RetryWithDelayUtils(Throwable th) throws Exception {
        int code;
        if ((th instanceof ApiException) && ((code = ((ApiException) th).getCode()) == 101001 || code == 200023 || code == 200163 || code == 300004 || code == 300006 || code == 200164 || code == 200165 || code == 200166 || code == 200171 || code == 1100000 || code == 200169)) {
            return AbstractC18590z.m15357a(th);
        }
        int i = this.retryCount + 1;
        this.retryCount = i;
        if (i <= this.maxRetries) {
            return AbstractC18590z.m15326b(this.retryDelaySecond, TimeUnit.SECONDS);
        }
        return AbstractC18590z.m15357a(th);
    }
}
