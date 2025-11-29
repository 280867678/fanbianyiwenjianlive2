package androidx.core.p033os;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Message;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.os.j */
/* loaded from: classes.dex */
public final class MessageCompat {

    /* renamed from: a */
    private static boolean f4929a = true;

    /* renamed from: b */
    private static boolean f4930b = true;

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m39262a(@NonNull Message message, boolean z) {
        if (Build.VERSION.SDK_INT >= 22) {
            message.setAsynchronous(z);
        } else if (f4929a && Build.VERSION.SDK_INT >= 16) {
            try {
                message.setAsynchronous(z);
            } catch (NoSuchMethodError unused) {
                f4929a = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static boolean m39263a(@NonNull Message message) {
        if (Build.VERSION.SDK_INT >= 22) {
            return message.isAsynchronous();
        }
        if (f4930b && Build.VERSION.SDK_INT >= 16) {
            try {
                return message.isAsynchronous();
            } catch (NoSuchMethodError unused) {
                f4930b = false;
            }
        }
        return false;
    }

    private MessageCompat() {
    }
}
