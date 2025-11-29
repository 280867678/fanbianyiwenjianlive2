package mirror.android.content;

import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Bundle;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefMethod;

/* loaded from: classes.dex */
public class IIntentReceiver {
    public static Class<?> TYPE = RefClass.load(IIntentReceiver.class, IIntentReceiver.Stub.DESCRIPTOR);
    @MethodParams({Intent.class, int.class, String.class, Bundle.class, boolean.class, boolean.class})
    public static RefMethod<Void> performReceive;
}
