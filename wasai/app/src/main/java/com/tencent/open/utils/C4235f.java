package com.tencent.open.utils;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.huawei.hms.aaid.HmsInstanceId;
import com.tencent.connect.common.Constants;
import com.tencent.open.p413a.C4195f;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.f */
/* loaded from: classes.dex */
public class C4235f {

    /* renamed from: a */
    private static Map<String, C4235f> f18994a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    private static String f18995b = null;

    /* renamed from: c */
    private Context f18996c;

    /* renamed from: d */
    private String f18997d;

    /* renamed from: e */
    private JSONObject f18998e = null;

    /* renamed from: f */
    private long f18999f = 0;

    /* renamed from: g */
    private int f19000g = 0;

    /* renamed from: h */
    private boolean f19001h = true;

    /* renamed from: a */
    public static C4235f m5498a(Context context, String str) {
        C4235f fVar;
        synchronized (f18994a) {
            C4195f.m5597a("openSDK_LOG.OpenConfig", "getInstance begin");
            if (str != null) {
                f18995b = str;
            }
            if (str == null) {
                str = f18995b != null ? f18995b : "0";
            }
            fVar = f18994a.get(str);
            if (fVar == null) {
                fVar = new C4235f(context, str);
                f18994a.put(str, fVar);
            }
            C4195f.m5597a("openSDK_LOG.OpenConfig", "getInstance end");
        }
        return fVar;
    }

    private C4235f(Context context, String str) {
        this.f18996c = null;
        this.f18997d = null;
        this.f18996c = context.getApplicationContext();
        this.f18997d = str;
        m5499a();
        m5491b();
    }

    /* renamed from: a */
    private void m5499a() {
        try {
            this.f18998e = new JSONObject(m5488c("com.tencent.open.config.json"));
        } catch (JSONException unused) {
            this.f18998e = new JSONObject();
        }
    }

    /* renamed from: c */
    private String m5488c(String str) {
        InputStream inputStream;
        String str2;
        String str3 = "";
        try {
            try {
                if (this.f18997d != null) {
                    str2 = str + "." + this.f18997d;
                } else {
                    str2 = str;
                }
                inputStream = this.f18996c.openFileInput(str2);
            } catch (IOException e) {
                e.printStackTrace();
                return str3;
            }
        } catch (FileNotFoundException unused) {
            inputStream = this.f18996c.getAssets().open(str);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("UTF-8")));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            try {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        stringBuffer.append(readLine);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                    inputStream.close();
                    bufferedReader.close();
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    bufferedReader.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                throw th;
            }
        }
        str3 = stringBuffer.toString();
        inputStream.close();
        bufferedReader.close();
        return str3;
    }

    /* renamed from: a */
    private void m5493a(String str, String str2) {
        try {
            if (this.f18997d != null) {
                str = str + "." + this.f18997d;
            }
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.f18996c.openFileOutput(str, 0), Charset.forName("UTF-8"));
            outputStreamWriter.write(str2);
            outputStreamWriter.flush();
            outputStreamWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [com.tencent.open.utils.f$1] */
    /* renamed from: b */
    private void m5491b() {
        if (this.f19000g != 0) {
            m5487d("update thread is running, return");
            return;
        }
        this.f19000g = 1;
        final Bundle bundle = new Bundle();
        bundle.putString("appid", this.f18997d);
        bundle.putString("appid_for_getting_config", this.f18997d);
        bundle.putString("status_os", Build.VERSION.RELEASE);
        bundle.putString("status_machine", Build.MODEL);
        bundle.putString("status_version", Build.VERSION.SDK);
        bundle.putString("sdkv", Constants.SDK_VERSION);
        bundle.putString("sdkp", HmsInstanceId.f15345a);
        new Thread() { // from class: com.tencent.open.utils.f.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    C4235f.this.m5492a(C4244k.m5445d(HttpUtils.openUrl2(C4235f.this.f18996c, "http://cgi.connect.qq.com/qqconnectopen/openapi/policy_conf", "GET", bundle).f19023a));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C4235f.this.f19000g = 0;
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5492a(JSONObject jSONObject) {
        m5487d("cgi back, do update");
        this.f18998e = jSONObject;
        m5493a("com.tencent.open.config.json", jSONObject.toString());
        this.f18999f = SystemClock.elapsedRealtime();
    }

    /* renamed from: c */
    private void m5489c() {
        int optInt = this.f18998e.optInt("Common_frequency");
        if (optInt == 0) {
            optInt = 1;
        }
        if (SystemClock.elapsedRealtime() - this.f18999f >= optInt * 3600000) {
            m5491b();
        }
    }

    /* renamed from: a */
    public int m5494a(String str) {
        m5487d("get " + str);
        m5489c();
        return this.f18998e.optInt(str);
    }

    /* renamed from: b */
    public boolean m5490b(String str) {
        m5487d("get " + str);
        m5489c();
        Object opt = this.f18998e.opt(str);
        if (opt == null) {
            return false;
        }
        if (opt instanceof Integer) {
            return !opt.equals(0);
        }
        if (opt instanceof Boolean) {
            return ((Boolean) opt).booleanValue();
        }
        return false;
    }

    /* renamed from: d */
    private void m5487d(String str) {
        if (this.f19001h) {
            C4195f.m5597a("openSDK_LOG.OpenConfig", str + "; appid: " + this.f18997d);
        }
    }
}
