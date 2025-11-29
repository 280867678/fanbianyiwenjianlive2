package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NotificationCompatJellybean.java */
@RequiresApi(16)
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public static final String f769a = "NotificationCompat";

    /* renamed from: b  reason: collision with root package name */
    static final String f770b = "android.support.dataRemoteInputs";

    /* renamed from: c  reason: collision with root package name */
    static final String f771c = "android.support.allowGeneratedReplies";

    /* renamed from: d  reason: collision with root package name */
    private static final String f772d = "icon";
    private static final String e = "title";
    private static final String f = "actionIntent";
    private static final String g = "extras";
    private static final String h = "remoteInputs";
    private static final String i = "dataOnlyRemoteInputs";
    private static final String j = "resultKey";
    private static final String k = "label";
    private static final String l = "choices";
    private static final String m = "allowFreeFormInput";
    private static final String n = "allowedDataTypes";
    private static final String o = "semanticAction";
    private static final String p = "showsUserInterface";
    private static Field r;
    private static boolean s;
    private static Field u;
    private static Field v;
    private static Field w;
    private static Field x;
    private static boolean y;
    private static final Object q = new Object();
    private static final Object t = new Object();

    private o() {
    }

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i2 = 0; i2 < size; i2++) {
            Bundle bundle = list.get(i2);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i2, bundle);
            }
        }
        return sparseArray;
    }

    private static Object[] b(Notification notification) {
        synchronized (t) {
            if (!a()) {
                return null;
            }
            try {
                return (Object[]) u.get(notification);
            } catch (IllegalAccessException e2) {
                Log.e(f769a, "Unable to access notification actions", e2);
                y = true;
                return null;
            }
        }
    }

    public static Bundle c(Notification notification) {
        synchronized (q) {
            if (s) {
                return null;
            }
            try {
                if (r == null) {
                    Field declaredField = Notification.class.getDeclaredField(g);
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e(f769a, "Notification.extras field is not of type Bundle");
                        s = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    r = declaredField;
                }
                Bundle bundle = (Bundle) r.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    r.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e2) {
                Log.e(f769a, "Unable to access notification extras", e2);
                s = true;
                return null;
            } catch (NoSuchFieldException e3) {
                Log.e(f769a, "Unable to access notification extras", e3);
                s = true;
                return null;
            }
        }
    }

    public static NotificationCompat.Action a(int i2, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        boolean z;
        RemoteInput[] remoteInputArr;
        RemoteInput[] remoteInputArr2;
        if (bundle != null) {
            remoteInputArr2 = a(a(bundle, n.f));
            remoteInputArr = a(a(bundle, f770b));
            z = bundle.getBoolean(f771c);
        } else {
            remoteInputArr2 = null;
            remoteInputArr = null;
            z = false;
        }
        return new NotificationCompat.Action(i2, charSequence, pendingIntent, bundle, remoteInputArr2, remoteInputArr, z, 0, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NotificationCompat.Action b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(g);
        return new NotificationCompat.Action(bundle.getInt(f772d), bundle.getCharSequence("title"), (PendingIntent) bundle.getParcelable(f), bundle.getBundle(g), a(a(bundle, h)), a(a(bundle, i)), bundle2 != null ? bundle2.getBoolean(f771c, false) : false, bundle.getInt(o), bundle.getBoolean(p), false);
    }

    public static Bundle a(Notification.Builder builder, NotificationCompat.Action action) {
        IconCompat f2 = action.f();
        builder.addAction(f2 != null ? f2.j() : 0, action.j(), action.a());
        Bundle bundle = new Bundle(action.d());
        if (action.g() != null) {
            bundle.putParcelableArray(n.f, a(action.g()));
        }
        if (action.c() != null) {
            bundle.putParcelableArray(f770b, a(action.c()));
        }
        bundle.putBoolean(f771c, action.b());
        return bundle;
    }

    public static int a(Notification notification) {
        int length;
        synchronized (t) {
            Object[] b2 = b(notification);
            length = b2 != null ? b2.length : 0;
        }
        return length;
    }

    public static NotificationCompat.Action a(Notification notification, int i2) {
        SparseArray sparseParcelableArray;
        synchronized (t) {
            try {
                try {
                    Object[] b2 = b(notification);
                    if (b2 != null) {
                        Object obj = b2[i2];
                        Bundle c2 = c(notification);
                        return a(v.getInt(obj), (CharSequence) w.get(obj), (PendingIntent) x.get(obj), (c2 == null || (sparseParcelableArray = c2.getSparseParcelableArray(n.e)) == null) ? null : (Bundle) sparseParcelableArray.get(i2));
                    }
                } catch (IllegalAccessException e2) {
                    Log.e(f769a, "Unable to access notification actions", e2);
                    y = true;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean a() {
        if (y) {
            return false;
        }
        try {
            if (u == null) {
                Class<?> cls = Class.forName("android.app.Notification$Action");
                v = cls.getDeclaredField(f772d);
                w = cls.getDeclaredField("title");
                x = cls.getDeclaredField(f);
                u = Notification.class.getDeclaredField("actions");
                u.setAccessible(true);
            }
        } catch (ClassNotFoundException e2) {
            Log.e(f769a, "Unable to access notification actions", e2);
            y = true;
        } catch (NoSuchFieldException e3) {
            Log.e(f769a, "Unable to access notification actions", e3);
            y = true;
        }
        return !y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle a(NotificationCompat.Action action) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat f2 = action.f();
        bundle2.putInt(f772d, f2 != null ? f2.j() : 0);
        bundle2.putCharSequence("title", action.j());
        bundle2.putParcelable(f, action.a());
        if (action.d() != null) {
            bundle = new Bundle(action.d());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean(f771c, action.b());
        bundle2.putBundle(g, bundle);
        bundle2.putParcelableArray(h, a(action.g()));
        bundle2.putBoolean(p, action.i());
        bundle2.putInt(o, action.h());
        return bundle2;
    }

    private static RemoteInput a(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(n);
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return new RemoteInput(bundle.getString(j), bundle.getCharSequence(k), bundle.getCharSequenceArray(l), bundle.getBoolean(m), 0, bundle.getBundle(g), hashSet);
    }

    private static Bundle a(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString(j, remoteInput.g());
        bundle.putCharSequence(k, remoteInput.f());
        bundle.putCharSequenceArray(l, remoteInput.c());
        bundle.putBoolean(m, remoteInput.a());
        bundle.putBundle(g, remoteInput.e());
        Set<String> b2 = remoteInput.b();
        if (b2 != null && !b2.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(b2.size());
            for (String str : b2) {
                arrayList.add(str);
            }
            bundle.putStringArrayList(n, arrayList);
        }
        return bundle;
    }

    private static RemoteInput[] a(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[bundleArr.length];
        for (int i2 = 0; i2 < bundleArr.length; i2++) {
            remoteInputArr[i2] = a(bundleArr[i2]);
        }
        return remoteInputArr;
    }

    private static Bundle[] a(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i2 = 0; i2 < remoteInputArr.length; i2++) {
            bundleArr[i2] = a(remoteInputArr[i2]);
        }
        return bundleArr;
    }

    private static Bundle[] a(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
            return (Bundle[]) parcelableArray;
        }
        Bundle[] bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
        bundle.putParcelableArray(str, bundleArr);
        return bundleArr;
    }
}
