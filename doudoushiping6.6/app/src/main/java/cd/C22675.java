package cd;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* renamed from: cd.̗̖̖̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22675 {
    C22675() {
    }

    /* renamed from: ̗ */
    public static InputConnection m69223(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                } else if (parent instanceof AbstractC22583) {
                    editorInfo.hintText = ((AbstractC22583) parent).getHint();
                    break;
                } else {
                    parent = parent.getParent();
                }
            }
        }
        return inputConnection;
    }
}
