package tencent.p376lb;

import android.util.Log;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tencent.p111cs.ObservableError;
import tencent.p111cs.ObservableTimer;
import tencent.p362ks.Schedulers;
import tencent.p376lb.C3072d;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.ObservableSource;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;
import tencent.p764xr.C6840a;

/* renamed from: tencent.lb.b */
/* loaded from: classes.dex */
public class RetryWhenNetworkException implements AbstractC5961d<C3072d.C3073a, ObservableSource<?>> {
    public final /* synthetic */ C3072d this$0;

    public RetryWhenNetworkException(C3072d dVar) {
        this.this$0 = dVar;
    }

    @Override // tencent.p702vr.AbstractC5961d
    public ObservableSource<?> apply(C3072d.C3073a aVar) {
        C3072d.C3073a aVar2 = aVar;
        Throwable th = aVar2.f13261b;
        if ((th instanceof ConnectException) || (th instanceof SocketTimeoutException) || (th instanceof TimeoutException)) {
            int i = aVar2.f13260a;
            Objects.requireNonNull(this.this$0);
            if (i < 4) {
                StringBuilder T = outline.m3646T("retry---->");
                T.append(aVar2.f13260a);
                Log.e("tag", T.toString());
                Objects.requireNonNull(this.this$0);
                long j = aVar2.f13260a - 1;
                Objects.requireNonNull(this.this$0);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                AbstractC5237j jVar = Schedulers.f12964a;
                Objects.requireNonNull(timeUnit, "unit is null");
                Objects.requireNonNull(jVar, "scheduler is null");
                return new ObservableTimer(Math.max((j * 3000) + 3000, 0L), timeUnit, jVar);
            }
        }
        Throwable th2 = aVar2.f13261b;
        Objects.requireNonNull(th2, "exception is null");
        return new ObservableError(new C6840a.CallableC6845e(th2));
    }
}
