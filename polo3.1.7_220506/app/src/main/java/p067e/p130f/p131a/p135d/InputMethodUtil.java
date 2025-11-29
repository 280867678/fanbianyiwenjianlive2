package p067e.p130f.p131a.p135d;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: e.f.a.d.r */
/* loaded from: classes.dex */
public class InputMethodUtil {
    /* renamed from: a */
    public static void m9082a(Context context, View view) {
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
    }
}
