package d.l.c;

import android.content.SharedPreferences;
import android.os.Build;

/* loaded from: classes.dex */
public final class f9 {
    public static void a(SharedPreferences.Editor editor) {
        if (Build.VERSION.SDK_INT > 8) {
            editor.apply();
        } else {
            editor.commit();
        }
    }
}
