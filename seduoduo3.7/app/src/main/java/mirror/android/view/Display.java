package mirror.android.view;

import android.os.IInterface;
import mirror.RefClass;
import mirror.RefStaticObject;

/* loaded from: classes.dex */
public class Display {
    public static Class<?> TYPE = android.view.Display.class;
    public static RefStaticObject<IInterface> sWindowManager;

    static {
        RefClass.load(Display.class, android.view.Display.class);
    }
}
