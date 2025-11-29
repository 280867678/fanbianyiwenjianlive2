package mirror.android.widget;

import android.os.IInterface;
import mirror.RefClass;
import mirror.RefStaticObject;

/* loaded from: classes.dex */
public class Toast {
    public static Class<?> TYPE = android.widget.Toast.class;
    public static RefStaticObject<IInterface> sService;

    static {
        RefClass.load(Toast.class, android.widget.Toast.class);
    }
}
