package com.hex.wanshiwu.download.exception;

import android.util.Log;
import com.tencent.smtt.export.external.DexClassLoaderProvider;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public class RetryWhenNetworkException implements Function<Observable<? extends Throwable>, ObservableSource<?>> {

    /* renamed from: a */
    public int f28570a = 3;

    /* renamed from: b */
    public long f28571b = DexClassLoaderProvider.LOAD_DEX_DELAY;

    /* renamed from: c */
    public long f28572c = DexClassLoaderProvider.LOAD_DEX_DELAY;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Wrapper {

        /* renamed from: a */
        public int f28573a;

        /* renamed from: b */
        public Throwable f28574b;

        public Wrapper(Throwable th, int i) {
            this.f28573a = i;
            this.f28574b = th;
        }
    }

    /* renamed from: a */
    public Observable<?> apply(Observable<? extends Throwable> observable) {
        return observable.m5705a(Observable.m5712a(1, this.f28570a + 1), new BiFunction<Throwable, Integer, Wrapper>() { // from class: com.hex.wanshiwu.download.exception.RetryWhenNetworkException.2
            /* renamed from: a */
            public Wrapper apply(Throwable th, Integer num) {
                return new Wrapper(th, num.intValue());
            }
        }).m5698a(new Function<Wrapper, ObservableSource<?>>() { // from class: com.hex.wanshiwu.download.exception.RetryWhenNetworkException.1
            /* renamed from: a */
            public ObservableSource<?> apply(Wrapper wrapper) {
                if ((!(wrapper.f28574b instanceof ConnectException) && !(wrapper.f28574b instanceof SocketTimeoutException) && !(wrapper.f28574b instanceof TimeoutException)) || wrapper.f28573a >= RetryWhenNetworkException.this.f28570a + 1) {
                    return Observable.m5685b(wrapper.f28574b);
                }
                Log.e("tag", "retry---->" + wrapper.f28573a);
                return Observable.m5710a(RetryWhenNetworkException.this.f28571b + ((wrapper.f28573a - 1) * RetryWhenNetworkException.this.f28572c), TimeUnit.MILLISECONDS);
            }
        });
    }
}
