package com.taobao.gcanvas.util;

import com.taobao.gcanvas.GCanvas;
import com.taobao.gcanvas.GCanvas.ViewMode;

public class GCanvasHelper {
    public static org.json.JSONArray argsToJsonArray(java.lang.String r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "\"";
        r1 = "{}";	 Catch:{ JSONException -> 0x0058 }
        r1 = r3.equals(r1);	 Catch:{ JSONException -> 0x0058 }
        if (r1 == 0) goto L_0x0010;	 Catch:{ JSONException -> 0x0058 }
    L_0x000a:
        r2 = new org.json.JSONArray;	 Catch:{ JSONException -> 0x0058 }
        r2.<init>();	 Catch:{ JSONException -> 0x0058 }
        goto L_0x0073;	 Catch:{ JSONException -> 0x0058 }
    L_0x0010:
        r1 = r3.startsWith(r0);	 Catch:{ JSONException -> 0x0058 }
        if (r1 == 0) goto L_0x002f;	 Catch:{ JSONException -> 0x0058 }
    L_0x0016:
        r0 = r3.endsWith(r0);	 Catch:{ JSONException -> 0x0058 }
        if (r0 == 0) goto L_0x002f;	 Catch:{ JSONException -> 0x0058 }
    L_0x001c:
        r2 = new org.json.JSONArray;	 Catch:{ JSONException -> 0x0058 }
        r2.<init>();	 Catch:{ JSONException -> 0x0058 }
        r0 = r3.length();	 Catch:{ JSONException -> 0x0058 }
        r1 = 1;	 Catch:{ JSONException -> 0x0058 }
        r0 = r0 - r1;	 Catch:{ JSONException -> 0x0058 }
        r0 = r3.substring(r1, r0);	 Catch:{ JSONException -> 0x0058 }
        r2.put(r0);	 Catch:{ JSONException -> 0x0058 }
        goto L_0x0073;	 Catch:{ JSONException -> 0x0058 }
    L_0x002f:
        r0 = "render";	 Catch:{ JSONException -> 0x0058 }
        r2 = r2.equals(r0);	 Catch:{ JSONException -> 0x0058 }
        if (r2 == 0) goto L_0x0052;	 Catch:{ JSONException -> 0x0058 }
    L_0x0037:
        r2 = "[\"";	 Catch:{ JSONException -> 0x0058 }
        r2 = r3.startsWith(r2);	 Catch:{ JSONException -> 0x0058 }
        if (r2 == 0) goto L_0x0052;	 Catch:{ JSONException -> 0x0058 }
    L_0x003f:
        r2 = new org.json.JSONArray;	 Catch:{ JSONException -> 0x0058 }
        r2.<init>();	 Catch:{ JSONException -> 0x0058 }
        r0 = r3.length();	 Catch:{ JSONException -> 0x0058 }
        r1 = 2;	 Catch:{ JSONException -> 0x0058 }
        r0 = r0 - r1;	 Catch:{ JSONException -> 0x0058 }
        r0 = r3.substring(r1, r0);	 Catch:{ JSONException -> 0x0058 }
        r2.put(r0);	 Catch:{ JSONException -> 0x0058 }
        goto L_0x0073;	 Catch:{ JSONException -> 0x0058 }
    L_0x0052:
        r2 = new org.json.JSONArray;	 Catch:{ JSONException -> 0x0058 }
        r2.<init>(r3);	 Catch:{ JSONException -> 0x0058 }
        goto L_0x0073;
    L_0x0058:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r0 = "fail to parse params:";
        r2.append(r0);
        r2.append(r3);
        r2 = r2.toString();
        r3 = "GCANVAS";
        android.util.Log.w(r3, r2);
        r2 = new org.json.JSONArray;
        r2.<init>();
    L_0x0073:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.util.GCanvasHelper.argsToJsonArray(java.lang.String, java.lang.String):org.json.JSONArray");
    }

    public static ViewMode parseViewModeString(String str) {
        if (str == null) {
            return GCanvas.DEFAULT_VIEW_MODE;
        }
        if (str.equals("hybrid")) {
            return ViewMode.HYBRID_MODE;
        }
        if (str.equals("default")) {
            return GCanvas.DEFAULT_VIEW_MODE;
        }
        if (str.equals("canvas")) {
            return ViewMode.SINGLE_CANVAS_MODE;
        }
        if (str.equals("switch")) {
            return ViewMode.SWITCH_MODE;
        }
        if (str.equals("float")) {
            return ViewMode.FLOAT_HYBRID_MODE;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("cannot parse the view mode, mode:");
        stringBuilder.append(str);
        GLog.w(GLog.TAG, stringBuilder.toString());
        return GCanvas.DEFAULT_VIEW_MODE;
    }
}
