package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
@RequiresApi(16)
/* renamed from: androidx.core.app.o */
/* loaded from: classes.dex */
public class NotificationCompatJellybean {

    /* renamed from: a */
    public static final String f3152a = "NotificationCompat";

    /* renamed from: b */
    static final String f3153b = "android.support.dataRemoteInputs";

    /* renamed from: c */
    static final String f3154c = "android.support.allowGeneratedReplies";

    /* renamed from: d */
    private static final String f3155d = "icon";

    /* renamed from: e */
    private static final String f3156e = "title";

    /* renamed from: f */
    private static final String f3157f = "actionIntent";

    /* renamed from: g */
    private static final String f3158g = "extras";

    /* renamed from: h */
    private static final String f3159h = "remoteInputs";

    /* renamed from: i */
    private static final String f3160i = "dataOnlyRemoteInputs";

    /* renamed from: j */
    private static final String f3161j = "resultKey";

    /* renamed from: k */
    private static final String f3162k = "label";

    /* renamed from: l */
    private static final String f3163l = "choices";

    /* renamed from: m */
    private static final String f3164m = "allowFreeFormInput";

    /* renamed from: n */
    private static final String f3165n = "allowedDataTypes";

    /* renamed from: o */
    private static final String f3166o = "semanticAction";

    /* renamed from: p */
    private static final String f3167p = "showsUserInterface";

    /* renamed from: r */
    private static Field f3169r;

    /* renamed from: s */
    private static boolean f3170s;

    /* renamed from: u */
    private static Field f3172u;

    /* renamed from: v */
    private static Field f3173v;

    /* renamed from: w */
    private static Field f3174w;

    /* renamed from: x */
    private static Field f3175x;

    /* renamed from: y */
    private static boolean f3176y;

    /* renamed from: q */
    private static final Object f3168q = new Object();

    /* renamed from: t */
    private static final Object f3171t = new Object();

    /* renamed from: a */
    public static SparseArray<Bundle> m36111a(List<Bundle> list) {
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
    public static Bundle m36117a(Notification notification) {
        synchronized (f3168q) {
            if (f3170s) {
                return null;
            }
            try {
                if (f3169r == null) {
                    Field declaredField = Notification.class.getDeclaredField(f3158g);
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e(f3152a, "Notification.extras field is not of type Bundle");
                        f3170s = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f3169r = declaredField;
                }
                Bundle bundle = (Bundle) f3169r.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f3169r.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e(f3152a, "Unable to access notification extras", e);
                f3170s = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e(f3152a, "Unable to access notification extras", e2);
                f3170s = true;
                return null;
            }
        }
    }

    /* renamed from: a */
    public static NotificationCompat.Action m36119a(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        boolean z;
        RemoteInput[] remoteInputArr;
        RemoteInput[] remoteInputArr2;
        if (bundle != null) {
            remoteInputArr2 = m36110a(m36114a(bundle, NotificationCompatExtras.f3151f));
            remoteInputArr = m36110a(m36114a(bundle, f3153b));
            z = bundle.getBoolean(f3154c);
        } else {
            remoteInputArr2 = null;
            remoteInputArr = null;
            z = false;
        }
        return new NotificationCompat.Action(i, charSequence, pendingIntent, bundle, remoteInputArr2, remoteInputArr, z, 0, true);
    }

    /* renamed from: a */
    public static Bundle m36118a(Notification.Builder builder, NotificationCompat.Action action) {
        builder.addAction(action.m36452a(), action.m36451b(), action.m36450c());
        Bundle bundle = new Bundle(action.m36449d());
        if (action.m36447f() != null) {
            bundle.putParcelableArray(NotificationCompatExtras.f3151f, m36109a(action.m36447f()));
        }
        if (action.m36445h() != null) {
            bundle.putParcelableArray(f3153b, m36109a(action.m36445h()));
        }
        bundle.putBoolean(f3154c, action.m36448e());
        return bundle;
    }

    /* renamed from: b */
    public static int m36108b(Notification notification) {
        int length;
        synchronized (f3171t) {
            Object[] c = m36106c(notification);
            length = c != null ? c.length : 0;
        }
        return length;
    }

    /* renamed from: a */
    public static NotificationCompat.Action m36116a(Notification notification, int i) {
        SparseArray sparseParcelableArray;
        synchronized (f3171t) {
            try {
                try {
                    Object[] c = m36106c(notification);
                    if (c != null) {
                        Object obj = c[i];
                        Bundle a = m36117a(notification);
                        return m36119a(f3173v.getInt(obj), (CharSequence) f3174w.get(obj), (PendingIntent) f3175x.get(obj), (a == null || (sparseParcelableArray = a.getSparseParcelableArray(NotificationCompatExtras.f3150e)) == null) ? null : (Bundle) sparseParcelableArray.get(i));
                    }
                } catch (IllegalAccessException e) {
                    Log.e(f3152a, "Unable to access notification actions", e);
                    f3176y = true;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    private static Object[] m36106c(Notification notification) {
        synchronized (f3171t) {
            if (!m36120a()) {
                return null;
            }
            try {
                return (Object[]) f3172u.get(notification);
            } catch (IllegalAccessException e) {
                Log.e(f3152a, "Unable to access notification actions", e);
                f3176y = true;
                return null;
            }
        }
    }

    /* renamed from: a */
    private static boolean m36120a() {
        if (f3176y) {
            return false;
        }
        try {
            if (f3172u == null) {
                Class<?> cls = Class.forName("android.app.Notification$Action");
                f3173v = cls.getDeclaredField(f3155d);
                f3174w = cls.getDeclaredField("title");
                f3175x = cls.getDeclaredField(f3157f);
                f3172u = Notification.class.getDeclaredField("actions");
                f3172u.setAccessible(true);
            }
        } catch (ClassNotFoundException e) {
            Log.e(f3152a, "Unable to access notification actions", e);
            f3176y = true;
        } catch (NoSuchFieldException e2) {
            Log.e(f3152a, "Unable to access notification actions", e2);
            f3176y = true;
        }
        return true ^ f3176y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static NotificationCompat.Action m36115a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f3158g);
        return new NotificationCompat.Action(bundle.getInt(f3155d), bundle.getCharSequence("title"), (PendingIntent) bundle.getParcelable(f3157f), bundle.getBundle(f3158g), m36110a(m36114a(bundle, f3159h)), m36110a(m36114a(bundle, f3160i)), bundle2 != null ? bundle2.getBoolean(f3154c, false) : false, bundle.getInt(f3166o), bundle.getBoolean(f3167p));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bundle m36113a(NotificationCompat.Action action) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f3155d, action.m36452a());
        bundle2.putCharSequence("title", action.m36451b());
        bundle2.putParcelable(f3157f, action.m36450c());
        if (action.m36449d() != null) {
            bundle = new Bundle(action.m36449d());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean(f3154c, action.m36448e());
        bundle2.putBundle(f3158g, bundle);
        bundle2.putParcelableArray(f3159h, m36109a(action.m36447f()));
        bundle2.putBoolean(f3167p, action.m36444i());
        bundle2.putInt(f3166o, action.m36446g());
        return bundle2;
    }

    /* renamed from: b */
    private static RemoteInput m36107b(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f3165n);
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return new RemoteInput(bundle.getString(f3161j), bundle.getCharSequence(f3162k), bundle.getCharSequenceArray(f3163l), bundle.getBoolean(f3164m), bundle.getBundle(f3158g), hashSet);
    }

    /* renamed from: a */
    private static Bundle m36112a(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString(f3161j, remoteInput.m36221a());
        bundle.putCharSequence(f3162k, remoteInput.m36212b());
        bundle.putCharSequenceArray(f3163l, remoteInput.m36210c());
        bundle.putBoolean(f3164m, remoteInput.m36206f());
        bundle.putBundle(f3158g, remoteInput.m36205g());
        Set<String> d = remoteInput.m36208d();
        if (d != null && !d.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(d.size());
            for (String str : d) {
                arrayList.add(str);
            }
            bundle.putStringArrayList(f3165n, arrayList);
        }
        return bundle;
    }

    /* renamed from: a */
    private static RemoteInput[] m36110a(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[bundleArr.length];
        for (int i = 0; i < bundleArr.length; i++) {
            remoteInputArr[i] = m36107b(bundleArr[i]);
        }
        return remoteInputArr;
    }

    /* renamed from: a */
    private static Bundle[] m36109a(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            bundleArr[i] = m36112a(remoteInputArr[i]);
        }
        return bundleArr;
    }

    /* renamed from: a */
    private static Bundle[] m36114a(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
            return (Bundle[]) parcelableArray;
        }
        Bundle[] bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
        bundle.putParcelableArray(str, bundleArr);
        return bundleArr;
    }

    private NotificationCompatJellybean() {
    }
}
