package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p013b.SimpleArrayMap;
import com.google.android.gms.base.C2540R;
import com.google.android.gms.common.C2544R;
import com.google.android.gms.common.C2776f;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.C2962l;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.internal.g */
/* loaded from: classes.dex */
public final class C2868g {
    @GuardedBy("sCache")

    /* renamed from: a */
    private static final SimpleArrayMap<String, String> f19556a = new SimpleArrayMap<>();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Nullable
    /* renamed from: a */
    public static String m18905a(Context context, int i) {
        Resources resources = context.getResources();
        if (i != 20) {
            switch (i) {
                case 1:
                    return resources.getString(C2540R.string.common_google_play_services_install_title);
                case 2:
                    return resources.getString(C2540R.string.common_google_play_services_update_title);
                case 3:
                    return resources.getString(C2540R.string.common_google_play_services_enable_title);
                case 4:
                case 6:
                    break;
                case 5:
                    Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                    return m18904a(context, "common_google_play_services_invalid_account_title");
                case 7:
                    Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                    return m18904a(context, "common_google_play_services_network_error_title");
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
                            return m18904a(context, "common_google_play_services_sign_in_failed_title");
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
        return m18904a(context, "common_google_play_services_restricted_profile_title");
    }

    @NonNull
    /* renamed from: b */
    public static String m18901b(Context context, int i) {
        String str;
        if (i == 6) {
            str = m18904a(context, "common_google_play_services_resolution_required_title");
        } else {
            str = m18905a(context, i);
        }
        return str == null ? context.getResources().getString(C2540R.string.common_google_play_services_notification_ticker) : str;
    }

    @NonNull
    /* renamed from: c */
    public static String m18900c(Context context, int i) {
        Resources resources = context.getResources();
        String a = m18906a(context);
        if (i == 5) {
            return m18903a(context, "common_google_play_services_invalid_account_text", a);
        }
        if (i == 7) {
            return m18903a(context, "common_google_play_services_network_error_text", a);
        }
        if (i == 9) {
            return resources.getString(C2540R.string.common_google_play_services_unsupported_text, a);
        }
        if (i == 20) {
            return m18903a(context, "common_google_play_services_restricted_profile_text", a);
        }
        switch (i) {
            case 1:
                return resources.getString(C2540R.string.common_google_play_services_install_text, a);
            case 2:
                return C2962l.m18438b(context) ? resources.getString(C2540R.string.common_google_play_services_wear_update_text) : resources.getString(C2540R.string.common_google_play_services_update_text, a);
            case 3:
                return resources.getString(C2540R.string.common_google_play_services_enable_text, a);
            default:
                switch (i) {
                    case 16:
                        return m18903a(context, "common_google_play_services_api_unavailable_text", a);
                    case 17:
                        return m18903a(context, "common_google_play_services_sign_in_failed_text", a);
                    case 18:
                        return resources.getString(C2540R.string.common_google_play_services_updating_text, a);
                    default:
                        return resources.getString(C2544R.string.common_google_play_services_unknown_issue, a);
                }
        }
    }

    @NonNull
    /* renamed from: d */
    public static String m18899d(Context context, int i) {
        if (i == 6) {
            return m18903a(context, "common_google_play_services_resolution_required_text", m18906a(context));
        }
        return m18900c(context, i);
    }

    @NonNull
    /* renamed from: e */
    public static String m18898e(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(C2540R.string.common_google_play_services_install_button);
            case 2:
                return resources.getString(C2540R.string.common_google_play_services_update_button);
            case 3:
                return resources.getString(C2540R.string.common_google_play_services_enable_button);
            default:
                return resources.getString(17039370);
        }
    }

    /* renamed from: a */
    public static String m18906a(Context context) {
        String packageName = context.getPackageName();
        try {
            return C2775c.m19172a(context).m19174b(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* renamed from: a */
    private static String m18903a(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String a = m18904a(context, str);
        if (a == null) {
            a = resources.getString(C2544R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, a, str2);
    }

    @Nullable
    /* renamed from: a */
    private static String m18904a(Context context, String str) {
        synchronized (f19556a) {
            String str2 = f19556a.get(str);
            if (str2 != null) {
                return str2;
            }
            Resources b = C2776f.m19159b(context);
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
            f19556a.put(str, string);
            return string;
        }
    }

    /* renamed from: b */
    public static String m18902b(Context context) {
        return context.getResources().getString(C2540R.string.common_google_play_services_notification_channel_name);
    }

    private C2868g() {
    }
}
