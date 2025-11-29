package cd;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* renamed from: cd.̗̙̙̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C23004 extends InputConnectionWrapper {

    /* renamed from: ̙̙̗̗̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractC23009 f69721;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23004(InputConnection inputConnection, boolean z, AbstractC23009 r3) {
        super(inputConnection, z);
        this.f69721 = r3;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        if (this.f69721.m68708(C23008.m68709(inputContentInfo), i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
