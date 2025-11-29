package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;
import com.youdao.sdk.ydtranslate.WebExplain;
import e.x.a.a.b;
import e.x.a.a.c;
import e.x.a.a.d;
import e.x.a.a.i;
import e.x.a.b.f;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class g {
    public static void a(String str, TranslateListener translateListener, TranslateParameters translateParameters, Context context, String str2) {
        HashMap hashMap = new HashMap();
        String[] c2 = b.c(translateParameters.paramString(context, str));
        hashMap.put("s", c2[0]);
        hashMap.put("et", c2[1]);
        String str3 = (i.c() ? "http://openapi-sg.youdao.com" : "http://openapi.youdao.com") + "/openapi?";
        if (translateParameters.getFrom() == Language.INDO || translateParameters.getTo() == Language.INDO) {
            str3 = "http://fanyi-test.youdao.com/translate_a?q=" + URLEncoder.encode(str) + "&from=" + translateParameters.getFrom().getCode() + "&to=" + translateParameters.getTo().getCode();
        }
        c.a(str3, hashMap, new h(str, translateListener, str2), translateParameters.getTimeout());
    }

    public static Translate a(String str, String str2) {
        Translate translate = new Translate();
        try {
            JSONObject jSONObject = new JSONObject(str);
            translate.setTranslations(d.b(jSONObject, "translation"));
            translate.setErrorCode(d.a(jSONObject, "errorCode", TranslateErrorCode.JSON_PARSE_ERROR.getCode()));
            translate.setQuery(d.a(jSONObject, "query", str2));
            JSONObject a2 = d.a(jSONObject, "webdict");
            if (a2 != null) {
                translate.setDeeplink(d.a(a2, "url", ""));
            }
            JSONObject a3 = d.a(jSONObject, "dict");
            if (a3 != null) {
                translate.setDictDeeplink(d.a(a3, "url", ""));
            }
            String a4 = d.a(jSONObject, "l", "");
            if (!TextUtils.isEmpty(a4)) {
                String[] split = a4.split("2");
                if (split.length == 2) {
                    translate.setFrom(split[0]);
                    translate.setTo(split[1]);
                    Language language = Language.getLanguage(translate.getFrom());
                    Language language2 = Language.getLanguage(translate.getTo());
                    if (language != Language.CHINESE) {
                        translate.setLe(language.getVoiceCode());
                    } else if (language2 == Language.CHINESE) {
                        translate.setLe(Language.ENGLISH.getVoiceCode());
                    } else {
                        translate.setLe(language2.getVoiceCode());
                    }
                }
            }
            translate.setSpeakUrl(d.a(jSONObject, "speakUrl", ""));
            translate.setResultSpeakUrl(d.a(jSONObject, "tSpeakUrl", ""));
            if (!jSONObject.isNull("basic")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("basic");
                translate.setPhonetic(d.a(jSONObject2, "phonetic", ""));
                translate.setUkPhonetic(d.a(jSONObject2, "uk-phonetic", ""));
                translate.setUsPhonetic(d.a(jSONObject2, "us-phonetic", ""));
                translate.setUSSpeakUrl(d.a(jSONObject2, "us-speech", ""));
                translate.setUKSpeakUrl(d.a(jSONObject2, "uk-speech", ""));
                translate.setExplains(d.b(jSONObject2, "explains"));
            }
            if (!jSONObject.isNull("web")) {
                JSONArray jSONArray = jSONObject.getJSONArray("web");
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                    WebExplain webExplain = new WebExplain();
                    webExplain.setKey(d.a(jSONObject3, "key", ""));
                    webExplain.setMeans(d.b(jSONObject3, LitePalParser.ATTR_VALUE));
                    arrayList.add(webExplain);
                }
                translate.setWebExplains(arrayList);
            }
        } catch (Exception e2) {
            f.b("json parse error", e2);
        }
        return translate;
    }

    public static TranslateErrorCode a(int i2) {
        if (i2 == 1) {
            return TranslateErrorCode.HTTP_REQUEST_ERROR;
        }
        if (i2 == 100) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL;
        }
        if (i2 == 101) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_MUST;
        }
        if (i2 == 102) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_NOT_SPPORT_LANG;
        }
        if (i2 == 103) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_TEXT_TOO_LONG;
        }
        if (i2 == 104) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_VER_NOT_SUPPORTED;
        }
        if (i2 == 105) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_SIGN_NOT_SUPPORTED;
        }
        if (i2 == 106) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_RESPONSE;
        }
        if (i2 == 107) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_ENCRYPT;
        }
        if (i2 == 108) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_KEY_INVALID;
        }
        if (i2 == 109) {
            return TranslateErrorCode.INVALID_BATCH_LOG;
        }
        if (i2 == 110) {
            return TranslateErrorCode.INVALID_INSTANCE_KEY;
        }
        if (i2 == 111) {
            return TranslateErrorCode.INVALID_DEVELOPERID;
        }
        if (i2 == 112) {
            return TranslateErrorCode.INVALID_PRODUCTID;
        }
        if (i2 == 113) {
            return TranslateErrorCode.INVALID_TEXTS_INPUT;
        }
        if (i2 == 201) {
            return TranslateErrorCode.INPUT_DECRYPTION_ERROR;
        }
        if (i2 == 202) {
            return TranslateErrorCode.INPUT_DECRYPTION_ERROR_SIGN;
        }
        if (i2 == 203) {
            return TranslateErrorCode.INVALID_IP;
        }
        if (i2 == 301) {
            return TranslateErrorCode.SERVER_LOOKUP_DICT_ERROR;
        }
        if (i2 == 302) {
            return TranslateErrorCode.SERVER_LOOKUP_MINORITY_ERROR;
        }
        if (i2 == 303) {
            return TranslateErrorCode.SERVER_LOOKUP_ERROR;
        }
        if (i2 == 401) {
            return TranslateErrorCode.ACCOUNT_OVERDUE_BILL;
        }
        if (i2 == 411) {
            return TranslateErrorCode.TRANS_MAX_QUERY_COUNT_ERROR;
        }
        if (i2 == 412) {
            return TranslateErrorCode.TRANS_MAX_QUERY_LENGTH_ERROR;
        }
        if (i2 == 2003) {
            return TranslateErrorCode.TRANS_LANGUAGE_ERROR;
        }
        if (i2 == 2004) {
            return TranslateErrorCode.TRANS_CHARACTER_ERROR;
        }
        return TranslateErrorCode.UN_SPECIFIC_ERROR;
    }
}
