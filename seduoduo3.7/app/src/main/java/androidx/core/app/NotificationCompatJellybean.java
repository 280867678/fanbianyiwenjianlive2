package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;

import androidx.core.graphics.drawable.IconCompat;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class NotificationCompatJellybean {

    /* renamed from: b */
    public static Field f3142b;

    /* renamed from: c */
    public static boolean f3143c;

    /* renamed from: a */
    public static final Object f3141a = new Object();

    /* renamed from: d */
    public static final Object f3144d = new Object();

    /* renamed from: a */
    public static SparseArray<Bundle> m40206a(List<Bundle> list) {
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
    public static Bundle m40209a(Notification notification) {
        synchronized (f3141a) {
            if (f3143c) {
                return null;
            }
            try {
                if (f3142b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e(NotificationCompat.TAG, "Notification.extras field is not of type Bundle");
                        f3143c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f3142b = declaredField;
                }
                Bundle bundle = (Bundle) f3142b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f3142b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e(NotificationCompat.TAG, "Unable to access notification extras", e);
                f3143c = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e(NotificationCompat.TAG, "Unable to access notification extras", e2);
                f3143c = true;
                return null;
            }
        }
    }

    /* renamed from: a */
    public static Bundle m40210a(Notification.Builder builder, NotificationCompat.Action action) {
        IconCompat f = action.m40287f();
        builder.addAction(f != null ? f.m39941c() : 0, action.m40283j(), action.m40292a());
        Bundle bundle = new Bundle(action.m40289d());
        if (action.m40286g() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", m40205a(action.m40286g()));
        }
        if (action.m40290c() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", m40205a(action.m40290c()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", action.m40291b());
        return bundle;
    }

    /* renamed from: a */
    public static Bundle m40208a(NotificationCompat.Action action) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat f = action.m40287f();
        bundle2.putInt(VUserManagerService.ATTR_ICON_PATH, f != null ? f.m39941c() : 0);
        bundle2.putCharSequence(NiDongDeListActivity.TITLE, action.m40283j());
        bundle2.putParcelable("actionIntent", action.m40292a());
        if (action.m40289d() != null) {
            bundle = new Bundle(action.m40289d());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", action.m40291b());
        bundle2.putBundle("extras", bundle);
        bundle2.putParcelableArray("remoteInputs", m40205a(action.m40286g()));
        bundle2.putBoolean("showsUserInterface", action.m40284i());
        bundle2.putInt("semanticAction", action.m40285h());
        return bundle2;
    }

    /* renamed from: a */
    public static Bundle m40207a(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", remoteInput.m40166g());
        bundle.putCharSequence("label", remoteInput.m40167f());
        bundle.putCharSequenceArray("choices", remoteInput.m40170c());
        bundle.putBoolean("allowFreeFormInput", remoteInput.m40174a());
        bundle.putBundle("extras", remoteInput.m40168e());
        Set<String> b = remoteInput.m40171b();
        if (b != null && !b.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(b.size());
            for (String str : b) {
                arrayList.add(str);
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* renamed from: a */
    public static Bundle[] m40205a(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            bundleArr[i] = m40207a(remoteInputArr[i]);
        }
        return bundleArr;
    }
}
