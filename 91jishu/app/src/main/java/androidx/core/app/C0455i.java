package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.app.C0449g;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.app.i */
/* loaded from: classes.dex */
public class C0455i {

    /* renamed from: b */
    private static Field f2774b;

    /* renamed from: c */
    private static boolean f2775c;

    /* renamed from: a */
    private static final Object f2773a = new Object();

    /* renamed from: d */
    private static final Object f2776d = new Object();

    /* renamed from: a */
    public static SparseArray<Bundle> m24669a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Bundle m24668b(C0449g.C0450a c0450a) {
        Bundle bundle = new Bundle();
        IconCompat m24698e = c0450a.m24698e();
        bundle.putInt("icon", m24698e != null ? m24698e.m24568c() : 0);
        bundle.putCharSequence("title", c0450a.m24694i());
        bundle.putParcelable("actionIntent", c0450a.m24702a());
        Bundle bundle2 = c0450a.m24699d() != null ? new Bundle(c0450a.m24699d()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", c0450a.m24701b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m24665e(c0450a.m24697f()));
        bundle.putBoolean("showsUserInterface", c0450a.m24695h());
        bundle.putInt("semanticAction", c0450a.m24696g());
        return bundle;
    }

    /* renamed from: c */
    public static Bundle m24667c(Notification notification) {
        String str;
        String str2;
        synchronized (f2773a) {
            if (f2775c) {
                return null;
            }
            try {
                if (f2774b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f2775c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f2774b = declaredField;
                }
                Bundle bundle = (Bundle) f2774b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f2774b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                e = e;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f2775c = true;
                return null;
            } catch (NoSuchFieldException e2) {
                e = e2;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f2775c = true;
                return null;
            }
        }
    }

    /* renamed from: d */
    private static Bundle m24666d(C0457k c0457k) {
        new Bundle();
        throw null;
    }

    /* renamed from: e */
    private static Bundle[] m24665e(C0457k[] c0457kArr) {
        if (c0457kArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c0457kArr.length];
        for (int i = 0; i < c0457kArr.length; i++) {
            bundleArr[i] = m24666d(c0457kArr[i]);
        }
        return bundleArr;
    }

    /* renamed from: f */
    public static Bundle m24664f(Notification.Builder builder, C0449g.C0450a c0450a) {
        IconCompat m24698e = c0450a.m24698e();
        builder.addAction(m24698e != null ? m24698e.m24568c() : 0, c0450a.m24694i(), c0450a.m24702a());
        Bundle bundle = new Bundle(c0450a.m24699d());
        if (c0450a.m24697f() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", m24665e(c0450a.m24697f()));
        }
        if (c0450a.m24700c() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", m24665e(c0450a.m24700c()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", c0450a.m24701b());
        return bundle;
    }
}
