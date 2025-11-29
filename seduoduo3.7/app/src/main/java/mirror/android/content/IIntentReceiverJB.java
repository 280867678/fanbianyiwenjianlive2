package mirror.android.content;

import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Bundle;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefMethod;

/* loaded from: classes.dex */
public class IIntentReceiverJB {
    public static Class<?> TYPE = RefClass.load(IIntentReceiverJB.class, IIntentReceiver.Stub.DESCRIPTOR);
    @MethodParams({Intent.class, int.class, String.class, Bundle.class, boolean.class, boolean.class, int.class})
    public static RefMethod<Void> performReceive;
}
