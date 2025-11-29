package de.robv.android.xposed;

import android.content.SharedPreferences;
import android.os.Environment;
import android.util.Log;
import de.robv.android.xposed.services.FileResult;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class XSharedPreferences implements SharedPreferences {

    /* renamed from: a */
    public final File f35131a;

    /* renamed from: b */
    public final String f35132b;

    /* renamed from: c */
    public Map<String, Object> f35133c;

    /* renamed from: d */
    public boolean f35134d;

    /* renamed from: e */
    public long f35135e;

    /* renamed from: f */
    public long f35136f;

    public XSharedPreferences(String str) {
        this(str, str + "_preferences");
    }

    /* renamed from: b */
    public synchronized boolean m6113b() {
        boolean z;
        z = true;
        try {
            FileResult a = SELinuxHelper.m6121a().mo6067a(this.f35132b);
            if (this.f35135e == a.f35166d) {
                if (this.f35136f == a.f35165c) {
                    z = false;
                }
            }
        } catch (FileNotFoundException unused) {
            return true;
        } catch (IOException e) {
            Log.w("XSharedPreferences", "hasFileChanged", e);
            return true;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6112c() {
        /*
            r10 = this;
            java.lang.String r0 = "getSharedPreferences"
            java.lang.String r1 = "XSharedPreferences"
            boolean r2 = r10.f35134d
            if (r2 == 0) goto L9
            return
        L9:
            r2 = 0
            de.robv.android.xposed.services.BaseService r3 = de.robv.android.xposed.SELinuxHelper.m6121a()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L5b org.xmlpull.v1.XmlPullParserException -> L68
            java.lang.String r4 = r10.f35132b     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L5b org.xmlpull.v1.XmlPullParserException -> L68
            long r5 = r10.f35136f     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L5b org.xmlpull.v1.XmlPullParserException -> L68
            long r7 = r10.f35135e     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L5b org.xmlpull.v1.XmlPullParserException -> L68
            de.robv.android.xposed.services.FileResult r3 = r3.mo6066a(r4, r5, r7)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4a java.io.FileNotFoundException -> L5b org.xmlpull.v1.XmlPullParserException -> L68
            java.io.InputStream r4 = r3.f35164b     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c java.io.FileNotFoundException -> L41 org.xmlpull.v1.XmlPullParserException -> L43
            if (r4 == 0) goto L28
            java.io.InputStream r4 = r3.f35164b     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c java.io.FileNotFoundException -> L41 org.xmlpull.v1.XmlPullParserException -> L43
            java.util.HashMap r2 = com.android.internal.util.XmlUtils.m33254a(r4)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c java.io.FileNotFoundException -> L41 org.xmlpull.v1.XmlPullParserException -> L43
            java.io.InputStream r4 = r3.f35164b     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c java.io.FileNotFoundException -> L41 org.xmlpull.v1.XmlPullParserException -> L43
            r4.close()     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c java.io.FileNotFoundException -> L41 org.xmlpull.v1.XmlPullParserException -> L43
            goto L2a
        L28:
            java.util.Map<java.lang.String, java.lang.Object> r2 = r10.f35133c     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3c java.io.FileNotFoundException -> L41 org.xmlpull.v1.XmlPullParserException -> L43
        L2a:
            if (r3 == 0) goto L7c
            java.io.InputStream r0 = r3.f35164b
            if (r0 == 0) goto L7c
            r0.close()     // Catch: java.lang.Exception -> L34 java.lang.RuntimeException -> L36
            goto L7c
        L34:
            goto L7c
        L36:
            r0 = move-exception
            throw r0
        L38:
            r0 = move-exception
            r2 = r3
            goto L97
        L3c:
            r4 = move-exception
            r9 = r3
            r3 = r2
            r2 = r9
            goto L4c
        L41:
            goto L5c
        L43:
            r4 = move-exception
            r9 = r3
            r3 = r2
            r2 = r9
            goto L6a
        L48:
            r0 = move-exception
            goto L97
        L4a:
            r4 = move-exception
            r3 = r2
        L4c:
            android.util.Log.w(r1, r0, r4)     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L79
            java.io.InputStream r0 = r2.f35164b
            if (r0 == 0) goto L79
            r0.close()     // Catch: java.lang.RuntimeException -> L59 java.lang.Exception -> L79
            goto L79
        L59:
            r0 = move-exception
            throw r0
        L5b:
            r3 = r2
        L5c:
            if (r3 == 0) goto L7c
            java.io.InputStream r0 = r3.f35164b
            if (r0 == 0) goto L7c
            r0.close()     // Catch: java.lang.Exception -> L34 java.lang.RuntimeException -> L66
            goto L7c
        L66:
            r0 = move-exception
            throw r0
        L68:
            r4 = move-exception
            r3 = r2
        L6a:
            android.util.Log.w(r1, r0, r4)     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L79
            java.io.InputStream r0 = r2.f35164b
            if (r0 == 0) goto L79
            r0.close()     // Catch: java.lang.RuntimeException -> L77 java.lang.Exception -> L79
            goto L79
        L77:
            r0 = move-exception
            throw r0
        L79:
            r9 = r3
            r3 = r2
            r2 = r9
        L7c:
            r0 = 1
            r10.f35134d = r0
            if (r2 == 0) goto L8c
            r10.f35133c = r2
            long r0 = r3.f35166d
            r10.f35135e = r0
            long r0 = r3.f35165c
            r10.f35136f = r0
            goto L93
        L8c:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r10.f35133c = r0
        L93:
            r10.notifyAll()
            return
        L97:
            if (r2 == 0) goto La3
            java.io.InputStream r1 = r2.f35164b
            if (r1 == 0) goto La3
            r1.close()     // Catch: java.lang.RuntimeException -> La1 java.lang.Exception -> La3
            goto La3
        La1:
            r0 = move-exception
            throw r0
        La3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: de.robv.android.xposed.XSharedPreferences.m6112c():void");
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        boolean containsKey;
        synchronized (this) {
            m6115a();
            containsKey = this.f35133c.containsKey(str);
        }
        return containsKey;
    }

    /* renamed from: d */
    public synchronized void m6111d() {
        if (m6113b()) {
            m6110e();
        }
    }

    /* renamed from: e */
    public final void m6110e() {
        synchronized (this) {
            this.f35134d = false;
        }
        new Thread("XSharedPreferences-load") { // from class: de.robv.android.xposed.XSharedPreferences.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                synchronized (XSharedPreferences.this) {
                    XSharedPreferences.this.m6112c();
                }
            }
        }.start();
    }

    @Override // android.content.SharedPreferences
    @Deprecated
    public SharedPreferences.Editor edit() {
        throw new UnsupportedOperationException("read-only implementation");
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap hashMap;
        synchronized (this) {
            m6115a();
            hashMap = new HashMap(this.f35133c);
        }
        return hashMap;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        synchronized (this) {
            m6115a();
            Boolean bool = (Boolean) this.f35133c.get(str);
            if (bool != null) {
                z = bool.booleanValue();
            }
        }
        return z;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        synchronized (this) {
            m6115a();
            Float f2 = (Float) this.f35133c.get(str);
            if (f2 != null) {
                f = f2.floatValue();
            }
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        synchronized (this) {
            m6115a();
            Integer num = (Integer) this.f35133c.get(str);
            if (num != null) {
                i = num.intValue();
            }
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        synchronized (this) {
            m6115a();
            Long l = (Long) this.f35133c.get(str);
            if (l != null) {
                j = l.longValue();
            }
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        String str3;
        synchronized (this) {
            m6115a();
            str3 = (String) this.f35133c.get(str);
            if (str3 == null) {
                str3 = str2;
            }
        }
        return str3;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> set2;
        synchronized (this) {
            m6115a();
            set2 = (Set) this.f35133c.get(str);
            if (set2 == null) {
                set2 = set;
            }
        }
        return set2;
    }

    @Override // android.content.SharedPreferences
    @Deprecated
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("listeners are not supported in this implementation");
    }

    @Override // android.content.SharedPreferences
    @Deprecated
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("listeners are not supported in this implementation");
    }

    public XSharedPreferences(String str, String str2) {
        this.f35134d = false;
        File dataDirectory = Environment.getDataDirectory();
        this.f35131a = new File(dataDirectory, "data/" + str + "/shared_prefs/" + str2 + ".xml");
        this.f35132b = this.f35131a.getAbsolutePath();
        m6110e();
    }

    /* renamed from: a */
    public final void m6115a() {
        while (!this.f35134d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
