package p067e.p099b.p100a.p102b;

import android.view.inputmethod.InputMethodManager;
import com.blankj.utilcode.util.Utils;

/* renamed from: e.b.a.b.h */
/* loaded from: classes.dex */
public final class KeyboardUtils {
    /* renamed from: a */
    public static void m10331a() {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.m21318c().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(0, 0);
        }
    }
}
