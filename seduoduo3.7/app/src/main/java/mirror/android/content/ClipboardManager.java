package mirror.android.content;

import android.os.IInterface;
import mirror.RefClass;
import mirror.RefStaticMethod;
import mirror.RefStaticObject;

/* loaded from: classes.dex */
public class ClipboardManager {
    public static Class<?> TYPE = android.content.ClipboardManager.class;
    public static RefStaticMethod<IInterface> getService;
    public static RefStaticObject<IInterface> sService;

    static {
        RefClass.load(ClipboardManager.class, android.content.ClipboardManager.class);
    }
}
