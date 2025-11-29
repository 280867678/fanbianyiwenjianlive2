package com.taobao.gcanvas.util;

import android.util.Log;
import com.taobao.gcanvas.GCanvas;
import kbuild.autoconf;
import org.json.JSONArray;
import org.json.JSONException;

public class GCanvasHelper {
    public static JSONArray argsToJsonArray(String str, String str2) {
        try {
            if (str2.equals("{}")) {
                return new JSONArray();
            }
            if (str2.startsWith("\"") && str2.endsWith("\"")) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str2.substring(1, str2.length() - 1));
                return jSONArray;
            } else if (!str.equals("render") || !str2.startsWith("[\"")) {
                return new JSONArray(str2);
            } else {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(str2.substring(2, str2.length() - 2));
                return jSONArray2;
            }
        } catch (JSONException unused) {
            Log.w("GCANVAS", "fail to parse params:" + str2);
            return new JSONArray();
        }
    }

    public static GCanvas.ViewMode parseViewModeString(String str) {
        if (str == null) {
            return GCanvas.DEFAULT_VIEW_MODE;
        }
        if (str.equals("hybrid")) {
            return GCanvas.ViewMode.HYBRID_MODE;
        }
        if (str.equals(autoconf.CONFIG_BUILD_CONFIG_NAME)) {
            return GCanvas.DEFAULT_VIEW_MODE;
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
        GLog.w(GLog.TAG, "cannot parse the view mode, mode:" + str);
        return GCanvas.DEFAULT_VIEW_MODE;
    }
}
