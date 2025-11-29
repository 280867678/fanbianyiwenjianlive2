package e.b.a.b;

import android.view.inputmethod.InputMethodManager;
import com.blankj.utilcode.util.Utils;

/* compiled from: KeyboardUtils.java */
/* loaded from: classes.dex */
public final class h {
    public static void a() {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.c().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(0, 0);
        }
    }
}
