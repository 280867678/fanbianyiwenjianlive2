package com.tencent.connect.auth;

import android.annotation.TargetApi;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.connect.common.Constants;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.utils.C4233d;
import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.C4244k;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: classes.dex */
public class QQToken {
    public static final int AUTH_QQ = 2;
    public static final int AUTH_QZONE = 3;
    public static final int AUTH_WEB = 1;

    /* renamed from: f */
    private static SharedPreferences f18674f;

    /* renamed from: a */
    private String f18675a;

    /* renamed from: b */
    private String f18676b;

    /* renamed from: c */
    private String f18677c;

    /* renamed from: d */
    private int f18678d = 1;

    /* renamed from: e */
    private long f18679e = -1;

    public QQToken(String str) {
        this.f18675a = str;
    }

    public boolean isSessionValid() {
        return this.f18676b != null && System.currentTimeMillis() < this.f18679e;
    }

    public String getAppId() {
        return this.f18675a;
    }

    public void setAppId(String str) {
        this.f18675a = str;
    }

    public String getAccessToken() {
        return this.f18676b;
    }

    public void setAccessToken(String str, String str2) throws NumberFormatException {
        this.f18676b = str;
        this.f18679e = 0L;
        if (str2 != null) {
            this.f18679e = System.currentTimeMillis() + (Long.parseLong(str2) * 1000);
        }
    }

    public String getOpenId() {
        return this.f18677c;
    }

    public void setOpenId(String str) {
        this.f18677c = str;
    }

    public int getAuthSource() {
        return this.f18678d;
    }

    public void setAuthSource(int i) {
        this.f18678d = i;
    }

    public long getExpireTimeInSecond() {
        return this.f18679e;
    }

    public void saveSession(JSONObject jSONObject) {
        try {
            m5779a(this.f18675a, jSONObject);
        } catch (Exception e) {
            C4195f.m5591c("QQToken", "login saveSession" + e.toString());
        }
    }

    public JSONObject loadSession(String str) {
        try {
            return m5780a(str);
        } catch (Exception e) {
            C4195f.m5591c("QQToken", "login loadSession" + e.toString());
            return null;
        }
    }

    @TargetApi(11)
    /* renamed from: a */
    private static synchronized SharedPreferences m5781a() {
        SharedPreferences sharedPreferences;
        synchronized (QQToken.class) {
            if (f18674f == null) {
                f18674f = C4234e.m5503a().getSharedPreferences("token_info_file", 0);
            }
            sharedPreferences = f18674f;
        }
        return sharedPreferences;
    }

    /* renamed from: a */
    private static synchronized JSONObject m5780a(String str) {
        synchronized (QQToken.class) {
            if (C4234e.m5503a() == null) {
                C4195f.m5591c("QQToken", "loadJsonPreference context null");
                return null;
            } else if (str == null) {
                return null;
            } else {
                String string = m5781a().getString(Base64.encodeToString(C4244k.m5435i(str), 2), null);
                if (string == null) {
                    C4195f.m5591c("QQToken", "loadJsonPreference encoded value null");
                    return null;
                }
                try {
                    return new JSONObject(C4233d.m5504b(string, "asdfghjk"));
                } catch (Exception e) {
                    C4195f.m5591c("QQToken", "loadJsonPreference decode" + e.toString());
                    return null;
                }
            }
        }
    }

    /* renamed from: a */
    private static synchronized void m5779a(String str, JSONObject jSONObject) {
        synchronized (QQToken.class) {
            if (C4234e.m5503a() == null) {
                C4195f.m5591c("QQToken", "saveJsonPreference context null");
            } else if (str != null && jSONObject != null) {
                try {
                    String string = jSONObject.getString(Constants.PARAM_EXPIRES_IN);
                    if (!TextUtils.isEmpty(string)) {
                        jSONObject.put(Constants.PARAM_EXPIRES_TIME, System.currentTimeMillis() + (Long.parseLong(string) * 1000));
                        String encodeToString = Base64.encodeToString(C4244k.m5435i(str), 2);
                        String a = C4233d.m5505a(jSONObject.toString(), "asdfghjk");
                        if (!(encodeToString == null || a == null)) {
                            m5781a().edit().putString(encodeToString, a).commit();
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }
}
