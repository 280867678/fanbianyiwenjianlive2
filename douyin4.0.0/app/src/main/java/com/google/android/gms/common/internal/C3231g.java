package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.SimpleArrayMap;
import com.google.android.gms.base.C2903R;
import com.google.android.gms.common.C2907R;
import com.google.android.gms.common.C3139f;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.C3325l;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.internal.g */
/* loaded from: classes.dex */
public final class C3231g {
    @GuardedBy("sCache")

    /* renamed from: a */
    private static final SimpleArrayMap<String, String> f21582a = new SimpleArrayMap<>();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Nullable
    /* renamed from: a */
    public static String m21490a(Context context, int i) {
        Resources resources = context.getResources();
        if (i != 20) {
            switch (i) {
                case 1:
                    return resources.getString(C2903R.string.common_google_play_services_install_title);
                case 2:
                    return resources.getString(C2903R.string.common_google_play_services_update_title);
                case 3:
                    return resources.getString(C2903R.string.common_google_play_services_enable_title);
                case 4:
                case 6:
                    break;
                case 5:
                    Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                    return m21489a(context, "common_google_play_services_invalid_account_title");
                case 7:
                    Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                    return m21489a(context, "common_google_play_services_network_error_title");
                case 8:
                    Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                    return null;
                case 9:
                    Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                    return null;
                case 10:
                    Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                    return null;
                case 11:
                    Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                    return null;
                default:
                    switch (i) {
                        case 16:
                            Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                            return null;
                        case 17:
                            Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                            return m21489a(context, "common_google_play_services_sign_in_failed_title");
                        case 18:
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(33);
                            sb.append("Unexpected error code ");
                            sb.append(i);
                            Log.e("GoogleApiAvailability", sb.toString());
                            return null;
                    }
            }
            return null;
        }
        Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
        return m21489a(context, "common_google_play_services_restricted_profile_title");
    }

    @NonNull
    /* renamed from: b */
    public static String m21486b(Context context, int i) {
        String str;
        if (i == 6) {
            str = m21489a(context, "common_google_play_services_resolution_required_title");
        } else {
            str = m21490a(context, i);
        }
        return str == null ? context.getResources().getString(C2903R.string.common_google_play_services_notification_ticker) : str;
    }

    @NonNull
    /* renamed from: c */
    public static String m21485c(Context context, int i) {
        Resources resources = context.getResources();
        String a = m21491a(context);
        if (i == 5) {
            return m21488a(context, "common_google_play_services_invalid_account_text", a);
        }
        if (i == 7) {
            return m21488a(context, "common_google_play_services_network_error_text", a);
        }
        if (i == 9) {
            return resources.getString(C2903R.string.common_google_play_services_unsupported_text, a);
        }
        if (i == 20) {
            return m21488a(context, "common_google_play_services_restricted_profile_text", a);
        }
        switch (i) {
            case 1:
                return resources.getString(C2903R.string.common_google_play_services_install_text, a);
            case 2:
                return C3325l.m21023b(context) ? resources.getString(C2903R.string.common_google_play_services_wear_update_text) : resources.getString(C2903R.string.common_google_play_services_update_text, a);
            case 3:
                return resources.getString(C2903R.string.common_google_play_services_enable_text, a);
            default:
                switch (i) {
                    case 16:
                        return m21488a(context, "common_google_play_services_api_unavailable_text", a);
                    case 17:
                        return m21488a(context, "common_google_play_services_sign_in_failed_text", a);
                    case 18:
                        return resources.getString(C2903R.string.common_google_play_services_updating_text, a);
                    default:
                        return resources.getString(C2907R.string.common_google_play_services_unknown_issue, a);
                }
        }
    }

    @NonNull
    /* renamed from: d */
    public static String m21484d(Context context, int i) {
        if (i == 6) {
            return m21488a(context, "common_google_play_services_resolution_required_text", m21491a(context));
        }
        return m21485c(context, i);
    }

    @NonNull
    /* renamed from: e */
    public static String m21483e(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(C2903R.string.common_google_play_services_install_button);
            case 2:
                return resources.getString(C2903R.string.common_google_play_services_update_button);
            case 3:
                return resources.getString(C2903R.string.common_google_play_services_enable_button);
            default:
                return resources.getString(17039370);
        }
    }

    /* renamed from: a */
    public static String m21491a(Context context) {
        String packageName = context.getPackageName();
        try {
            return C3138c.m21757a(context).m21759b(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* renamed from: a */
    private static String m21488a(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String a = m21489a(context, str);
        if (a == null) {
            a = resources.getString(C2907R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, a, str2);
    }

    @Nullable
    /* renamed from: a */
    private static String m21489a(Context context, String str) {
        synchronized (f21582a) {
            String str2 = f21582a.get(str);
            if (str2 != null) {
                return str2;
            }
            Resources b = C3139f.m21744b(context);
            if (b == null) {
                return null;
            }
            int identifier = b.getIdentifier(str, "string", "com.google.android.gms");
            if (identifier == 0) {
                String valueOf = String.valueOf(str);
                Log.w("GoogleApiAvailability", valueOf.length() != 0 ? "Missing resource: ".concat(valueOf) : new String("Missing resource: "));
                return null;
            }
            String string = b.getString(identifier);
            if (TextUtils.isEmpty(string)) {
                String valueOf2 = String.valueOf(str);
                Log.w("GoogleApiAvailability", valueOf2.length() != 0 ? "Got empty resource: ".concat(valueOf2) : new String("Got empty resource: "));
                return null;
            }
            f21582a.put(str, string);
            return string;
        }
    }

    /* renamed from: b */
    public static String m21487b(Context context) {
        return context.getResources().getString(C2903R.string.common_google_play_services_notification_channel_name);
    }

    private C3231g() {
    }
}
