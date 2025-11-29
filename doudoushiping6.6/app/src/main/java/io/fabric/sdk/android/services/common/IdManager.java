package io.fabric.sdk.android.services.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class IdManager {

    /* renamed from: a */
    public static final String f55880a = "com.crashlytics.CollectDeviceIdentifiers";

    /* renamed from: b */
    public static final String f55881b = "com.crashlytics.CollectUserIdentifiers";

    /* renamed from: c */
    public static final String f55882c = "0.0";

    /* renamed from: d */
    static final String f55883d = "crashlytics.advertising.id";

    /* renamed from: i */
    private static final String f55884i = "crashlytics.installation.id";

    /* renamed from: k */
    private static final String f55886k = "9774d56d682e549c";

    /* renamed from: e */
    C17609c f55888e;

    /* renamed from: f */
    C17608b f55889f;

    /* renamed from: g */
    boolean f55890g;

    /* renamed from: h */
    C17630o f55891h;

    /* renamed from: m */
    private final ReentrantLock f55892m = new ReentrantLock();

    /* renamed from: n */
    private final C17631p f55893n;

    /* renamed from: o */
    private final boolean f55894o;

    /* renamed from: p */
    private final boolean f55895p;

    /* renamed from: q */
    private final Context f55896q;

    /* renamed from: r */
    private final String f55897r;

    /* renamed from: s */
    private final String f55898s;

    /* renamed from: t */
    private final Collection<AbstractC17568i> f55899t;

    /* renamed from: j */
    private static final Pattern f55885j = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: l */
    private static final String f55887l = Pattern.quote("/");

    @Deprecated
    /* renamed from: a */
    public String m17862a(String str, String str2) {
        return "";
    }

    @Deprecated
    /* renamed from: k */
    public String m17849k() {
        return null;
    }

    @Deprecated
    /* renamed from: l */
    public String m17848l() {
        return null;
    }

    @Deprecated
    /* renamed from: m */
    public String m17847m() {
        return null;
    }

    @Deprecated
    /* renamed from: n */
    public String m17846n() {
        return null;
    }

    @Deprecated
    /* renamed from: o */
    public String m17845o() {
        return null;
    }

    @Deprecated
    /* renamed from: p */
    public String m17844p() {
        return null;
    }

    /* loaded from: classes.dex */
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

    public IdManager(Context context, String str, String str2, Collection<AbstractC17568i> collection) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        } else if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        } else if (collection != null) {
            this.f55896q = context;
            this.f55897r = str;
            this.f55898s = str2;
            this.f55899t = collection;
            this.f55893n = new C17631p();
            this.f55888e = new C17609c(context);
            this.f55891h = new C17630o();
            this.f55894o = CommonUtils.m17911a(context, f55880a, true);
            if (!this.f55894o) {
                AbstractC17571l i = C17558d.m18063i();
                i.mo18001a(C17558d.f55732a, "Device ID collection disabled for " + context.getPackageName());
            }
            this.f55895p = CommonUtils.m17911a(context, f55881b, true);
            if (!this.f55895p) {
                AbstractC17571l i2 = C17558d.m18063i();
                i2.mo18001a(C17558d.f55732a, "User information collection disabled for " + context.getPackageName());
            }
        } else {
            throw new IllegalArgumentException("kits must not be null");
        }
    }

    /* renamed from: a */
    public boolean m17866a() {
        return this.f55895p;
    }

    /* renamed from: a */
    private String m17863a(String str) {
        if (str == null) {
            return null;
        }
        return f55885j.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* renamed from: b */
    public String m17860b() {
        String str = this.f55898s;
        if (str != null) {
            return str;
        }
        SharedPreferences a = CommonUtils.m17918a(this.f55896q);
        m17859b(a);
        String string = a.getString(f55884i, null);
        return string == null ? m17865a(a) : string;
    }

    /* renamed from: c */
    public String m17857c() {
        return this.f55897r;
    }

    /* renamed from: d */
    public String m17856d() {
        return m17855e() + "/" + m17854f();
    }

    /* renamed from: e */
    public String m17855e() {
        return m17858b(Build.VERSION.RELEASE);
    }

    /* renamed from: f */
    public String m17854f() {
        return m17858b(Build.VERSION.INCREMENTAL);
    }

    /* renamed from: g */
    public String m17853g() {
        return String.format(Locale.US, "%s/%s", m17858b(Build.MANUFACTURER), m17858b(Build.MODEL));
    }

    /* renamed from: b */
    private String m17858b(String str) {
        return str.replaceAll(f55887l, "");
    }

    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: a */
    private String m17865a(SharedPreferences sharedPreferences) {
        this.f55892m.lock();
        try {
            String string = sharedPreferences.getString(f55884i, null);
            if (string == null) {
                string = m17863a(UUID.randomUUID().toString());
                sharedPreferences.edit().putString(f55884i, string).commit();
            }
            return string;
        } finally {
            this.f55892m.unlock();
        }
    }

    /* renamed from: b */
    private void m17859b(SharedPreferences sharedPreferences) {
        C17608b r = m17842r();
        if (r != null) {
            m17864a(sharedPreferences, r.f55919a);
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: a */
    private void m17864a(SharedPreferences sharedPreferences, String str) {
        this.f55892m.lock();
        try {
            if (!TextUtils.isEmpty(str)) {
                String string = sharedPreferences.getString(f55883d, null);
                if (TextUtils.isEmpty(string)) {
                    sharedPreferences.edit().putString(f55883d, str).commit();
                } else if (!string.equals(str)) {
                    sharedPreferences.edit().remove(f55884i).putString(f55883d, str).commit();
                }
            }
        } finally {
            this.f55892m.unlock();
        }
    }

    /* renamed from: h */
    public Map<DeviceIdentifierType, String> m17852h() {
        HashMap hashMap = new HashMap();
        for (AbstractC17568i iVar : this.f55899t) {
            if (iVar instanceof AbstractC17623k) {
                for (Map.Entry<DeviceIdentifierType, String> entry : ((AbstractC17623k) iVar).mo17808f().entrySet()) {
                    m17861a(hashMap, entry.getKey(), entry.getValue());
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: i */
    public String m17851i() {
        return this.f55893n.m17794a(this.f55896q);
    }

    /* renamed from: j */
    public Boolean m17850j() {
        if (m17843q()) {
            return m17841s();
        }
        return null;
    }

    /* renamed from: a */
    private void m17861a(Map<DeviceIdentifierType, String> map, DeviceIdentifierType deviceIdentifierType, String str) {
        if (str != null) {
            map.put(deviceIdentifierType, str);
        }
    }

    /* renamed from: q */
    protected boolean m17843q() {
        return this.f55894o && !this.f55891h.m17796b(this.f55896q);
    }

    /* renamed from: r */
    synchronized C17608b m17842r() {
        if (!this.f55890g) {
            this.f55889f = this.f55888e.m17836a();
            this.f55890g = true;
        }
        return this.f55889f;
    }

    /* renamed from: s */
    private Boolean m17841s() {
        C17608b r = m17842r();
        if (r != null) {
            return Boolean.valueOf(r.f55920b);
        }
        return null;
    }
}
