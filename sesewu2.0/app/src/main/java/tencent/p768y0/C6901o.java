package tencent.p768y0;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p178f.OnContextAvailableListener;

/* compiled from: FragmentActivity.java */
/* renamed from: tencent.y0.o */
/* loaded from: classes.dex */
public class C6901o implements OnContextAvailableListener {
    public final /* synthetic */ ActivityC6903p this$0;

    public C6901o(ActivityC6903p pVar) {
        this.this$0 = pVar;
    }

    @Override // tencent.p178f.OnContextAvailableListener
    /* renamed from: a */
    public void mo894a(Context context) {
        FragmentHostCallback<?> yVar = this.this$0.f26070h.f26136a;
        yVar.f26167d.m1063b(yVar, yVar, null);
        Bundle a = this.this$0.f43d.f11151b.m7957a("android:support:fragments");
        if (a != null) {
            Parcelable parcelable = a.getParcelable("android:support:fragments");
            FragmentHostCallback<?> yVar2 = this.this$0.f26070h.f26136a;
            if (yVar2 instanceof ViewModelStoreOwner) {
                yVar2.f26167d.m1062b0(parcelable);
                return;
            }
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
    }
}
