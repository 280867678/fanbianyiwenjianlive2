package com.umeng.cconfig;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.PrecomputedText;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6548e;
import com.umeng.cconfig.listener.OnConfigStatusChangedListener;
import com.umeng.cconfig.p382a.C6627b;
import com.umeng.cconfig.p382a.C6629c;
import com.umeng.cconfig.p383b.C6632c;
import com.umeng.cconfig.p383b.C6633d;
import com.umeng.cconfig.p383b.C6634e;
import com.umeng.cconfig.p384c.C6638c;
import com.umeng.cconfig.p384c.RunnableC6637b;
import com.umeng.cconfig.p385d.RunnableC6639a;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class UMRemoteConfig {

    /* renamed from: g */
    private int f27570g;

    /* renamed from: h */
    private RemoteConfigSettings f27571h;

    /* renamed from: i */
    private OnConfigStatusChangedListener f27572i;

    /* renamed from: j */
    private final ReadWriteLock f27573j;

    /* renamed from: a */
    public static final Pattern f27564a = Pattern.compile("^[a-zA-Z_][a-zA-Z0-9_]{1,255}");

    /* renamed from: c */
    private static Context f27566c = null;

    /* renamed from: d */
    private static Map<String, C6632c> f27567d = new HashMap();

    /* renamed from: e */
    private static Map<String, C6632c> f27568e = new HashMap();

    /* renamed from: f */
    private static Map<String, String> f27569f = new HashMap();

    /* renamed from: b */
    public static boolean f27565b = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.cconfig.UMRemoteConfig$a */
    /* loaded from: classes.dex */
    public static class C6624a {

        /* renamed from: a */
        private static final UMRemoteConfig f27575a = new UMRemoteConfig((byte) 0);
    }

    private UMRemoteConfig() {
        this.f27573j = new ReentrantReadWriteLock(true);
    }

    /* synthetic */ UMRemoteConfig(byte b) {
        this();
    }

    /* renamed from: a */
    private void m3440a(Context context, int i) {
        if (context == null || i <= 0) {
            return;
        }
        try {
            try {
                try {
                    this.f27573j.writeLock().lock();
                    XmlResourceParser xml = context.getResources().getXml(i);
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                        if (eventType == 2) {
                            str = xml.getName();
                            continue;
                        } else if (eventType == 3) {
                            if ("entry".equals(xml.getName()) && str2 != null && str3 != null) {
                                if (f27564a.matcher(str2.trim()).matches()) {
                                    f27569f.put(str2, str3);
                                    C6632c c6632c = new C6632c();
                                    c6632c.f27624a = str2;
                                    c6632c.f27625b = str3;
                                    f27568e.put(str2, c6632c);
                                    str2 = null;
                                    str3 = null;
                                }
                                if (f27569f.size() > 1000) {
                                    break;
                                }
                            }
                            str = null;
                            continue;
                        } else if (eventType != 4) {
                            continue;
                        } else if ("key".equals(str)) {
                            str2 = xml.getText();
                            continue;
                        } else if ("value".equals(str)) {
                            str3 = xml.getText();
                            continue;
                        } else {
                            continue;
                        }
                    }
                    this.f27573j.writeLock().unlock();
                } catch (XmlPullParserException unused) {
                    ULog.m3131e("jessie", "[xmlLoad] xml load fail");
                    this.f27573j.writeLock().unlock();
                }
            } catch (IOException unused2) {
                ULog.m3131e("jessie", "[xmlLoad] xml load fail");
                this.f27573j.writeLock().unlock();
            }
        } catch (Exception unused3) {
            ULog.m3131e("jessie", "[xmlLoad] xml load fail");
        }
    }

    /* renamed from: a */
    private void m3439a(C6633d c6633d) {
        if (c6633d != null) {
            String str = c6633d.f27629b;
            try {
                try {
                    this.f27573j.writeLock().lock();
                    if (!TextUtils.isEmpty(str)) {
                        JSONArray jSONArray = new JSONArray(str);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = new JSONObject(jSONArray.getString(i));
                            try {
                                String str2 = "";
                                C6632c c6632c = new C6632c();
                                if (jSONObject.has("k")) {
                                    str2 = jSONObject.getString("k");
                                    c6632c.f27624a = str2;
                                }
                                if (jSONObject.has(C6475am.f26137aE)) {
                                    c6632c.f27625b = jSONObject.getString(C6475am.f26137aE);
                                }
                                if (jSONObject.has("e")) {
                                    c6632c.f27626c = jSONObject.getString("e");
                                }
                                if (jSONObject.has("g")) {
                                    c6632c.f27627d = jSONObject.getString("g");
                                }
                                if (!TextUtils.isEmpty(str2)) {
                                    f27568e.put(jSONObject.getString("k"), c6632c);
                                }
                            } catch (Exception unused) {
                                ULog.m3131e("jessie", "[active] new config active false");
                            }
                        }
                    }
                    f27567d.clear();
                    f27567d.putAll(f27568e);
                    f27568e.clear();
                    ULog.m3125i("jessie", "[active] new config active success i");
                } catch (Exception unused2) {
                    ULog.m3131e("jessie", "[active] new config active false");
                }
            } finally {
                this.f27573j.writeLock().unlock();
            }
        } else {
            try {
                this.f27573j.writeLock().lock();
                f27567d.clear();
                f27567d.putAll(f27568e);
                f27568e.clear();
                ULog.m3128i("[active] new config active success ii");
            } catch (Exception unused3) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static UMRemoteConfig getInstance() {
        return C6624a.f27575a;
    }

    public static String getVersion() {
        return "1.0.0";
    }

    public void activeFetchConfig() {
        if (!f27565b) {
            MLog.m3167d("ucc", "remote config disable");
            return;
        }
        Context context = f27566c;
        if (context == null) {
            MLog.m3167d("ucc", "UMRemoteConfig did not init");
        } else if (!UMUtils.isMainProgress(context)) {
            MLog.m3167d("ucc", "can not be called in child process");
        } else {
            try {
                new RunnableC6639a(f27566c).run();
            } catch (Exception unused) {
            }
        }
    }

    public String getConfigValue(String str) {
        String str2 = null;
        if (!f27565b) {
            MLog.m3167d("ucc", "remote config disable");
            return null;
        }
        Context context = f27566c;
        if (context == null) {
            MLog.m3167d("ucc", "UMRemoteConfig did not init");
            return null;
        } else if (!UMUtils.isMainProgress(context)) {
            MLog.m3167d("ucc", "can not be called in child process");
            return null;
        } else {
            try {
                this.f27573j.readLock().lock();
                C6632c c6632c = f27567d.get(str);
                if (c6632c != null) {
                    str2 = c6632c.f27625b;
                    if (!TextUtils.isEmpty(c6632c.f27627d)) {
                        JSONArray m3423a = C6634e.m3423a(c6632c, f27566c);
                        ULog.m3137d("jessie", "[ablog] ablog params : " + m3423a.toString());
                        C6638c.m3419a(new RunnableC6637b("https://pslog.umeng.com/ablog", m3423a));
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f27573j.readLock().unlock();
                throw th;
            }
            this.f27573j.readLock().unlock();
            return str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v38, types: [com.umeng.cconfig.a.b] */
    public void handlerMessage(int i, Object obj, String str) {
        SharedPreferences m3425a;
        OnConfigStatusChangedListener onConfigStatusChangedListener;
        C6627b isEmpty;
        try {
            if (i == 1) {
                String str2 = (String) obj;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    this.f27573j.writeLock().lock();
                    JSONObject jSONObject = new JSONObject(str2);
                    String str3 = "";
                    String string = jSONObject.has("cc") ? jSONObject.getString("cc") : str3;
                    if (jSONObject.has("ts")) {
                        str3 = jSONObject.getString("ts");
                    }
                    if (!TextUtils.isEmpty(string) && (isEmpty = TextUtils.isEmpty(str3)) == 0) {
                        try {
                            isEmpty = C6627b.m3433a(f27566c);
                            try {
                                try {
                                    isEmpty.m3434a();
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("__ts", str3);
                                    contentValues.put(C6548e.C6558d.C6559a.f26576d, string);
                                    contentValues.put("__a", "0");
                                    ULog.m3125i("jessie", "[DbManager] insert timeStamp: " + str3 + " content: " + string + " active: 0");
                                    isEmpty.f27581a.insert("__cc", null, contentValues);
                                    isEmpty.f27581a.setTransactionSuccessful();
                                    SQLiteDatabase sQLiteDatabase = isEmpty.f27581a;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    try {
                                        SQLiteDatabase sQLiteDatabase2 = isEmpty.f27581a;
                                        if (sQLiteDatabase2 != null) {
                                            sQLiteDatabase2.endTransaction();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    isEmpty.m3431b();
                                    throw th;
                                }
                            } catch (SQLiteDatabaseCorruptException unused2) {
                                ULog.m3125i("jessie", "[DbManager] insert failed");
                                SQLiteDatabase sQLiteDatabase3 = isEmpty.f27581a;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.endTransaction();
                                }
                            } catch (Throwable unused3) {
                                SQLiteDatabase sQLiteDatabase4 = isEmpty.f27581a;
                                if (sQLiteDatabase4 != null) {
                                    sQLiteDatabase4.endTransaction();
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        isEmpty.m3431b();
                        C6627b.m3433a(f27566c).m3428d();
                        MLog.m3155i("ucc", "get new config success");
                        RemoteConfigSettings remoteConfigSettings = this.f27571h;
                        if (remoteConfigSettings != null) {
                            if (!remoteConfigSettings.isAutoUpdateModeEnabled()) {
                                OnConfigStatusChangedListener onConfigStatusChangedListener2 = this.f27572i;
                                if (onConfigStatusChangedListener2 != null) {
                                    onConfigStatusChangedListener2.onFetchComplete();
                                }
                            } else {
                                activeFetchConfig();
                            }
                        }
                    }
                } finally {
                }
            } else if (i == 2) {
                try {
                    this.f27573j.writeLock().lock();
                    if (TextUtils.isEmpty((String) obj) && !TextUtils.isEmpty(str) && (m3425a = C6629c.m3425a(f27566c)) != null) {
                        SharedPreferences.Editor edit = m3425a.edit();
                        edit.putString("abtest_sp_last_request_data", str);
                        edit.commit();
                    }
                } finally {
                }
            } else if (i != 3) {
            } else {
                try {
                    this.f27573j.writeLock().lock();
                    if (((Boolean) obj).booleanValue()) {
                        m3440a(f27566c, this.f27570g);
                        m3439a(C6627b.m3433a(f27566c).m3429c());
                        MLog.m3155i("ucc", "active new config success");
                        if (this.f27571h != null && (onConfigStatusChangedListener = this.f27572i) != null) {
                            onConfigStatusChangedListener.onActiveComplete();
                        }
                    }
                } finally {
                }
            }
        } catch (Exception unused5) {
        }
    }

    public void init(Context context) {
        try {
            if (!f27565b) {
                MLog.m3167d("ucc", "remote config disable");
            } else if (context == null) {
            } else {
                if (f27566c == null) {
                    f27566c = context.getApplicationContext();
                }
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3167d("ucc", "can not be called in child process");
                } else if (this.f27571h == null) {
                    MLog.m3167d("ucc", "please set RemoteConfigSettings using UMRemoteConfig.getInstance().setConfigSettings");
                } else {
                    m3440a(f27566c, this.f27570g);
                    m3439a(C6627b.m3433a(f27566c).m3429c());
                    ImprintHandler.getImprintService(f27566c).registImprintCallback("ucc", new UMImprintChangeCallback() { // from class: com.umeng.cconfig.UMRemoteConfig.1
                        {
                            UMRemoteConfig.this = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                        public final void onImprintValueChanged(String str, String str2) {
                            SharedPreferences m3425a;
                            try {
                                if (!"ucc".equals(str)) {
                                    return;
                                }
                                ULog.m3125i("jessie", "[imprint] key: " + str + " value: " + str2);
                                String[] split = str2.split("@");
                                PrecomputedText precomputedText = split[3];
                                if (TextUtils.isEmpty(precomputedText) || !SdkVersion.MINI_VERSION.equals(precomputedText)) {
                                    return;
                                }
                                String str3 = split[0];
                                if (TextUtils.isEmpty(str3) || (m3425a = C6629c.m3425a(UMRemoteConfig.f27566c)) == null) {
                                    return;
                                }
                                String string = m3425a.getString("cconfig_sp_last_request_time", "");
                                if (!TextUtils.isEmpty(string) && str3.equals(string)) {
                                    ULog.m3125i("jessie", "[imprint] newTimeStamp.equals(oldTimeStamp)");
                                    return;
                                }
                                SharedPreferences.Editor edit = m3425a.edit();
                                edit.putString("cconfig_sp_last_request_time", str3);
                                edit.commit();
                                JSONObject m3424a = C6634e.m3424a(UMRemoteConfig.f27566c);
                                if (m3424a == null) {
                                    return;
                                }
                                try {
                                    ULog.m3125i("jessie", "[imprint] send request. body: " + m3424a.toString());
                                    C6638c.m3419a(new RunnableC6637b("https://ucc.umeng.com/v1/fetch", m3424a));
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                ULog.m3131e("jessie", "[imprint] fail");
                            }
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void setConfigSettings(RemoteConfigSettings remoteConfigSettings) {
        if (!f27565b) {
            MLog.m3167d("ucc", "remote config disable");
            return;
        }
        if (remoteConfigSettings != null) {
            this.f27571h = remoteConfigSettings;
        }
    }

    public synchronized void setDefaults(int i) {
        if (!f27565b) {
            MLog.m3167d("ucc", "remote config disable");
        } else {
            this.f27570g = i;
        }
    }

    public synchronized void setOnNewConfigfecthed(OnConfigStatusChangedListener onConfigStatusChangedListener) {
        if (!f27565b) {
            MLog.m3167d("ucc", "remote config disable");
            return;
        }
        if (onConfigStatusChangedListener != null) {
            this.f27572i = onConfigStatusChangedListener;
        }
    }
}
