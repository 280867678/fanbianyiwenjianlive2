package tencent.p520q0;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import tencent.p488p.AppCompatReceiveContentHelper;
import tencent.p520q0.InputContentInfoCompat;

/* renamed from: tencent.q0.b */
/* loaded from: classes.dex */
public class InputConnectionCompat extends InputConnectionWrapper {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4423c f17540a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputConnectionCompat(InputConnection inputConnection, boolean z, AbstractC4423c cVar) {
        super(inputConnection, z);
        this.f17540a = cVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        if (((AppCompatReceiveContentHelper) this.f17540a).m5175a(inputContentInfo == null ? null : new InputContentInfoCompat(new InputContentInfoCompat.C4424a(inputContentInfo)), i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
