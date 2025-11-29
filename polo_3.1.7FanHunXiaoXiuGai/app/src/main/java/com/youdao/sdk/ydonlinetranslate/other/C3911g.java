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
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p067e.p475x.p476a.p477a.C6103b;
import p067e.p475x.p476a.p477a.C6104c;
import p067e.p475x.p476a.p477a.C6106d;
import p067e.p475x.p476a.p477a.C6112i;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.g */
/* loaded from: classes2.dex */
public class C3911g {
    /* renamed from: a */
    public static void m11056a(String str, TranslateListener translateListener, TranslateParameters translateParameters, Context context, String str2) {
        HashMap hashMap = new HashMap();
        String[] c = C6103b.m828c(translateParameters.paramString(context, str));
        hashMap.put("s", c[0]);
        hashMap.put("et", c[1]);
        String str3 = (C6112i.m796c() ? "http://openapi-sg.youdao.com" : "http://openapi.youdao.com") + "/openapi?";
        if (translateParameters.getFrom() == Language.INDO || translateParameters.getTo() == Language.INDO) {
            str3 = "http://fanyi-test.youdao.com/translate_a?q=" + URLEncoder.encode(str) + "&from=" + translateParameters.getFrom().getCode() + "&to=" + translateParameters.getTo().getCode();
        }
        C6104c.m827a(str3, hashMap, new C3912h(str, translateListener, str2), translateParameters.getTimeout());
    }

    /* renamed from: a */
    public static Translate m11055a(String str, String str2) {
        Translate translate = new Translate();
        try {
            JSONObject jSONObject = new JSONObject(str);
            translate.setTranslations(C6106d.m823b(jSONObject, "translation"));
            translate.setErrorCode(C6106d.m825a(jSONObject, "errorCode", TranslateErrorCode.JSON_PARSE_ERROR.getCode()));
            translate.setQuery(C6106d.m824a(jSONObject, "query", str2));
            JSONObject a = C6106d.m826a(jSONObject, "webdict");
            if (a != null) {
                translate.setDeeplink(C6106d.m824a(a, "url", ""));
            }
            JSONObject a2 = C6106d.m826a(jSONObject, "dict");
            if (a2 != null) {
                translate.setDictDeeplink(C6106d.m824a(a2, "url", ""));
            }
            String a3 = C6106d.m824a(jSONObject, "l", "");
            if (!TextUtils.isEmpty(a3)) {
                String[] split = a3.split("2");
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
            translate.setSpeakUrl(C6106d.m824a(jSONObject, "speakUrl", ""));
            translate.setResultSpeakUrl(C6106d.m824a(jSONObject, "tSpeakUrl", ""));
            if (!jSONObject.isNull("basic")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("basic");
                translate.setPhonetic(C6106d.m824a(jSONObject2, "phonetic", ""));
                translate.setUkPhonetic(C6106d.m824a(jSONObject2, "uk-phonetic", ""));
                translate.setUsPhonetic(C6106d.m824a(jSONObject2, "us-phonetic", ""));
                translate.setUSSpeakUrl(C6106d.m824a(jSONObject2, "us-speech", ""));
                translate.setUKSpeakUrl(C6106d.m824a(jSONObject2, "uk-speech", ""));
                translate.setExplains(C6106d.m823b(jSONObject2, "explains"));
            }
            if (!jSONObject.isNull("web")) {
                JSONArray jSONArray = jSONObject.getJSONArray("web");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    WebExplain webExplain = new WebExplain();
                    webExplain.setKey(C6106d.m824a(jSONObject3, "key", ""));
                    webExplain.setMeans(C6106d.m823b(jSONObject3, LitePalParser.ATTR_VALUE));
                    arrayList.add(webExplain);
                }
                translate.setWebExplains(arrayList);
            }
        } catch (Exception e) {
            C6137f.m725b("json parse error", e);
        }
        return translate;
    }

    /* renamed from: a */
    public static TranslateErrorCode m11057a(int i) {
        if (i == 1) {
            return TranslateErrorCode.HTTP_REQUEST_ERROR;
        }
        if (i == 100) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL;
        }
        if (i == 101) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_MUST;
        }
        if (i == 102) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_NOT_SPPORT_LANG;
        }
        if (i == 103) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_TEXT_TOO_LONG;
        }
        if (i == 104) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_VER_NOT_SUPPORTED;
        }
        if (i == 105) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_SIGN_NOT_SUPPORTED;
        }
        if (i == 106) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_RESPONSE;
        }
        if (i == 107) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_ENCRYPT;
        }
        if (i == 108) {
            return TranslateErrorCode.INPUT_PARAM_ILLEGAL_KEY_INVALID;
        }
        if (i == 109) {
            return TranslateErrorCode.INVALID_BATCH_LOG;
        }
        if (i == 110) {
            return TranslateErrorCode.INVALID_INSTANCE_KEY;
        }
        if (i == 111) {
            return TranslateErrorCode.INVALID_DEVELOPERID;
        }
        if (i == 112) {
            return TranslateErrorCode.INVALID_PRODUCTID;
        }
        if (i == 113) {
            return TranslateErrorCode.INVALID_TEXTS_INPUT;
        }
        if (i == 201) {
            return TranslateErrorCode.INPUT_DECRYPTION_ERROR;
        }
        if (i == 202) {
            return TranslateErrorCode.INPUT_DECRYPTION_ERROR_SIGN;
        }
        if (i == 203) {
            return TranslateErrorCode.INVALID_IP;
        }
        if (i == 301) {
            return TranslateErrorCode.SERVER_LOOKUP_DICT_ERROR;
        }
        if (i == 302) {
            return TranslateErrorCode.SERVER_LOOKUP_MINORITY_ERROR;
        }
        if (i == 303) {
            return TranslateErrorCode.SERVER_LOOKUP_ERROR;
        }
        if (i == 401) {
            return TranslateErrorCode.ACCOUNT_OVERDUE_BILL;
        }
        if (i == 411) {
            return TranslateErrorCode.TRANS_MAX_QUERY_COUNT_ERROR;
        }
        if (i == 412) {
            return TranslateErrorCode.TRANS_MAX_QUERY_LENGTH_ERROR;
        }
        if (i == 2003) {
            return TranslateErrorCode.TRANS_LANGUAGE_ERROR;
        }
        if (i == 2004) {
            return TranslateErrorCode.TRANS_CHARACTER_ERROR;
        }
        return TranslateErrorCode.UN_SPECIFIC_ERROR;
    }
}
