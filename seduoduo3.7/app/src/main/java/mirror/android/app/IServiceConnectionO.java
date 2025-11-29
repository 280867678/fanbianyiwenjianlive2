package mirror.android.app;

import android.app.IServiceConnection;
import android.content.ComponentName;
import android.os.IBinder;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefMethod;

/* loaded from: classes.dex */
public class IServiceConnectionO {
    public static Class<?> TYPE = RefClass.load(IServiceConnectionO.class, IServiceConnection.Stub.DESCRIPTOR);
    @MethodParams({ComponentName.class, IBinder.class, boolean.class})
    public static RefMethod<Void> connected;
}
