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
@RequiresApi(16)
/* renamed from: androidx.core.app.o */
/* loaded from: classes.dex */
public class NotificationCompatJellybean {

    /* renamed from: a */
    public static final String f4509a = "NotificationCompat";

    /* renamed from: b */
    static final String f4510b = "android.support.dataRemoteInputs";

    /* renamed from: c */
    static final String f4511c = "android.support.allowGeneratedReplies";

    /* renamed from: d */
    private static final String f4512d = "icon";

    /* renamed from: e */
    private static final String f4513e = "title";

    /* renamed from: f */
    private static final String f4514f = "actionIntent";

    /* renamed from: g */
    private static final String f4515g = "extras";

    /* renamed from: h */
    private static final String f4516h = "remoteInputs";

    /* renamed from: i */
    private static final String f4517i = "dataOnlyRemoteInputs";

    /* renamed from: j */
    private static final String f4518j = "resultKey";

    /* renamed from: k */
    private static final String f4519k = "label";

    /* renamed from: l */
    private static final String f4520l = "choices";

    /* renamed from: m */
    private static final String f4521m = "allowFreeFormInput";

    /* renamed from: n */
    private static final String f4522n = "allowedDataTypes";

    /* renamed from: o */
    private static final String f4523o = "semanticAction";

    /* renamed from: p */
    private static final String f4524p = "showsUserInterface";

    /* renamed from: r */
    private static Field f4526r;

    /* renamed from: s */
    private static boolean f4527s;

    /* renamed from: u */
    private static Field f4529u;

    /* renamed from: v */
    private static Field f4530v;

    /* renamed from: w */
    private static Field f4531w;

    /* renamed from: x */
    private static Field f4532x;

    /* renamed from: y */
    private static boolean f4533y;

    /* renamed from: q */
    private static final Object f4525q = new Object();

    /* renamed from: t */
    private static final Object f4528t = new Object();

    /* renamed from: a */
    public static SparseArray<Bundle> m39912a(List<Bundle> list) {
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
    public static Bundle m39918a(Notification notification) {
        synchronized (f4525q) {
            if (f4527s) {
                return null;
            }
            try {
                if (f4526r == null) {
                    Field declaredField = Notification.class.getDeclaredField(f4515g);
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e(f4509a, "Notification.extras field is not of type Bundle");
                        f4527s = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f4526r = declaredField;
                }
                Bundle bundle = (Bundle) f4526r.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f4526r.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e(f4509a, "Unable to access notification extras", e);
                f4527s = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e(f4509a, "Unable to access notification extras", e2);
                f4527s = true;
                return null;
            }
        }
    }

    /* renamed from: a */
    public static NotificationCompat.Action m39920a(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        boolean z;
        RemoteInput[] remoteInputArr;
        RemoteInput[] remoteInputArr2;
        if (bundle != null) {
            remoteInputArr2 = m39911a(m39915a(bundle, NotificationCompatExtras.f4508f));
            remoteInputArr = m39911a(m39915a(bundle, f4510b));
            z = bundle.getBoolean(f4511c);
        } else {
            remoteInputArr2 = null;
            remoteInputArr = null;
            z = false;
        }
        return new NotificationCompat.Action(i, charSequence, pendingIntent, bundle, remoteInputArr2, remoteInputArr, z, 0, true, false);
    }

    /* renamed from: a */
    public static Bundle m39919a(Notification.Builder builder, NotificationCompat.Action action) {
        IconCompat b = action.m40284b();
        builder.addAction(b != null ? b.m39503c() : 0, action.m40283c(), action.m40282d());
        Bundle bundle = new Bundle(action.m40281e());
        if (action.m40279g() != null) {
            bundle.putParcelableArray(NotificationCompatExtras.f4508f, m39910a(action.m40279g()));
        }
        if (action.m40276j() != null) {
            bundle.putParcelableArray(f4510b, m39910a(action.m40276j()));
        }
        bundle.putBoolean(f4511c, action.m40280f());
        return bundle;
    }

    /* renamed from: b */
    public static int m39909b(Notification notification) {
        int length;
        synchronized (f4528t) {
            Object[] c = m39907c(notification);
            length = c != null ? c.length : 0;
        }
        return length;
    }

    /* renamed from: a */
    public static NotificationCompat.Action m39917a(Notification notification, int i) {
        SparseArray sparseParcelableArray;
        synchronized (f4528t) {
            try {
                try {
                    Object[] c = m39907c(notification);
                    if (c != null) {
                        Object obj = c[i];
                        Bundle a = m39918a(notification);
                        return m39920a(f4530v.getInt(obj), (CharSequence) f4531w.get(obj), (PendingIntent) f4532x.get(obj), (a == null || (sparseParcelableArray = a.getSparseParcelableArray(NotificationCompatExtras.f4507e)) == null) ? null : (Bundle) sparseParcelableArray.get(i));
                    }
                } catch (IllegalAccessException e) {
                    Log.e(f4509a, "Unable to access notification actions", e);
                    f4533y = true;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    private static Object[] m39907c(Notification notification) {
        synchronized (f4528t) {
            if (!m39921a()) {
                return null;
            }
            try {
                return (Object[]) f4529u.get(notification);
            } catch (IllegalAccessException e) {
                Log.e(f4509a, "Unable to access notification actions", e);
                f4533y = true;
                return null;
            }
        }
    }

    /* renamed from: a */
    private static boolean m39921a() {
        if (f4533y) {
            return false;
        }
        try {
            if (f4529u == null) {
                Class<?> cls = Class.forName("android.app.Notification$Action");
                f4530v = cls.getDeclaredField(f4512d);
                f4531w = cls.getDeclaredField("title");
                f4532x = cls.getDeclaredField(f4514f);
                f4529u = Notification.class.getDeclaredField("actions");
                f4529u.setAccessible(true);
            }
        } catch (ClassNotFoundException e) {
            Log.e(f4509a, "Unable to access notification actions", e);
            f4533y = true;
        } catch (NoSuchFieldException e2) {
            Log.e(f4509a, "Unable to access notification actions", e2);
            f4533y = true;
        }
        return true ^ f4533y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static NotificationCompat.Action m39916a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f4515g);
        return new NotificationCompat.Action(bundle.getInt(f4512d), bundle.getCharSequence("title"), (PendingIntent) bundle.getParcelable(f4514f), bundle.getBundle(f4515g), m39911a(m39915a(bundle, f4516h)), m39911a(m39915a(bundle, f4517i)), bundle2 != null ? bundle2.getBoolean(f4511c, false) : false, bundle.getInt(f4523o), bundle.getBoolean(f4524p), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bundle m39914a(NotificationCompat.Action action) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat b = action.m40284b();
        bundle2.putInt(f4512d, b != null ? b.m39503c() : 0);
        bundle2.putCharSequence("title", action.m40283c());
        bundle2.putParcelable(f4514f, action.m40282d());
        if (action.m40281e() != null) {
            bundle = new Bundle(action.m40281e());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean(f4511c, action.m40280f());
        bundle2.putBundle(f4515g, bundle);
        bundle2.putParcelableArray(f4516h, m39910a(action.m40279g()));
        bundle2.putBoolean(f4524p, action.m40275k());
        bundle2.putInt(f4523o, action.m40278h());
        return bundle2;
    }

    /* renamed from: b */
    private static RemoteInput m39908b(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f4522n);
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return new RemoteInput(bundle.getString(f4518j), bundle.getCharSequence(f4519k), bundle.getCharSequenceArray(f4520l), bundle.getBoolean(f4521m), 0, bundle.getBundle(f4515g), hashSet);
    }

    /* renamed from: a */
    private static Bundle m39913a(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString(f4518j, remoteInput.m40024a());
        bundle.putCharSequence(f4519k, remoteInput.m40015b());
        bundle.putCharSequenceArray(f4520l, remoteInput.m40013c());
        bundle.putBoolean(f4521m, remoteInput.m40009f());
        bundle.putBundle(f4515g, remoteInput.m40007h());
        Set<String> d = remoteInput.m40011d();
        if (d != null && !d.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(d.size());
            for (String str : d) {
                arrayList.add(str);
            }
            bundle.putStringArrayList(f4522n, arrayList);
        }
        return bundle;
    }

    /* renamed from: a */
    private static RemoteInput[] m39911a(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[bundleArr.length];
        for (int i = 0; i < bundleArr.length; i++) {
            remoteInputArr[i] = m39908b(bundleArr[i]);
        }
        return remoteInputArr;
    }

    /* renamed from: a */
    private static Bundle[] m39910a(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            bundleArr[i] = m39913a(remoteInputArr[i]);
        }
        return bundleArr;
    }

    /* renamed from: a */
    private static Bundle[] m39915a(Bundle bundle, String str) {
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
