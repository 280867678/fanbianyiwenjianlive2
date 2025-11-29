package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;

public final class NavUtils {
    public static final String PARENT_ACTIVITY = "android.support.PARENT_ACTIVITY";
    private static final String TAG = "NavUtils";

    public static boolean shouldUpRecreateTask(@NonNull Activity activity, @NonNull Intent intent) {
        if (VERSION.SDK_INT >= 16) {
            return activity.shouldUpRecreateTask(intent);
        }
        activity = activity.getIntent().getAction();
        activity = (activity == null || activity.equals("android.intent.action.MAIN") != null) ? null : true;
        return activity;
    }

    public static void navigateUpFromSameTask(@NonNull Activity activity) {
        Intent parentActivityIntent = getParentActivityIntent(activity);
        if (parentActivityIntent != null) {
            navigateUpTo(activity, parentActivityIntent);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Activity ");
        stringBuilder.append(activity.getClass().getSimpleName());
        stringBuilder.append(" does not have a parent activity name specified. (Did you forget to add the android.support.PARENT_ACTIVITY <meta-data>  element in your manifest?)");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static void navigateUpTo(@NonNull Activity activity, @NonNull Intent intent) {
        if (VERSION.SDK_INT >= 16) {
            activity.navigateUpTo(intent);
            return;
        }
        intent.addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        activity.startActivity(intent);
        activity.finish();
    }

    @androidx.annotation.Nullable
    public static android.content.Intent getParentActivityIntent(@androidx.annotation.NonNull android.app.Activity r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 16;
        if (r0 < r1) goto L_0x000d;
    L_0x0006:
        r0 = r3.getParentActivityIntent();
        if (r0 == 0) goto L_0x000d;
    L_0x000c:
        return r0;
    L_0x000d:
        r0 = getParentActivityName(r3);
        r1 = 0;
        if (r0 != 0) goto L_0x0015;
    L_0x0014:
        return r1;
    L_0x0015:
        r2 = new android.content.ComponentName;
        r2.<init>(r3, r0);
        r3 = getParentActivityName(r3, r2);	 Catch:{ NameNotFoundException -> 0x002f }
        if (r3 != 0) goto L_0x0025;	 Catch:{ NameNotFoundException -> 0x002f }
    L_0x0020:
        r3 = android.content.Intent.makeMainActivity(r2);	 Catch:{ NameNotFoundException -> 0x002f }
        goto L_0x002e;	 Catch:{ NameNotFoundException -> 0x002f }
    L_0x0025:
        r3 = new android.content.Intent;	 Catch:{ NameNotFoundException -> 0x002f }
        r3.<init>();	 Catch:{ NameNotFoundException -> 0x002f }
        r3 = r3.setComponent(r2);	 Catch:{ NameNotFoundException -> 0x002f }
    L_0x002e:
        return r3;
    L_0x002f:
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r2 = "getParentActivityIntent: bad parentActivityName '";
        r3.append(r2);
        r3.append(r0);
        r0 = "' in manifest";
        r3.append(r0);
        r3 = r3.toString();
        r0 = "NavUtils";
        android.util.Log.e(r0, r3);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.NavUtils.getParentActivityIntent(android.app.Activity):android.content.Intent");
    }

    @Nullable
    public static Intent getParentActivityIntent(@NonNull Context context, @NonNull Class<?> cls) throws NameNotFoundException {
        cls = getParentActivityName(context, new ComponentName(context, cls));
        if (cls == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(context, cls);
        if (getParentActivityName(context, componentName) == null) {
            context = Intent.makeMainActivity(componentName);
        } else {
            context = new Intent().setComponent(componentName);
        }
        return context;
    }

    @Nullable
    public static Intent getParentActivityIntent(@NonNull Context context, @NonNull ComponentName componentName) throws NameNotFoundException {
        String parentActivityName = getParentActivityName(context, componentName);
        if (parentActivityName == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), parentActivityName);
        if (getParentActivityName(context, componentName2) == null) {
            context = Intent.makeMainActivity(componentName2);
        } else {
            context = new Intent().setComponent(componentName2);
        }
        return context;
    }

    @Nullable
    public static String getParentActivityName(@NonNull Activity activity) {
        try {
            return getParentActivityName(activity, activity.getComponentName());
        } catch (Activity activity2) {
            throw new IllegalArgumentException(activity2);
        }
    }

    @Nullable
    public static String getParentActivityName(@NonNull Context context, @NonNull ComponentName componentName) throws NameNotFoundException {
        PackageManager packageManager = context.getPackageManager();
        int i = VERSION.SDK_INT;
        i = 640;
        int i2 = VERSION.SDK_INT;
        if (i2 >= 29) {
            i = 269222528;
        } else if (i2 >= 24) {
            i = 787072;
        }
        componentName = packageManager.getActivityInfo(componentName, i);
        if (VERSION.SDK_INT >= 16) {
            String str = componentName.parentActivityName;
            if (str != null) {
                return str;
            }
        }
        if (componentName.metaData == null) {
            return null;
        }
        componentName = componentName.metaData.getString(PARENT_ACTIVITY);
        if (componentName == null) {
            return null;
        }
        if (componentName.charAt(0) == '.') {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(context.getPackageName());
            stringBuilder.append(componentName);
            componentName = stringBuilder.toString();
        }
        return componentName;
    }

    private NavUtils() {
    }
}
