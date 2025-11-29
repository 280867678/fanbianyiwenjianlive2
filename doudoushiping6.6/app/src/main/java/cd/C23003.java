package cd;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

/* renamed from: cd.̗̙̙̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C23003 extends InputConnectionWrapper {

    /* renamed from: ̙̙̗̗̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractC23009 f69720;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23003(InputConnection inputConnection, boolean z, AbstractC23009 r3) {
        super(inputConnection, z);
        this.f69720 = r3;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        if (C23005.m68710(str, bundle, this.f69720)) {
            return true;
        }
        return super.performPrivateCommand(str, bundle);
    }
}
