package com.google.firebase.installations;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class Utils {

    /* renamed from: a */
    public static final long f27553a = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: b */
    public static final Pattern f27554b = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: b */
    public static boolean m15556b(@Nullable String str) {
        return str.contains(":");
    }

    /* renamed from: a */
    public boolean m15558a(PersistedInstallationEntry persistedInstallationEntry) {
        return TextUtils.isEmpty(persistedInstallationEntry.mo15539b()) || persistedInstallationEntry.mo15532h() + persistedInstallationEntry.mo15537c() < m15559a() + f27553a;
    }

    /* renamed from: a */
    public long m15559a() {
        return TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static boolean m15557a(@Nullable String str) {
        return f27554b.matcher(str).matches();
    }
}
