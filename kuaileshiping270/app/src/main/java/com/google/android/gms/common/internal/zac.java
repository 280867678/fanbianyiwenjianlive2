package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import androidx.core.p003os.ConfigurationCompat;
import com.google.android.gms.base.C2146R;
import com.google.android.gms.common.C2150R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zac {
    @GuardedBy("sCache")
    public static final SimpleArrayMap<String, String> zaa = new SimpleArrayMap<>();
    @Nullable
    @GuardedBy("sCache")
    public static Locale zab;

    @Nullable
    public static String zaa(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(C2146R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(C2146R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(C2146R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                return zai(context, "common_google_play_services_invalid_account_title");
            case 7:
                return zai(context, "common_google_play_services_network_error_title");
            case 8:
            case 9:
            case 10:
            case 11:
            case 16:
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unexpected error code ");
                sb.append(i);
                sb.toString();
                return null;
            case 17:
                return zai(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                return zai(context, "common_google_play_services_restricted_profile_title");
        }
    }

    @NonNull
    public static String zab(Context context, int i) {
        String str;
        if (i == 6) {
            str = zai(context, "common_google_play_services_resolution_required_title");
        } else {
            str = zaa(context, i);
        }
        return str == null ? context.getResources().getString(C2146R.string.common_google_play_services_notification_ticker) : str;
    }

    @NonNull
    public static String zac(Context context, int i) {
        Resources resources = context.getResources();
        String zaf = zaf(context);
        if (i == 1) {
            return resources.getString(C2146R.string.common_google_play_services_install_text, zaf);
        }
        if (i == 2) {
            return DeviceProperties.isWearableWithoutPlayStore(context) ? resources.getString(C2146R.string.common_google_play_services_wear_update_text) : resources.getString(C2146R.string.common_google_play_services_update_text, zaf);
        }
        if (i == 3) {
            return resources.getString(C2146R.string.common_google_play_services_enable_text, zaf);
        }
        if (i == 5) {
            return zah(context, "common_google_play_services_invalid_account_text", zaf);
        }
        if (i == 7) {
            return zah(context, "common_google_play_services_network_error_text", zaf);
        }
        if (i == 9) {
            return resources.getString(C2146R.string.common_google_play_services_unsupported_text, zaf);
        }
        if (i == 20) {
            return zah(context, "common_google_play_services_restricted_profile_text", zaf);
        }
        switch (i) {
            case 16:
                return zah(context, "common_google_play_services_api_unavailable_text", zaf);
            case 17:
                return zah(context, "common_google_play_services_sign_in_failed_text", zaf);
            case 18:
                return resources.getString(C2146R.string.common_google_play_services_updating_text, zaf);
            default:
                return resources.getString(C2150R.string.common_google_play_services_unknown_issue, zaf);
        }
    }

    @NonNull
    public static String zad(Context context, int i) {
        if (i == 6 || i == 19) {
            return zah(context, "common_google_play_services_resolution_required_text", zaf(context));
        }
        return zac(context, i);
    }

    @NonNull
    public static String zae(Context context, int i) {
        Resources resources = context.getResources();
        if (i == 1) {
            return resources.getString(C2146R.string.common_google_play_services_install_button);
        }
        if (i == 2) {
            return resources.getString(C2146R.string.common_google_play_services_update_button);
        }
        if (i != 3) {
            return resources.getString(17039370);
        }
        return resources.getString(C2146R.string.common_google_play_services_enable_button);
    }

    public static String zaf(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.packageManager(context).getApplicationLabel(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String zag(Context context) {
        return context.getResources().getString(C2146R.string.common_google_play_services_notification_channel_name);
    }

    public static String zah(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String zai = zai(context, str);
        if (zai == null) {
            zai = resources.getString(C2150R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, zai, str2);
    }

    @Nullable
    public static String zai(Context context, String str) {
        synchronized (zaa) {
            Locale locale = ConfigurationCompat.getLocales(context.getResources().getConfiguration()).get(0);
            if (!locale.equals(zab)) {
                zaa.clear();
                zab = locale;
            }
            String str2 = zaa.get(str);
            if (str2 != null) {
                return str2;
            }
            Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
            if (remoteResource == null) {
                return null;
            }
            int identifier = remoteResource.getIdentifier(str, "string", "com.google.android.gms");
            if (identifier == 0) {
                if (str.length() != 0) {
                    "Missing resource: ".concat(str);
                } else {
                    new String("Missing resource: ");
                }
                return null;
            }
            String string = remoteResource.getString(identifier);
            if (TextUtils.isEmpty(string)) {
                if (str.length() != 0) {
                    "Got empty resource: ".concat(str);
                } else {
                    new String("Got empty resource: ");
                }
                return null;
            }
            zaa.put(str, string);
            return string;
        }
    }
}
