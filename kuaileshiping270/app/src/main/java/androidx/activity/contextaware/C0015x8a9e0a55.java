package androidx.activity.contextaware;

import android.content.Context;
import com.google.android.exoplayer2.util.AbstractC1230az;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1831rs;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;

/* renamed from: androidx.activity.contextaware.ContextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1 */
/* loaded from: classes7.dex */
public final class C0015x8a9e0a55 implements OnContextAvailableListener {
    public final /* synthetic */ AbstractC1230az $co;
    public final /* synthetic */ AbstractC2015wv $onContextAvailable$inlined;
    public final /* synthetic */ ContextAware $this_withContextAvailable$inlined;

    public C0015x8a9e0a55(AbstractC1230az azVar, ContextAware contextAware, AbstractC2015wv wvVar) {
        this.$co = azVar;
        this.$this_withContextAvailable$inlined = contextAware;
        this.$onContextAvailable$inlined = wvVar;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public void onContextAvailable(Context context) {
        Object obj;
        C1907tw.OooO0o0(context, "context");
        AbstractC1230az azVar = this.$co;
        try {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            obj = this.$onContextAvailable$inlined.invoke(context);
            C1831rs.OooO00o(obj);
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            obj = C1868ss.OooO00o(th);
            C1831rs.OooO00o(obj);
        }
        azVar.resumeWith(obj);
    }
}
