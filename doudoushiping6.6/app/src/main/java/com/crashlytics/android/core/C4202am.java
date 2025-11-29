package com.crashlytics.android.core;

import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.crashlytics.android.core.am */
/* loaded from: classes2.dex */
final class C4202am {

    /* renamed from: a */
    private static final Pattern f12313a = Pattern.compile("\\s*(\\p{XDigit}+)-\\s*(\\p{XDigit}+)\\s+(.{4})\\s+\\p{XDigit}+\\s+.+\\s+\\d+\\s+(.*)");

    private C4202am() {
    }

    /* renamed from: a */
    public static C4201al m56558a(String str) {
        Matcher matcher = f12313a.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        try {
            long longValue = Long.valueOf(matcher.group(1), 16).longValue();
            return new C4201al(longValue, Long.valueOf(matcher.group(2), 16).longValue() - longValue, matcher.group(3), matcher.group(4));
        } catch (Exception unused) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo18001a(C4287m.f12538a, "Could not parse map entry: " + str);
            return null;
        }
    }
}
