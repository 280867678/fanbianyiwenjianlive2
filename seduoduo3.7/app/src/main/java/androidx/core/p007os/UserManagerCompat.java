package androidx.core.p007os;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.os.UserManagerCompat */
/* loaded from: classes.dex */
public class UserManagerCompat {
    /* renamed from: a */
    public static boolean m39885a(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
        return true;
    }
}
