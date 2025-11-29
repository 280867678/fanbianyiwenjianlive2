package d.l.c;

import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import d.l.a.a.a.c;
import java.io.File;

/* loaded from: classes.dex */
public class f1 {
    public static long a(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            return 0L;
        }
        try {
            if (new File(str).exists()) {
                return Os.stat(str).st_size;
            }
            return 0L;
        } catch (ErrnoException e2) {
            c.a(e2);
            return 0L;
        }
    }
}
