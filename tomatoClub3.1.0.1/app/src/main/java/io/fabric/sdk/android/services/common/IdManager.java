package io.fabric.sdk.android.services.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;
import io.fabric.sdk.android.c;
import io.fabric.sdk.android.h;
import io.fabric.sdk.android.k;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class IdManager {
    private static final Pattern m = Pattern.compile("[^\\p{Alnum}]");
    private static final String n = Pattern.quote(HttpUtils.PATHS_SEPARATOR);
    private final ReentrantLock a = new ReentrantLock();
    private final q b;
    private final boolean c;
    private final boolean d;
    private final Context e;
    private final String f;
    private final String g;
    private final Collection<h> h;
    c i;
    b j;
    boolean k;
    p l;

    /* loaded from: classes2.dex */
    public enum DeviceIdentifierType {
        WIFI_MAC_ADDRESS(1),
        BLUETOOTH_MAC_ADDRESS(2),
        FONT_TOKEN(53),
        ANDROID_ID(100),
        ANDROID_DEVICE_ID(101),
        ANDROID_SERIAL(102),
        ANDROID_ADVERTISING_ID(103);
        
        public final int protobufIndex;

        DeviceIdentifierType(int i) {
            this.protobufIndex = i;
        }
    }

    public IdManager(Context context, String str, String str2, Collection<h> collection) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        } else if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        } else if (collection != null) {
            this.e = context;
            this.f = str;
            this.g = str2;
            this.h = collection;
            this.b = new q();
            this.i = new c(context);
            this.l = new p();
            this.c = CommonUtils.a(context, "com.crashlytics.CollectDeviceIdentifiers", true);
            if (!this.c) {
                k f = c.f();
                f.d("Fabric", "Device ID collection disabled for " + context.getPackageName());
            }
            this.d = CommonUtils.a(context, "com.crashlytics.CollectUserIdentifiers", true);
            if (!this.d) {
                k f2 = c.f();
                f2.d("Fabric", "User information collection disabled for " + context.getPackageName());
            }
        } else {
            throw new IllegalArgumentException("kits must not be null");
        }
    }

    private String b(String str) {
        return str.replaceAll(n, "");
    }

    private Boolean m() {
        b b = b();
        if (b != null) {
            return Boolean.valueOf(b.b);
        }
        return null;
    }

    public boolean a() {
        return this.d;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        String str = this.g;
        if (str != null) {
            return str;
        }
        SharedPreferences i = CommonUtils.i(this.e);
        a(i);
        String string = i.getString("crashlytics.installation.id", null);
        return string == null ? b(i) : string;
    }

    public Map<DeviceIdentifierType, String> e() {
        HashMap hashMap = new HashMap();
        for (h hVar : this.h) {
            if (hVar instanceof l) {
                for (Map.Entry<DeviceIdentifierType, String> entry : ((l) hVar).b().entrySet()) {
                    a(hashMap, entry.getKey(), entry.getValue());
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public String f() {
        return this.b.a(this.e);
    }

    public String g() {
        return String.format(Locale.US, "%s/%s", b(Build.MANUFACTURER), b(Build.MODEL));
    }

    public String h() {
        return b(Build.VERSION.INCREMENTAL);
    }

    public String i() {
        return b(Build.VERSION.RELEASE);
    }

    public String j() {
        return i() + HttpUtils.PATHS_SEPARATOR + h();
    }

    public Boolean k() {
        if (l()) {
            return m();
        }
        return null;
    }

    protected boolean l() {
        return this.c && !this.l.e(this.e);
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        return m.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    @SuppressLint({"CommitPrefEdits"})
    private String b(SharedPreferences sharedPreferences) {
        this.a.lock();
        try {
            String string = sharedPreferences.getString("crashlytics.installation.id", null);
            if (string == null) {
                string = a(UUID.randomUUID().toString());
                sharedPreferences.edit().putString("crashlytics.installation.id", string).commit();
            }
            return string;
        } finally {
            this.a.unlock();
        }
    }

    private void a(SharedPreferences sharedPreferences) {
        b b = b();
        if (b != null) {
            a(sharedPreferences, b.a);
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    private void a(SharedPreferences sharedPreferences, String str) {
        this.a.lock();
        try {
            if (!TextUtils.isEmpty(str)) {
                String string = sharedPreferences.getString("crashlytics.advertising.id", null);
                if (TextUtils.isEmpty(string)) {
                    sharedPreferences.edit().putString("crashlytics.advertising.id", str).commit();
                } else if (!string.equals(str)) {
                    sharedPreferences.edit().remove("crashlytics.installation.id").putString("crashlytics.advertising.id", str).commit();
                }
            }
        } finally {
            this.a.unlock();
        }
    }

    synchronized b b() {
        if (!this.k) {
            this.j = this.i.a();
            this.k = true;
        }
        return this.j;
    }

    private void a(Map<DeviceIdentifierType, String> map, DeviceIdentifierType deviceIdentifierType, String str) {
        if (str != null) {
            map.put(deviceIdentifierType, str);
        }
    }
}
