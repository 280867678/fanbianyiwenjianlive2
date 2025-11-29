package com.umeng.cconfig;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.PrecomputedText;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6890e;
import com.umeng.cconfig.listener.OnConfigStatusChangedListener;
import com.umeng.cconfig.p387a.C6969b;
import com.umeng.cconfig.p387a.C6971c;
import com.umeng.cconfig.p388b.C6974c;
import com.umeng.cconfig.p388b.C6975d;
import com.umeng.cconfig.p388b.C6976e;
import com.umeng.cconfig.p389c.C6980c;
import com.umeng.cconfig.p389c.RunnableC6979b;
import com.umeng.cconfig.p390d.RunnableC6981a;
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

/* loaded from: classes2.dex */
public class UMRemoteConfig {

    /* renamed from: g */
    private int f28328g;

    /* renamed from: h */
    private RemoteConfigSettings f28329h;

    /* renamed from: i */
    private OnConfigStatusChangedListener f28330i;

    /* renamed from: j */
    private final ReadWriteLock f28331j;

    /* renamed from: a */
    public static final Pattern f28322a = Pattern.compile("^[a-zA-Z_][a-zA-Z0-9_]{1,255}");

    /* renamed from: c */
    private static Context f28324c = null;

    /* renamed from: d */
    private static Map<String, C6974c> f28325d = new HashMap();

    /* renamed from: e */
    private static Map<String, C6974c> f28326e = new HashMap();

    /* renamed from: f */
    private static Map<String, String> f28327f = new HashMap();

    /* renamed from: b */
    public static boolean f28323b = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.cconfig.UMRemoteConfig$a */
    /* loaded from: classes2.dex */
    public static class C6966a {

        /* renamed from: a */
        private static final UMRemoteConfig f28333a = new UMRemoteConfig((byte) 0);
    }

    private UMRemoteConfig() {
        this.f28331j = new ReentrantReadWriteLock(true);
    }

    /* synthetic */ UMRemoteConfig(byte b) {
        this();
    }

    /* renamed from: a */
    private void m3569a(Context context, int i) {
        if (context == null || i <= 0) {
            return;
        }
        try {
            try {
                try {
                    this.f28331j.writeLock().lock();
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
                                if (f28322a.matcher(str2.trim()).matches()) {
                                    f28327f.put(str2, str3);
                                    C6974c c6974c = new C6974c();
                                    c6974c.f28382a = str2;
                                    c6974c.f28383b = str3;
                                    f28326e.put(str2, c6974c);
                                    str2 = null;
                                    str3 = null;
                                }
                                if (f28327f.size() > 1000) {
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
                    this.f28331j.writeLock().unlock();
                } catch (XmlPullParserException unused) {
                    ULog.m3260e("jessie", "[xmlLoad] xml load fail");
                    this.f28331j.writeLock().unlock();
                }
            } catch (IOException unused2) {
                ULog.m3260e("jessie", "[xmlLoad] xml load fail");
                this.f28331j.writeLock().unlock();
            }
        } catch (Exception unused3) {
            ULog.m3260e("jessie", "[xmlLoad] xml load fail");
        }
    }

    /* renamed from: a */
    private void m3568a(C6975d c6975d) {
        if (c6975d != null) {
            String str = c6975d.f28387b;
            try {
                try {
                    this.f28331j.writeLock().lock();
                    if (!TextUtils.isEmpty(str)) {
                        JSONArray jSONArray = new JSONArray(str);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = new JSONObject(jSONArray.getString(i));
                            try {
                                String str2 = "";
                                C6974c c6974c = new C6974c();
                                if (jSONObject.has("k")) {
                                    str2 = jSONObject.getString("k");
                                    c6974c.f28382a = str2;
                                }
                                if (jSONObject.has(C6817am.f26895aE)) {
                                    c6974c.f28383b = jSONObject.getString(C6817am.f26895aE);
                                }
                                if (jSONObject.has("e")) {
                                    c6974c.f28384c = jSONObject.getString("e");
                                }
                                if (jSONObject.has("g")) {
                                    c6974c.f28385d = jSONObject.getString("g");
                                }
                                if (!TextUtils.isEmpty(str2)) {
                                    f28326e.put(jSONObject.getString("k"), c6974c);
                                }
                            } catch (Exception unused) {
                                ULog.m3260e("jessie", "[active] new config active false");
                            }
                        }
                    }
                    f28325d.clear();
                    f28325d.putAll(f28326e);
                    f28326e.clear();
                    ULog.m3254i("jessie", "[active] new config active success i");
                } catch (Exception unused2) {
                    ULog.m3260e("jessie", "[active] new config active false");
                }
            } finally {
                this.f28331j.writeLock().unlock();
            }
        } else {
            try {
                this.f28331j.writeLock().lock();
                f28325d.clear();
                f28325d.putAll(f28326e);
                f28326e.clear();
                ULog.m3257i("[active] new config active success ii");
            } catch (Exception unused3) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static UMRemoteConfig getInstance() {
        return C6966a.f28333a;
    }

    public static String getVersion() {
        return "1.0.0";
    }

    public void activeFetchConfig() {
        if (!f28323b) {
            MLog.m3296d("ucc", "remote config disable");
            return;
        }
        Context context = f28324c;
        if (context == null) {
            MLog.m3296d("ucc", "UMRemoteConfig did not init");
        } else if (!UMUtils.isMainProgress(context)) {
            MLog.m3296d("ucc", "can not be called in child process");
        } else {
            try {
                new RunnableC6981a(f28324c).run();
            } catch (Exception unused) {
            }
        }
    }

    public String getConfigValue(String str) {
        String str2 = null;
        if (!f28323b) {
            MLog.m3296d("ucc", "remote config disable");
            return null;
        }
        Context context = f28324c;
        if (context == null) {
            MLog.m3296d("ucc", "UMRemoteConfig did not init");
            return null;
        } else if (!UMUtils.isMainProgress(context)) {
            MLog.m3296d("ucc", "can not be called in child process");
            return null;
        } else {
            try {
                this.f28331j.readLock().lock();
                C6974c c6974c = f28325d.get(str);
                if (c6974c != null) {
                    str2 = c6974c.f28383b;
                    if (!TextUtils.isEmpty(c6974c.f28385d)) {
                        JSONArray m3552a = C6976e.m3552a(c6974c, f28324c);
                        ULog.m3266d("jessie", "[ablog] ablog params : " + m3552a.toString());
                        C6980c.m3548a(new RunnableC6979b("https://pslog.umeng.com/ablog", m3552a));
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f28331j.readLock().unlock();
                throw th;
            }
            this.f28331j.readLock().unlock();
            return str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v38, types: [com.umeng.cconfig.a.b] */
    public void handlerMessage(int i, Object obj, String str) {
        SharedPreferences m3554a;
        OnConfigStatusChangedListener onConfigStatusChangedListener;
        C6969b isEmpty;
        try {
            if (i == 1) {
                String str2 = (String) obj;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    this.f28331j.writeLock().lock();
                    JSONObject jSONObject = new JSONObject(str2);
                    String str3 = "";
                    String string = jSONObject.has("cc") ? jSONObject.getString("cc") : str3;
                    if (jSONObject.has("ts")) {
                        str3 = jSONObject.getString("ts");
                    }
                    if (!TextUtils.isEmpty(string) && (isEmpty = TextUtils.isEmpty(str3)) == 0) {
                        try {
                            isEmpty = C6969b.m3562a(f28324c);
                            try {
                                try {
                                    isEmpty.m3563a();
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("__ts", str3);
                                    contentValues.put(C6890e.C6900d.C6901a.f27334d, string);
                                    contentValues.put("__a", "0");
                                    ULog.m3254i("jessie", "[DbManager] insert timeStamp: " + str3 + " content: " + string + " active: 0");
                                    isEmpty.f28339a.insert("__cc", null, contentValues);
                                    isEmpty.f28339a.setTransactionSuccessful();
                                    SQLiteDatabase sQLiteDatabase = isEmpty.f28339a;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th) {
                                    try {
                                        SQLiteDatabase sQLiteDatabase2 = isEmpty.f28339a;
                                        if (sQLiteDatabase2 != null) {
                                            sQLiteDatabase2.endTransaction();
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    isEmpty.m3560b();
                                    throw th;
                                }
                            } catch (SQLiteDatabaseCorruptException unused2) {
                                ULog.m3254i("jessie", "[DbManager] insert failed");
                                SQLiteDatabase sQLiteDatabase3 = isEmpty.f28339a;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.endTransaction();
                                }
                            } catch (Throwable unused3) {
                                SQLiteDatabase sQLiteDatabase4 = isEmpty.f28339a;
                                if (sQLiteDatabase4 != null) {
                                    sQLiteDatabase4.endTransaction();
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        isEmpty.m3560b();
                        C6969b.m3562a(f28324c).m3557d();
                        MLog.m3284i("ucc", "get new config success");
                        RemoteConfigSettings remoteConfigSettings = this.f28329h;
                        if (remoteConfigSettings != null) {
                            if (!remoteConfigSettings.isAutoUpdateModeEnabled()) {
                                OnConfigStatusChangedListener onConfigStatusChangedListener2 = this.f28330i;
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
                    this.f28331j.writeLock().lock();
                    if (TextUtils.isEmpty((String) obj) && !TextUtils.isEmpty(str) && (m3554a = C6971c.m3554a(f28324c)) != null) {
                        SharedPreferences.Editor edit = m3554a.edit();
                        edit.putString("abtest_sp_last_request_data", str);
                        edit.commit();
                    }
                } finally {
                }
            } else if (i != 3) {
            } else {
                try {
                    this.f28331j.writeLock().lock();
                    if (((Boolean) obj).booleanValue()) {
                        m3569a(f28324c, this.f28328g);
                        m3568a(C6969b.m3562a(f28324c).m3558c());
                        MLog.m3284i("ucc", "active new config success");
                        if (this.f28329h != null && (onConfigStatusChangedListener = this.f28330i) != null) {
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
            if (!f28323b) {
                MLog.m3296d("ucc", "remote config disable");
            } else if (context == null) {
            } else {
                if (f28324c == null) {
                    f28324c = context.getApplicationContext();
                }
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m3296d("ucc", "can not be called in child process");
                } else if (this.f28329h == null) {
                    MLog.m3296d("ucc", "please set RemoteConfigSettings using UMRemoteConfig.getInstance().setConfigSettings");
                } else {
                    m3569a(f28324c, this.f28328g);
                    m3568a(C6969b.m3562a(f28324c).m3558c());
                    ImprintHandler.getImprintService(f28324c).registImprintCallback("ucc", new UMImprintChangeCallback() { // from class: com.umeng.cconfig.UMRemoteConfig.1
                        {
                            UMRemoteConfig.this = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                        public final void onImprintValueChanged(String str, String str2) {
                            SharedPreferences m3554a;
                            try {
                                if (!"ucc".equals(str)) {
                                    return;
                                }
                                ULog.m3254i("jessie", "[imprint] key: " + str + " value: " + str2);
                                String[] split = str2.split("@");
                                PrecomputedText precomputedText = split[3];
                                if (TextUtils.isEmpty(precomputedText) || !SdkVersion.MINI_VERSION.equals(precomputedText)) {
                                    return;
                                }
                                String str3 = split[0];
                                if (TextUtils.isEmpty(str3) || (m3554a = C6971c.m3554a(UMRemoteConfig.f28324c)) == null) {
                                    return;
                                }
                                String string = m3554a.getString("cconfig_sp_last_request_time", "");
                                if (!TextUtils.isEmpty(string) && str3.equals(string)) {
                                    ULog.m3254i("jessie", "[imprint] newTimeStamp.equals(oldTimeStamp)");
                                    return;
                                }
                                SharedPreferences.Editor edit = m3554a.edit();
                                edit.putString("cconfig_sp_last_request_time", str3);
                                edit.commit();
                                JSONObject m3553a = C6976e.m3553a(UMRemoteConfig.f28324c);
                                if (m3553a == null) {
                                    return;
                                }
                                try {
                                    ULog.m3254i("jessie", "[imprint] send request. body: " + m3553a.toString());
                                    C6980c.m3548a(new RunnableC6979b("https://ucc.umeng.com/v1/fetch", m3553a));
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                ULog.m3260e("jessie", "[imprint] fail");
                            }
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void setConfigSettings(RemoteConfigSettings remoteConfigSettings) {
        if (!f28323b) {
            MLog.m3296d("ucc", "remote config disable");
            return;
        }
        if (remoteConfigSettings != null) {
            this.f28329h = remoteConfigSettings;
        }
    }

    public synchronized void setDefaults(int i) {
        if (!f28323b) {
            MLog.m3296d("ucc", "remote config disable");
        } else {
            this.f28328g = i;
        }
    }

    public synchronized void setOnNewConfigfecthed(OnConfigStatusChangedListener onConfigStatusChangedListener) {
        if (!f28323b) {
            MLog.m3296d("ucc", "remote config disable");
            return;
        }
        if (onConfigStatusChangedListener != null) {
            this.f28330i = onConfigStatusChangedListener;
        }
    }
}
