package com.youdao.sdk.ydonlinetranslate.other;

import android.util.Log;
import com.seven.movie.commonres.utils.CommonUtils;
import com.youdao.sdk.ydonlinetranslate.OCRTranslateResult;
import com.youdao.sdk.ydonlinetranslate.Region;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.a */
/* loaded from: classes10.dex */
public class C8961a {
    /* renamed from: a */
    public static void m150a(OCRTranslateResult oCRTranslateResult) {
        try {
            JSONObject jSONObject = new JSONObject(oCRTranslateResult.getJson());
            oCRTranslateResult.setErrorCode(Integer.parseInt(jSONObject.getString("errorCode")));
            oCRTranslateResult.setFrom(jSONObject.getString("lanFrom"));
            oCRTranslateResult.setTo(jSONObject.getString("lanTo"));
            oCRTranslateResult.setOrientation(jSONObject.getString("orientation"));
            oCRTranslateResult.setTextAngle(jSONObject.getInt("textAngle"));
            JSONArray jSONArray = jSONObject.getJSONArray("resRegions");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                Region region = new Region();
                m149a(region, jSONObject2);
                oCRTranslateResult.getRegions().add(region);
            }
        } catch (Exception e) {
            Log.w("ocr parse", e);
        }
    }

    /* renamed from: a */
    private static void m149a(Region region, JSONObject jSONObject) {
        region.setBoundingBox(m148a(jSONObject.getString("boundingBox")));
        region.setContext(jSONObject.getString("context"));
        region.setTranContent(jSONObject.getString("tranContent"));
        region.setLinesCount(jSONObject.getInt("linesCount"));
        region.setLineheight(jSONObject.getInt("lineheight"));
    }

    /* renamed from: a */
    private static C8964d m148a(String str) {
        C8964d dVar = new C8964d();
        String[] split = str.split(CommonUtils.COMMA_STR);
        int parseInt = Integer.parseInt(split[0]);
        int parseInt2 = Integer.parseInt(split[1]);
        int parseInt3 = Integer.parseInt(split[2]);
        int parseInt4 = Integer.parseInt(split[3]);
        dVar.m144a(parseInt);
        dVar.m143b(parseInt2);
        dVar.m142c(parseInt3);
        dVar.m141d(parseInt4);
        return dVar;
    }
}
