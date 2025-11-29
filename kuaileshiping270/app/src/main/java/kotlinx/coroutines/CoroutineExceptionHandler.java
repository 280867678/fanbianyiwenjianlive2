package kotlinx.coroutines;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* loaded from: classes5.dex */
public interface CoroutineExceptionHandler extends AbstractC1582ku.OooO0O0 {
    public static final OooO00o OooO0O0 = OooO00o.OooO00o;

    /* loaded from: classes5.dex */
    public static final class OooO00o implements AbstractC1582ku.OooO0OO<CoroutineExceptionHandler> {
        public static final /* synthetic */ OooO00o OooO00o = new OooO00o();
    }

    void handleException(AbstractC1582ku kuVar, Throwable th);
}
