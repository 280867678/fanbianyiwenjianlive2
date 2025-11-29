package com.slzhibo.library.http.utils;

import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import java.util.concurrent.TimeUnit;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.p483a0.Function;

/* loaded from: classes2.dex */
public class RetryWithDelayUtils implements Function<Observable<? extends Throwable>, Observable<?>> {
    public int maxRetries;
    public int retryCount = 0;
    public int retryDelaySecond;

    public RetryWithDelayUtils(int i, int i2) {
        this.maxRetries = i;
        this.retryDelaySecond = i2;
    }

    /* renamed from: a */
    public /* synthetic */ ObservableSource m18388a(Throwable th) throws Exception {
        int code;
        if ((th instanceof ApiException) && ((code = ((ApiException) th).getCode()) == 101001 || code == 200023 || code == 200163 || code == 300004 || code == 300006 || code == 200164 || code == 200165 || code == 200166 || code == 200171 || code == 1100000 || code == 200169)) {
            return Observable.m502a(th);
        }
        int i = this.retryCount + 1;
        this.retryCount = i;
        if (i <= this.maxRetries) {
            return Observable.m477e(this.retryDelaySecond, TimeUnit.SECONDS);
        }
        return Observable.m502a(th);
    }

    public Observable<?> apply(Observable<? extends Throwable> mVar) {
        return mVar.m522a(new Function() { // from class: e.t.a.g.m.a
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return RetryWithDelayUtils.this.m18388a((Throwable) obj);
            }
        });
    }
}
