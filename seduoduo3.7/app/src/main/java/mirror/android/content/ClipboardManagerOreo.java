package mirror.android.content;

import android.content.ClipboardManager;
import android.os.IInterface;
import mirror.RefClass;
import mirror.RefObject;

/* loaded from: classes.dex */
public class ClipboardManagerOreo {
    public static Class<?> TYPE = ClipboardManager.class;
    public static RefObject<IInterface> mService;

    static {
        RefClass.load(ClipboardManagerOreo.class, ClipboardManager.class);
    }
}
