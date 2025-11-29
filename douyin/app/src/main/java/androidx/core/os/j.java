package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Message;
import androidx.annotation.NonNull;

/* compiled from: MessageCompat.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f1002a = true;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f1003b = true;

    private j() {
    }

    @SuppressLint({"NewApi"})
    public static void a(@NonNull Message message, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            message.setAsynchronous(z);
        } else if (f1002a && i >= 16) {
            try {
                message.setAsynchronous(z);
            } catch (NoSuchMethodError unused) {
                f1002a = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public static boolean a(@NonNull Message message) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            return message.isAsynchronous();
        }
        if (f1003b && i >= 16) {
            try {
                return message.isAsynchronous();
            } catch (NoSuchMethodError unused) {
                f1003b = false;
            }
        }
        return false;
    }
}
