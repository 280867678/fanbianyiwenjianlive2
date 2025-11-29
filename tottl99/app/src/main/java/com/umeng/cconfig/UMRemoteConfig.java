package com.umeng.cconfig;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.PrecomputedText;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6521e;
import com.umeng.cconfig.listener.OnConfigStatusChangedListener;
import com.umeng.cconfig.p383a.C6600b;
import com.umeng.cconfig.p383a.C6602c;
import com.umeng.cconfig.p384b.C6605c;
import com.umeng.cconfig.p384b.C6606d;
import com.umeng.cconfig.p384b.C6607e;
import com.umeng.cconfig.p385c.C6611c;
import com.umeng.cconfig.p385c.RunnableC6610b;
import com.umeng.cconfig.p386d.RunnableC6612a;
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
    private int f24724g;

    /* renamed from: h */
    private RemoteConfigSettings f24725h;

    /* renamed from: i */
    private OnConfigStatusChangedListener f24726i;

    /* renamed from: j */
    private final ReadWriteLock f24727j;

    /* renamed from: a */
    public static final Pattern f24718a = Pattern.compile("^[a-zA-Z_][a-zA-Z0-9_]{1,255}");

    /* renamed from: c */
    private static Context f24720c = null;

    /* renamed from: d */
    private static Map<String, C6605c> f24721d = new HashMap();

    /* renamed from: e */
    private static Map<String, C6605c> f24722e = new HashMap();

    /* renamed from: f */
    private static Map<String, String> f24723f = new HashMap();

    /* renamed from: b */
    public static boolean f24719b = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.cconfig.UMRemoteConfig$a */
    /* loaded from: classes.dex */
    public static class C6597a {

        /* renamed from: a */
        private static final UMRemoteConfig f24729a = new UMRemoteConfig((byte) 0);
    }

    private UMRemoteConfig() {
        this.f24727j = new ReentrantReadWriteLock(true);
    }

    /* synthetic */ UMRemoteConfig(byte b) {
        this();
    }

    /* renamed from: a */
    private void m28824a(Context context, int i) {
        if (context == null || i <= 0) {
            return;
        }
        try {
            try {
                try {
                    this.f24727j.writeLock().lock();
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
                                if (f24718a.matcher(str2.trim()).matches()) {
                                    f24723f.put(str2, str3);
                                    C6605c c6605c = new C6605c();
                                    c6605c.f24778a = str2;
                                    c6605c.f24779b = str3;
                                    f24722e.put(str2, c6605c);
                                    str2 = null;
                                    str3 = null;
                                }
                                if (f24723f.size() > 1000) {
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
                    this.f24727j.writeLock().unlock();
                } catch (XmlPullParserException unused) {
                    ULog.m29135e("jessie", "[xmlLoad] xml load fail");
                    this.f24727j.writeLock().unlock();
                }
            } catch (IOException unused2) {
                ULog.m29135e("jessie", "[xmlLoad] xml load fail");
                this.f24727j.writeLock().unlock();
            }
        } catch (Exception unused3) {
            ULog.m29135e("jessie", "[xmlLoad] xml load fail");
        }
    }

    /* renamed from: a */
    private void m28825a(C6606d c6606d) {
        if (c6606d != null) {
            String str = c6606d.f24783b;
            try {
                try {
                    this.f24727j.writeLock().lock();
                    if (!TextUtils.isEmpty(str)) {
                        JSONArray jSONArray = new JSONArray(str);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = new JSONObject(jSONArray.getString(i));
                            try {
                                String str2 = "";
                                C6605c c6605c = new C6605c();
                                if (jSONObject.has("k")) {
                                    str2 = jSONObject.getString("k");
                                    c6605c.f24778a = str2;
                                }
                                if (jSONObject.has(C6448am.f23976aE)) {
                                    c6605c.f24779b = jSONObject.getString(C6448am.f23976aE);
                                }
                                if (jSONObject.has("e")) {
                                    c6605c.f24780c = jSONObject.getString("e");
                                }
                                if (jSONObject.has("g")) {
                                    c6605c.f24781d = jSONObject.getString("g");
                                }
                                if (!TextUtils.isEmpty(str2)) {
                                    f24722e.put(jSONObject.getString("k"), c6605c);
                                }
                            } catch (Exception unused) {
                                ULog.m29135e("jessie", "[active] new config active false");
                            }
                        }
                    }
                    f24721d.clear();
                    f24721d.putAll(f24722e);
                    f24722e.clear();
                    ULog.m29141i("jessie", "[active] new config active success i");
                } catch (Exception unused2) {
                    ULog.m29135e("jessie", "[active] new config active false");
                }
            } finally {
                this.f24727j.writeLock().unlock();
            }
        } else {
            try {
                this.f24727j.writeLock().lock();
                f24721d.clear();
                f24721d.putAll(f24722e);
                f24722e.clear();
                ULog.m29138i("[active] new config active success ii");
            } catch (Exception unused3) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static UMRemoteConfig getInstance() {
        return C6597a.f24729a;
    }

    public static String getVersion() {
        return "1.0.0";
    }

    public void activeFetchConfig() {
        if (!f24719b) {
            MLog.m29099d("ucc", "remote config disable");
            return;
        }
        Context context = f24720c;
        if (context == null) {
            MLog.m29099d("ucc", "UMRemoteConfig did not init");
        } else if (!UMUtils.isMainProgress(context)) {
            MLog.m29099d("ucc", "can not be called in child process");
        } else {
            try {
                new RunnableC6612a(f24720c).run();
            } catch (Exception unused) {
            }
        }
    }

    public String getConfigValue(String str) {
        String str2 = null;
        if (!f24719b) {
            MLog.m29099d("ucc", "remote config disable");
            return null;
        }
        Context context = f24720c;
        if (context == null) {
            MLog.m29099d("ucc", "UMRemoteConfig did not init");
            return null;
        } else if (!UMUtils.isMainProgress(context)) {
            MLog.m29099d("ucc", "can not be called in child process");
            return null;
        } else {
            try {
                this.f24727j.readLock().lock();
                C6605c c6605c = f24721d.get(str);
                if (c6605c != null) {
                    str2 = c6605c.f24779b;
                    if (!TextUtils.isEmpty(c6605c.f24781d)) {
                        JSONArray m28840a = C6607e.m28840a(c6605c, f24720c);
                        ULog.m29129d("jessie", "[ablog] ablog params : " + m28840a.toString());
                        C6611c.m28845a(new RunnableC6610b("https://pslog.umeng.com/ablog", m28840a));
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f24727j.readLock().unlock();
                throw th;
            }
            this.f24727j.readLock().unlock();
            return str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v38, types: [com.umeng.cconfig.a.b] */
    public void handlerMessage(int i, Object obj, String str) {
        SharedPreferences m28839a;
        OnConfigStatusChangedListener onConfigStatusChangedListener;
        C6600b isEmpty;
        try {
            if (i == 1) {
                String str2 = (String) obj;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    this.f24727j.writeLock().lock();
                    JSONObject jSONObject = new JSONObject(str2);
                    String str3 = "";
                    String string = jSONObject.has("cc") ? jSONObject.getString("cc") : str3;
                    if (jSONObject.has("ts")) {
                        str3 = jSONObject.getString("ts");
                    }
                    if (!TextUtils.isEmpty(string) && (isEmpty = TextUtils.isEmpty(str3)) == 0) {
                        try {
                            isEmpty = C6600b.m28830a(f24720c);
                            try {
                                try {
                                    isEmpty.mo23905a();
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("__ts", str3);
                                    contentValues.put(C6521e.C6531d.C6532a.f24415d, string);
                                    contentValues.put("__a", "0");
                                    ULog.m29141i("jessie", "[DbManager] insert timeStamp: " + str3 + " content: " + string + " active: 0");
                                    isEmpty.f24735a.insert("__cc", null, contentValues);
                                    isEmpty.f24735a.setTransactionSuccessful();
                                    SQLiteDatabase sQLiteDatabase = isEmpty.f24735a;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    try {
                                        SQLiteDatabase sQLiteDatabase2 = isEmpty.f24735a;
                                        if (sQLiteDatabase2 != null) {
                                            sQLiteDatabase2.endTransaction();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    isEmpty.mo23907b();
                                    throw th;
                                }
                            } catch (SQLiteDatabaseCorruptException unused2) {
                                ULog.m29141i("jessie", "[DbManager] insert failed");
                                SQLiteDatabase sQLiteDatabase3 = isEmpty.f24735a;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.endTransaction();
                                }
                            } catch (Throwable unused3) {
                                SQLiteDatabase sQLiteDatabase4 = isEmpty.f24735a;
                                if (sQLiteDatabase4 != null) {
                                    sQLiteDatabase4.endTransaction();
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        isEmpty.mo23907b();
                        C6600b.m28830a(f24720c).mo23910d();
                        MLog.m29111i("ucc", "get new config success");
                        RemoteConfigSettings remoteConfigSettings = this.f24725h;
                        if (remoteConfigSettings != null) {
                            if (!remoteConfigSettings.isAutoUpdateModeEnabled()) {
                                OnConfigStatusChangedListener onConfigStatusChangedListener2 = this.f24726i;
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
                    this.f24727j.writeLock().lock();
                    if (TextUtils.isEmpty((String) obj) && !TextUtils.isEmpty(str) && (m28839a = C6602c.m28839a(f24720c)) != null) {
                        SharedPreferences.Editor edit = m28839a.edit();
                        edit.putString("abtest_sp_last_request_data", str);
                        edit.commit();
                    }
                } finally {
                }
            } else if (i != 3) {
            } else {
                try {
                    this.f24727j.writeLock().lock();
                    if (((Boolean) obj).booleanValue()) {
                        m28824a(f24720c, this.f24724g);
                        m28825a(C6600b.m28830a(f24720c).mo23909c());
                        MLog.m29111i("ucc", "active new config success");
                        if (this.f24725h != null && (onConfigStatusChangedListener = this.f24726i) != null) {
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
            if (!f24719b) {
                MLog.m29099d("ucc", "remote config disable");
            } else if (context == null) {
            } else {
                if (f24720c == null) {
                    f24720c = context.getApplicationContext();
                }
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m29099d("ucc", "can not be called in child process");
                } else if (this.f24725h == null) {
                    MLog.m29099d("ucc", "please set RemoteConfigSettings using UMRemoteConfig.getInstance().setConfigSettings");
                } else {
                    m28824a(f24720c, this.f24724g);
                    m28825a(C6600b.m28830a(f24720c).mo23909c());
                    ImprintHandler.getImprintService(f24720c).registImprintCallback("ucc", new UMImprintChangeCallback() { // from class: com.umeng.cconfig.UMRemoteConfig.1
                        {
                            UMRemoteConfig.this = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                        public final void onImprintValueChanged(String str, String str2) {
                            SharedPreferences m28839a;
                            try {
                                if (!"ucc".equals(str)) {
                                    return;
                                }
                                ULog.m29141i("jessie", "[imprint] key: " + str + " value: " + str2);
                                String[] split = str2.split("@");
                                PrecomputedText precomputedText = split[3];
                                if (TextUtils.isEmpty(precomputedText) || !SdkVersion.MINI_VERSION.equals(precomputedText)) {
                                    return;
                                }
                                String str3 = split[0];
                                if (TextUtils.isEmpty(str3) || (m28839a = C6602c.m28839a(UMRemoteConfig.f24720c)) == null) {
                                    return;
                                }
                                String string = m28839a.getString("cconfig_sp_last_request_time", "");
                                if (!TextUtils.isEmpty(string) && str3.equals(string)) {
                                    ULog.m29141i("jessie", "[imprint] newTimeStamp.equals(oldTimeStamp)");
                                    return;
                                }
                                SharedPreferences.Editor edit = m28839a.edit();
                                edit.putString("cconfig_sp_last_request_time", str3);
                                edit.commit();
                                JSONObject m28841a = C6607e.m28841a(UMRemoteConfig.f24720c);
                                if (m28841a == null) {
                                    return;
                                }
                                try {
                                    ULog.m29141i("jessie", "[imprint] send request. body: " + m28841a.toString());
                                    C6611c.m28845a(new RunnableC6610b("https://ucc.umeng.com/v1/fetch", m28841a));
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                ULog.m29135e("jessie", "[imprint] fail");
                            }
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void setConfigSettings(RemoteConfigSettings remoteConfigSettings) {
        if (!f24719b) {
            MLog.m29099d("ucc", "remote config disable");
            return;
        }
        if (remoteConfigSettings != null) {
            this.f24725h = remoteConfigSettings;
        }
    }

    public synchronized void setDefaults(int i) {
        if (!f24719b) {
            MLog.m29099d("ucc", "remote config disable");
        } else {
            this.f24724g = i;
        }
    }

    public synchronized void setOnNewConfigfecthed(OnConfigStatusChangedListener onConfigStatusChangedListener) {
        if (!f24719b) {
            MLog.m29099d("ucc", "remote config disable");
            return;
        }
        if (onConfigStatusChangedListener != null) {
            this.f24726i = onConfigStatusChangedListener;
        }
    }
}
