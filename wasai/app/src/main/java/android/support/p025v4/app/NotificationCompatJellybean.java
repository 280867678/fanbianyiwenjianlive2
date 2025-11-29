package android.support.p025v4.app;

import android.app.Notification;
import android.os.Bundle;
import android.support.p025v4.app.NotificationCompat;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.app.z */
/* loaded from: classes.dex */
public class NotificationCompatJellybean {

    /* renamed from: b */
    private static Field f1887b;

    /* renamed from: c */
    private static boolean f1888c;

    /* renamed from: a */
    private static final Object f1886a = new Object();

    /* renamed from: d */
    private static final Object f1889d = new Object();

    /* renamed from: a */
    public static SparseArray<Bundle> m24488a(List<Bundle> list) {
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

    /* renamed from: a */
    public static Bundle m24491a(Notification notification) {
        synchronized (f1886a) {
            if (f1888c) {
                return null;
            }
            try {
                if (f1887b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f1888c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f1887b = declaredField;
                }
                Bundle bundle = (Bundle) f1887b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f1887b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e("NotificationCompat", "Unable to access notification extras", e);
                f1888c = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e("NotificationCompat", "Unable to access notification extras", e2);
                f1888c = true;
                return null;
            }
        }
    }

    /* renamed from: a */
    public static Bundle m24492a(Notification.Builder builder, NotificationCompat.C0297a aVar) {
        builder.addAction(aVar.m24524a(), aVar.m24523b(), aVar.m24522c());
        Bundle bundle = new Bundle(aVar.m24521d());
        if (aVar.m24519f() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", m24487a(aVar.m24519f()));
        }
        if (aVar.m24517h() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", m24487a(aVar.m24517h()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m24520e());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bundle m24489a(NotificationCompat.C0297a aVar) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putInt("icon", aVar.m24524a());
        bundle2.putCharSequence("title", aVar.m24523b());
        bundle2.putParcelable("actionIntent", aVar.m24522c());
        if (aVar.m24521d() != null) {
            bundle = new Bundle(aVar.m24521d());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m24520e());
        bundle2.putBundle("extras", bundle);
        bundle2.putParcelableArray("remoteInputs", m24487a(aVar.m24519f()));
        bundle2.putBoolean("showsUserInterface", aVar.m24516i());
        bundle2.putInt("semanticAction", aVar.m24518g());
        return bundle2;
    }

    /* renamed from: a */
    private static Bundle m24490a(RemoteInput acVar) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", acVar.m24846a());
        bundle.putCharSequence("label", acVar.m24843b());
        bundle.putCharSequenceArray("choices", acVar.m24842c());
        bundle.putBoolean("allowFreeFormInput", acVar.m24840e());
        bundle.putBundle("extras", acVar.m24839f());
        Set<String> d = acVar.m24841d();
        if (d != null && !d.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(d.size());
            for (String str : d) {
                arrayList.add(str);
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* renamed from: a */
    private static Bundle[] m24487a(RemoteInput[] acVarArr) {
        if (acVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[acVarArr.length];
        for (int i = 0; i < acVarArr.length; i++) {
            bundleArr[i] = m24490a(acVarArr[i]);
        }
        return bundleArr;
    }
}
