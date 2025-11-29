package androidx.core.content.pm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutManager;
import android.os.Build.VERSION;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;

public class ShortcutManagerCompat {
    @VisibleForTesting
    static final String ACTION_INSTALL_SHORTCUT = "com.android.launcher.action.INSTALL_SHORTCUT";
    public static final String EXTRA_SHORTCUT_ID = "android.intent.extra.shortcut.ID";
    @VisibleForTesting
    static final String INSTALL_SHORTCUT_PERMISSION = "com.android.launcher.permission.INSTALL_SHORTCUT";
    private static volatile ShortcutInfoCompatSaver<?> sShortcutInfoCompatSaver;

    /* renamed from: androidx.core.content.pm.ShortcutManagerCompat$1 */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ IntentSender val$callback;

        AnonymousClass1(IntentSender intentSender) {
            this.val$callback = intentSender;
        }

        public void onReceive(android.content.Context r7, android.content.Intent r8) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r0 = r6.val$callback;	 Catch:{ SendIntentException -> 0x000a }
            r2 = 0;	 Catch:{ SendIntentException -> 0x000a }
            r3 = 0;	 Catch:{ SendIntentException -> 0x000a }
            r4 = 0;	 Catch:{ SendIntentException -> 0x000a }
            r5 = 0;	 Catch:{ SendIntentException -> 0x000a }
            r1 = r7;	 Catch:{ SendIntentException -> 0x000a }
            r0.sendIntent(r1, r2, r3, r4, r5);	 Catch:{ SendIntentException -> 0x000a }
        L_0x000a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutManagerCompat.1.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    private static androidx.core.content.pm.ShortcutInfoCompatSaver<?> getShortcutInfoSaverInstance(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(android.content.Context):androidx.core.content.pm.ShortcutInfoCompatSaver<?>
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = sShortcutInfoCompatSaver;
        if (r0 != 0) goto L_0x003e;
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 23;
        if (r0 < r1) goto L_0x0033;
        r0 = androidx.core.content.pm.ShortcutManagerCompat.class;
        r0 = r0.getClassLoader();
        r1 = "androidx.sharetarget.ShortcutInfoCompatSaverImpl";
        r2 = 0;
        r0 = java.lang.Class.forName(r1, r2, r0);
        r1 = "getInstance";
        r3 = 1;
        r4 = new java.lang.Class[r3];
        r5 = android.content.Context.class;
        r4[r2] = r5;
        r0 = r0.getMethod(r1, r4);
        r1 = 0;
        r3 = new java.lang.Object[r3];
        r3[r2] = r6;
        r6 = r0.invoke(r1, r3);
        r6 = (androidx.core.content.pm.ShortcutInfoCompatSaver) r6;
        sShortcutInfoCompatSaver = r6;
        goto L_0x0033;
        r6 = sShortcutInfoCompatSaver;
        if (r6 != 0) goto L_0x003e;
        r6 = new androidx.core.content.pm.ShortcutInfoCompatSaver$NoopImpl;
        r6.<init>();
        sShortcutInfoCompatSaver = r6;
        r6 = sShortcutInfoCompatSaver;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutManagerCompat.getShortcutInfoSaverInstance(android.content.Context):androidx.core.content.pm.ShortcutInfoCompatSaver<?>");
    }

    private ShortcutManagerCompat() {
    }

    public static boolean isRequestPinShortcutSupported(@NonNull Context context) {
        if (VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRequestPinShortcutSupported();
        }
        String str = INSTALL_SHORTCUT_PERMISSION;
        if (ContextCompat.checkSelfPermission(context, str) != 0) {
            return false;
        }
        for (ResolveInfo resolveInfo : context.getPackageManager().queryBroadcastReceivers(new Intent(ACTION_INSTALL_SHORTCUT), 0)) {
            CharSequence charSequence = resolveInfo.activityInfo.permission;
            if (!TextUtils.isEmpty(charSequence)) {
                if (str.equals(charSequence)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean requestPinShortcut(@NonNull Context context, @NonNull ShortcutInfoCompat shortcutInfoCompat, @Nullable IntentSender intentSender) {
        if (VERSION.SDK_INT >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(shortcutInfoCompat.toShortcutInfo(), intentSender);
        }
        if (!isRequestPinShortcutSupported(context)) {
            return null;
        }
        Intent addToIntent = shortcutInfoCompat.addToIntent(new Intent(ACTION_INSTALL_SHORTCUT));
        if (intentSender == null) {
            context.sendBroadcast(addToIntent);
            return true;
        }
        context.sendOrderedBroadcast(addToIntent, null, new AnonymousClass1(intentSender), null, -1, null, null);
        return true;
    }

    @NonNull
    public static Intent createShortcutResultIntent(@NonNull Context context, @NonNull ShortcutInfoCompat shortcutInfoCompat) {
        context = VERSION.SDK_INT >= 26 ? ((ShortcutManager) context.getSystemService(ShortcutManager.class)).createShortcutResultIntent(shortcutInfoCompat.toShortcutInfo()) : null;
        if (context == null) {
            context = new Intent();
        }
        return shortcutInfoCompat.addToIntent(context);
    }

    public static boolean addDynamicShortcuts(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        if (VERSION.SDK_INT >= 25) {
            List arrayList = new ArrayList();
            for (ShortcutInfoCompat toShortcutInfo : list) {
                arrayList.add(toShortcutInfo.toShortcutInfo());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).addDynamicShortcuts(arrayList)) {
                return null;
            }
        }
        getShortcutInfoSaverInstance(context).addShortcuts(list);
        return true;
    }

    public static int getMaxShortcutCountPerActivity(@NonNull Context context) {
        return VERSION.SDK_INT >= 25 ? ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity() : null;
    }

    @androidx.annotation.NonNull
    public static java.util.List<androidx.core.content.pm.ShortcutInfoCompat> getDynamicShortcuts(@androidx.annotation.NonNull android.content.Context r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 25;
        if (r0 < r1) goto L_0x0039;
    L_0x0006:
        r0 = android.content.pm.ShortcutManager.class;
        r0 = r4.getSystemService(r0);
        r0 = (android.content.pm.ShortcutManager) r0;
        r0 = r0.getDynamicShortcuts();
        r1 = new java.util.ArrayList;
        r2 = r0.size();
        r1.<init>(r2);
        r0 = r0.iterator();
    L_0x001f:
        r2 = r0.hasNext();
        if (r2 == 0) goto L_0x0038;
    L_0x0025:
        r2 = r0.next();
        r2 = (android.content.pm.ShortcutInfo) r2;
        r3 = new androidx.core.content.pm.ShortcutInfoCompat$Builder;
        r3.<init>(r4, r2);
        r2 = r3.build();
        r1.add(r2);
        goto L_0x001f;
    L_0x0038:
        return r1;
    L_0x0039:
        r4 = getShortcutInfoSaverInstance(r4);	 Catch:{ Exception -> 0x0042 }
        r4 = r4.getShortcuts();	 Catch:{ Exception -> 0x0042 }
        return r4;
    L_0x0042:
        r4 = new java.util.ArrayList;
        r4.<init>();
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutManagerCompat.getDynamicShortcuts(android.content.Context):java.util.List<androidx.core.content.pm.ShortcutInfoCompat>");
    }

    public static boolean updateShortcuts(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        if (VERSION.SDK_INT >= 25) {
            List arrayList = new ArrayList();
            for (ShortcutInfoCompat toShortcutInfo : list) {
                arrayList.add(toShortcutInfo.toShortcutInfo());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).updateShortcuts(arrayList)) {
                return null;
            }
        }
        getShortcutInfoSaverInstance(context).addShortcuts(list);
        return true;
    }

    public static void removeDynamicShortcuts(@NonNull Context context, @NonNull List<String> list) {
        if (VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(list);
        }
        getShortcutInfoSaverInstance(context).removeShortcuts(list);
    }

    public static void removeAllDynamicShortcuts(@NonNull Context context) {
        if (VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeAllDynamicShortcuts();
        }
        getShortcutInfoSaverInstance(context).removeAllShortcuts();
    }
}
