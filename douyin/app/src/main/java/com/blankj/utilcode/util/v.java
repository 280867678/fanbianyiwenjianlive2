package com.blankj.utilcode.util;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DebouncingUtils.java */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private static final int f3641a = 64;

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, Long> f3642b = new ConcurrentHashMap(64);

    /* renamed from: c  reason: collision with root package name */
    private static final long f3643c = 1000;

    private v() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean a(@NonNull View view) {
        if (view != null) {
            return a(view, 1000L);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean a(@NonNull View view, long j) {
        if (view != null) {
            return a(String.valueOf(view.hashCode()), j);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean a(@NonNull String str, long j) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("The key is null.");
        } else if (j >= 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            a(elapsedRealtime);
            Long l = f3642b.get(str);
            if (l != null && elapsedRealtime < l.longValue()) {
                return false;
            }
            f3642b.put(str, Long.valueOf(elapsedRealtime + j));
            return true;
        } else {
            throw new IllegalArgumentException("The duration is less than 0.");
        }
    }

    private static void a(long j) {
        if (f3642b.size() >= 64) {
            Iterator<Map.Entry<String, Long>> it = f3642b.entrySet().iterator();
            while (it.hasNext()) {
                if (j >= it.next().getValue().longValue()) {
                    it.remove();
                }
            }
        }
    }
}
