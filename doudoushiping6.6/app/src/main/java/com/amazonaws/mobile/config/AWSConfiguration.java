package com.amazonaws.mobile.config;

import android.content.Context;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.Scanner;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AWSConfiguration {

    /* renamed from: a */
    private static final String f6882a = "Default";

    /* renamed from: b */
    private static final String f6883b = "awsconfiguration";

    /* renamed from: c */
    private JSONObject f6884c;

    /* renamed from: d */
    private String f6885d;

    public AWSConfiguration(JSONObject jSONObject) {
        this(jSONObject, f6882a);
    }

    public AWSConfiguration(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            this.f6885d = str;
            this.f6884c = jSONObject;
            return;
        }
        throw new IllegalArgumentException("JSONObject cannot be null.");
    }

    public AWSConfiguration(Context context) {
        this(context, m65306a(context));
    }

    /* renamed from: a */
    private static int m65306a(Context context) {
        try {
            return context.getResources().getIdentifier(f6883b, ShareConstants.DEXMODE_RAW, context.getPackageName());
        } catch (Exception e) {
            throw new RuntimeException("Failed to read awsconfiguration.json please check that it is correctly formed.", e);
        }
    }

    public AWSConfiguration(Context context, int i) {
        this(context, i, f6882a);
    }

    public AWSConfiguration(Context context, int i, String str) {
        this.f6885d = str;
        m65305a(context, i);
    }

    /* renamed from: a */
    private void m65305a(Context context, int i) {
        try {
            Scanner scanner = new Scanner(context.getResources().openRawResource(i));
            StringBuilder sb = new StringBuilder();
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine());
            }
            scanner.close();
            this.f6884c = new JSONObject(sb.toString());
        } catch (Exception e) {
            throw new RuntimeException("Failed to read awsconfiguration.json please check that it is correctly formed.", e);
        }
    }

    /* renamed from: a */
    public JSONObject m65304a(String str) {
        try {
            JSONObject jSONObject = this.f6884c.getJSONObject(str);
            if (jSONObject.has(this.f6885d)) {
                jSONObject = jSONObject.getJSONObject(this.f6885d);
            }
            return new JSONObject(jSONObject.toString());
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m65307a() {
        try {
            return this.f6884c.getString("UserAgent");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* renamed from: b */
    public void m65302b(String str) {
        this.f6885d = str;
    }

    /* renamed from: b */
    public String m65303b() {
        return this.f6885d;
    }

    public String toString() {
        return this.f6884c.toString();
    }
}
