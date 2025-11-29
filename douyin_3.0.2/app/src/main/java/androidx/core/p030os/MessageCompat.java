package androidx.core.p030os;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Message;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.os.j */
/* loaded from: classes.dex */
public final class MessageCompat {

    /* renamed from: a */
    private static boolean f3555a = true;

    /* renamed from: b */
    private static boolean f3556b = true;

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m35490a(@NonNull Message message, boolean z) {
        if (Build.VERSION.SDK_INT >= 22) {
            message.setAsynchronous(z);
        } else if (f3555a && Build.VERSION.SDK_INT >= 16) {
            try {
                message.setAsynchronous(z);
            } catch (NoSuchMethodError unused) {
                f3555a = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static boolean m35491a(@NonNull Message message) {
        if (Build.VERSION.SDK_INT >= 22) {
            return message.isAsynchronous();
        }
        if (f3556b && Build.VERSION.SDK_INT >= 16) {
            try {
                return message.isAsynchronous();
            } catch (NoSuchMethodError unused) {
                f3556b = false;
            }
        }
        return false;
    }

    private MessageCompat() {
    }
}
