package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import android.text.TextUtils;
import co.tinode.tinodesdk.model.AuthScheme;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.umeng.commonsdk.proguard.C16041ao;
import com.youdao.sdk.app.C17320b;
import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.C17323d;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.p449a.C17318i;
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

/* renamed from: com.youdao.sdk.ydonlinetranslate.other.g */
/* loaded from: classes5.dex */
public class C17366g {
    /* renamed from: a */
    public static void m18600a(String str, TranslateListener translateListener, TranslateParameters translateParameters, Context context, String str2) {
        HashMap hashMap = new HashMap();
        String[] a = C17320b.m18768a(translateParameters.paramString(context, str));
        hashMap.put(C16041ao.f49863ap, a[0]);
        hashMap.put("et", a[1]);
        String str3 = (C17329i.m18727a() ? C17318i.f55057f : "http://openapi.youdao.com") + C17318i.f55058g;
        if (translateParameters.getFrom() == Language.INDO || translateParameters.getTo() == Language.INDO) {
            str3 = "http://fanyi-test.youdao.com/translate_a?q=" + URLEncoder.encode(str) + "&from=" + translateParameters.getFrom().getCode() + "&to=" + translateParameters.getTo().getCode();
        }
        C17321c.m18763a(str3, hashMap, new C17367h(str, translateListener, str2), translateParameters.getTimeout());
    }

    /* renamed from: a */
    public static Translate m18599a(String str, String str2) {
        Translate translate = new Translate();
        try {
            JSONObject jSONObject = new JSONObject(str);
            translate.setTranslations(C17323d.m18762a(jSONObject, "translation"));
            translate.setErrorCode(C17323d.m18761a(jSONObject, "errorCode", TranslateErrorCode.JSON_PARSE_ERROR.getCode()));
            translate.setQuery(C17323d.m18760a(jSONObject, "query", str2));
            JSONObject b = C17323d.m18759b(jSONObject, "webdict");
            if (b != null) {
                translate.setDeeplink(C17323d.m18760a(b, "url", ""));
            }
            JSONObject b2 = C17323d.m18759b(jSONObject, "dict");
            if (b2 != null) {
                translate.setDictDeeplink(C17323d.m18760a(b2, "url", ""));
            }
            String a = C17323d.m18760a(jSONObject, "l", "");
            if (!TextUtils.isEmpty(a)) {
                String[] split = a.split("2");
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
            translate.setSpeakUrl(C17323d.m18760a(jSONObject, "speakUrl", ""));
            translate.setResultSpeakUrl(C17323d.m18760a(jSONObject, "tSpeakUrl", ""));
            if (!jSONObject.isNull(AuthScheme.LOGIN_BASIC)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(AuthScheme.LOGIN_BASIC);
                translate.setPhonetic(C17323d.m18760a(jSONObject2, "phonetic", ""));
                translate.setUkPhonetic(C17323d.m18760a(jSONObject2, "uk-phonetic", ""));
                translate.setUsPhonetic(C17323d.m18760a(jSONObject2, "us-phonetic", ""));
                translate.setUSSpeakUrl(C17323d.m18760a(jSONObject2, "us-speech", ""));
                translate.setUKSpeakUrl(C17323d.m18760a(jSONObject2, "uk-speech", ""));
                translate.setExplains(C17323d.m18762a(jSONObject2, "explains"));
            }
            if (!jSONObject.isNull("web")) {
                JSONArray jSONArray = jSONObject.getJSONArray("web");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    WebExplain webExplain = new WebExplain();
                    webExplain.setKey(C17323d.m18760a(jSONObject3, TransferTable.f7663g, ""));
                    webExplain.setMeans(C17323d.m18762a(jSONObject3, "value"));
                    arrayList.add(webExplain);
                }
                translate.setWebExplains(arrayList);
            }
        } catch (Exception e) {
            C17316h.m18780f("json parse error", e);
        }
        return translate;
    }

    /* renamed from: a */
    public static TranslateErrorCode m18601a(int i) {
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
