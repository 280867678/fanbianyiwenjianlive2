package androidx.core.content.p025pm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.p025pm.ShortcutInfoCompat;
import androidx.core.content.p025pm.ShortcutInfoCompatSaver;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.core.content.pm.e */
/* loaded from: classes.dex */
public class ShortcutManagerCompat {
    @VisibleForTesting

    /* renamed from: a */
    static final String f4681a = "com.android.launcher.action.INSTALL_SHORTCUT";
    @VisibleForTesting

    /* renamed from: b */
    static final String f4682b = "com.android.launcher.permission.INSTALL_SHORTCUT";

    /* renamed from: c */
    public static final String f4683c = "android.intent.extra.shortcut.ID";

    /* renamed from: d */
    private static volatile ShortcutInfoCompatSaver<?> f4684d;

    private ShortcutManagerCompat() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m39669a(@androidx.annotation.NonNull android.content.Context r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L_0x0013
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r3 = r3.getSystemService(r0)
            android.content.pm.ShortcutManager r3 = (android.content.pm.ShortcutManager) r3
            boolean r3 = r3.isRequestPinShortcutSupported()
            return r3
        L_0x0013:
            java.lang.String r0 = "com.android.launcher.permission.INSTALL_SHORTCUT"
            int r0 = androidx.core.content.ContextCompat.m39726b(r3, r0)
            r1 = 0
            if (r0 == 0) goto L_0x001d
            return r1
        L_0x001d:
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "com.android.launcher.action.INSTALL_SHORTCUT"
            r0.<init>(r2)
            java.util.List r3 = r3.queryBroadcastReceivers(r0, r1)
            java.util.Iterator r3 = r3.iterator()
        L_0x0030:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x0050
            java.lang.Object r0 = r3.next()
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            java.lang.String r0 = r0.permission
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x004e
            java.lang.String r2 = "com.android.launcher.permission.INSTALL_SHORTCUT"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0030
        L_0x004e:
            r3 = 1
            return r3
        L_0x0050:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.p025pm.ShortcutManagerCompat.m39669a(android.content.Context):boolean");
    }

    /* renamed from: a */
    public static boolean m39667a(@NonNull Context context, @NonNull ShortcutInfoCompat cVar, @Nullable final IntentSender intentSender) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(cVar.m39706a(), intentSender);
        }
        if (!m39669a(context)) {
            return false;
        }
        Intent a = cVar.m39705a(new Intent(f4681a));
        if (intentSender == null) {
            context.sendBroadcast(a);
            return true;
        }
        context.sendOrderedBroadcast(a, null, new BroadcastReceiver() { // from class: androidx.core.content.pm.e.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                try {
                    intentSender.sendIntent(context2, 0, null, null, null);
                } catch (IntentSender.SendIntentException unused) {
                }
            }
        }, null, -1, null, null);
        return true;
    }

    @NonNull
    /* renamed from: a */
    public static Intent m39668a(@NonNull Context context, @NonNull ShortcutInfoCompat cVar) {
        Intent createShortcutResultIntent = Build.VERSION.SDK_INT >= 26 ? ((ShortcutManager) context.getSystemService(ShortcutManager.class)).createShortcutResultIntent(cVar.m39706a()) : null;
        if (createShortcutResultIntent == null) {
            createShortcutResultIntent = new Intent();
        }
        return cVar.m39705a(createShortcutResultIntent);
    }

    /* renamed from: a */
    public static boolean m39666a(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList();
            for (ShortcutInfoCompat cVar : list) {
                arrayList.add(cVar.m39706a());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).addDynamicShortcuts(arrayList)) {
                return false;
            }
        }
        m39660e(context).mo39674a(list);
        return true;
    }

    /* renamed from: b */
    public static int m39665b(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
        }
        return 0;
    }

    @NonNull
    /* renamed from: c */
    public static List<ShortcutInfoCompat> m39663c(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            List<ShortcutInfo> dynamicShortcuts = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getDynamicShortcuts();
            ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
            for (ShortcutInfo shortcutInfo : dynamicShortcuts) {
                arrayList.add(new ShortcutInfoCompat.C0512a(context, shortcutInfo).m39678c());
            }
            return arrayList;
        }
        try {
            return m39660e(context).m39676b();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    /* renamed from: b */
    public static boolean m39664b(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList();
            for (ShortcutInfoCompat cVar : list) {
                arrayList.add(cVar.m39706a());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).updateShortcuts(arrayList)) {
                return false;
            }
        }
        m39660e(context).mo39674a(list);
        return true;
    }

    /* renamed from: c */
    public static void m39662c(@NonNull Context context, @NonNull List<String> list) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(list);
        }
        m39660e(context).mo39673b(list);
    }

    /* renamed from: d */
    public static void m39661d(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeAllDynamicShortcuts();
        }
        m39660e(context).mo39675a();
    }

    /* renamed from: e */
    private static ShortcutInfoCompatSaver<?> m39660e(Context context) {
        if (f4684d == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    f4684d = (ShortcutInfoCompatSaver) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, ShortcutManagerCompat.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
                } catch (Exception unused) {
                }
            }
            if (f4684d == null) {
                f4684d = new ShortcutInfoCompatSaver.C0513a();
            }
        }
        return f4684d;
    }
}
