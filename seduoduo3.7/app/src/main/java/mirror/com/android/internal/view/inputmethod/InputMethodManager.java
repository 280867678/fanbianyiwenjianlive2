package mirror.com.android.internal.view.inputmethod;

import android.os.IInterface;
import mirror.RefClass;
import mirror.RefObject;

/* loaded from: classes.dex */
public class InputMethodManager {
    public static Class<?> TYPE = android.view.inputmethod.InputMethodManager.class;
    public static RefObject<IInterface> mService;

    static {
        RefClass.load(InputMethodManager.class, android.view.inputmethod.InputMethodManager.class);
    }
}
