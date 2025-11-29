package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ˏˏ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0196 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject f593;

    /* renamed from: ʼ  reason: contains not printable characters */
    public int f594;

    public C0196(Context context, int i, String str, boolean z) {
        if (!Engine.loadSuccess || !z) {
            return;
        }
        try {
            String pqr = Engine.getInstance(context).pqr(Integer.valueOf(C0102.f78).intValue(), 0, i, str);
            if (TextUtils.isEmpty(pqr)) {
                return;
            }
            this.f593 = new JSONObject(pqr);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static boolean m2123(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 23) {
                return true;
            }
            return C0077.m1493(context, C0077.f45) != -1;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m2124() {
        return this.f594;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m2125(String str) {
        JSONObject jSONObject = this.f593;
        if (jSONObject != null) {
            try {
                return jSONObject.getString(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONObject m2126() {
        return this.f593;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bd, code lost:
        if (r7 != null) goto L39;
     */
    /* renamed from: ʽ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m2127() {
        LineNumberReader lineNumberReader;
        InputStreamReader inputStreamReader;
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = new StringBuilder();
        this.f594 = 0;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(C0078.m1496("2afcabd3eda8ae", "077f")).getInputStream());
            try {
                lineNumberReader = new LineNumberReader(inputStreamReader);
                try {
                    int i = 0;
                    for (String readLine = lineNumberReader.readLine(); !TextUtils.isEmpty(readLine); readLine = lineNumberReader.readLine()) {
                        if (readLine.contains("]:")) {
                            String[] split = readLine.split("]:");
                            if (split.length == 2) {
                                String trim = split[0].trim();
                                String trim2 = split[1].trim();
                                if (trim.length() > 2 && trim2.length() > 2) {
                                    String substring = trim.substring(1);
                                    String substring2 = trim2.substring(1, trim2.length() - 1);
                                    if (substring.startsWith("init.svc.") && (substring2.equals("stopped") || substring2.equals("running"))) {
                                        sb.append(substring.replace("init.svc.", ""));
                                    }
                                    jSONObject.put(substring, substring2);
                                }
                            }
                        }
                        i++;
                        if (i > 1300) {
                            break;
                        }
                    }
                    if (jSONObject.length() > 10) {
                        jSONObject.put(C0171.f410, jSONObject.length());
                    }
                    try {
                        inputStreamReader.close();
                    } catch (Throwable unused) {
                        try {
                            lineNumberReader.close();
                        } catch (IOException unused2) {
                        }
                        if (jSONObject.length() <= 10) {
                            return null;
                        }
                        return jSONObject;
                    }
                } catch (Throwable unused3) {
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (Throwable unused4) {
                        }
                    }
                }
            } catch (Throwable unused5) {
                lineNumberReader = null;
            }
        } catch (Throwable unused6) {
            lineNumberReader = null;
            inputStreamReader = null;
        }
    }
}
