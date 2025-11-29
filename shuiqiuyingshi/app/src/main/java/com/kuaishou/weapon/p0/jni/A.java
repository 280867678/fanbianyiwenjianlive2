package com.kuaishou.weapon.p0.jni;

import android.content.Context;
import com.kuaishou.weapon.p0.C0161;
import com.kuaishou.weapon.p0.C0179;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public class A {
    public static int flag;
    public static JSONArray jsonObject;

    public A(Context context, int i) {
        flag = i;
        if (Engine.loadSuccess) {
            Engine.getInstance(context).qrs();
        } else {
            setA(context);
        }
    }

    public static String getE(String str) {
        try {
            C0161 m1792 = C0161.m1792();
            if (m1792 == null) {
                return null;
            }
            return m1792.m1795(str, "");
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONArray getJsonObject() {
        return jsonObject;
    }

    public static void setA(Context context) {
        if (context != null) {
            jsonObject = new C0179(context).m1895(flag);
        }
    }

    public static void setE(String str, String str2) {
        try {
            C0161 m1792 = C0161.m1792();
            if (m1792 == null) {
                return;
            }
            m1792.m1801(str, str2);
        } catch (Exception unused) {
        }
    }

    public static void setJsonObject(JSONArray jSONArray) {
        jsonObject = jSONArray;
    }
}
