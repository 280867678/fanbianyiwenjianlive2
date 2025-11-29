package com.taobao.gcanvas.p348b;

import android.util.Log;
import com.taobao.gcanvas.GCanvas;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: com.taobao.gcanvas.b.b */
/* loaded from: classes5.dex */
public class C12117b {
    /* renamed from: a */
    public static JSONArray m31278a(String str, String str2) {
        JSONArray jSONArray;
        try {
            if (str2.equals("{}")) {
                jSONArray = new JSONArray();
            } else if (str2.startsWith("\"") && str2.endsWith("\"")) {
                jSONArray = new JSONArray();
                jSONArray.put(str2.substring(1, str2.length() - 1));
            } else if (!str.equals("render") || !str2.startsWith("[\"")) {
                jSONArray = new JSONArray(str2);
            } else {
                jSONArray = new JSONArray();
                jSONArray.put(str2.substring(2, str2.length() - 2));
            }
            return jSONArray;
        } catch (JSONException unused) {
            Log.w("GCANVAS", "fail to parse params:" + str2);
            return new JSONArray();
        }
    }

    /* renamed from: a */
    public static GCanvas.ViewMode m31279a(String str) {
        if (str == null) {
            return GCanvas.f41062a;
        }
        if (str.equals("hybrid")) {
            return GCanvas.ViewMode.HYBRID_MODE;
        }
        if (str.equals("default")) {
            return GCanvas.f41062a;
        }
        if (str.equals("canvas")) {
            return GCanvas.ViewMode.SINGLE_CANVAS_MODE;
        }
        if (str.equals("switch")) {
            return GCanvas.ViewMode.SWITCH_MODE;
        }
        if (str.equals("float")) {
            return GCanvas.ViewMode.FLOAT_HYBRID_MODE;
        }
        C12118c.m31263e(C12118c.f41128a, "cannot parse the view mode, mode:" + str);
        return GCanvas.f41062a;
    }
}
