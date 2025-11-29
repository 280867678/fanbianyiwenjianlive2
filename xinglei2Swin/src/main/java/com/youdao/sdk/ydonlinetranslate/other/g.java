package com.youdao.sdk.ydonlinetranslate.other;

import android.content.Context;
import android.text.TextUtils;
import com.youdao.sdk.app.EncryptHelper;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.app.JsonHelper;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.YoudaoParams;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;
import com.youdao.sdk.ydtranslate.WebExplain;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class g {
    public static void a(String str, TranslateListener translateListener, TranslateParameters translateParameters, Context context, String str2) {
        Map hashMap = new HashMap();
        context = EncryptHelper.generateEncryptV1(translateParameters.paramString(context, str));
        hashMap.put("s", context[0]);
        hashMap.put("et", context[1]);
        context = YouDaoApplication.isForeignVersion() != null ? YoudaoParams.HOST_FOREIGN : "http://openapi.youdao.com";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context);
        stringBuilder.append(YoudaoParams.HANDLER);
        context = stringBuilder.toString();
        if (translateParameters.getFrom() == Language.INDO || translateParameters.getTo() == Language.INDO) {
            context = new StringBuilder();
            context.append("http://fanyi-test.youdao.com/translate_a?q=");
            context.append(URLEncoder.encode(str));
            context.append("&from=");
            context.append(translateParameters.getFrom().getCode());
            context.append("&to=");
            context.append(translateParameters.getTo().getCode());
            context = context.toString();
        }
        HttpHelper.postRequest(context, hashMap, new h(str, translateListener, str2), translateParameters.getTimeout());
    }

    public static Translate a(String str, String str2) {
        String str3 = "web";
        String str4 = "basic";
        Translate translate = new Translate();
        try {
            JSONObject jSONObject = new JSONObject(str);
            translate.setTranslations(JsonHelper.parseList(jSONObject, "translation"));
            translate.setErrorCode(JsonHelper.parseValue(jSONObject, "errorCode", TranslateErrorCode.JSON_PARSE_ERROR.getCode()));
            translate.setQuery(JsonHelper.parseValue(jSONObject, "query", str2));
            JSONObject parseJSONObject = JsonHelper.parseJSONObject(jSONObject, "webdict");
            str2 = "url";
            String str5 = "";
            if (parseJSONObject != null) {
                translate.setDeeplink(JsonHelper.parseValue(parseJSONObject, str2, str5));
            }
            parseJSONObject = JsonHelper.parseJSONObject(jSONObject, "dict");
            if (parseJSONObject != null) {
                translate.setDictDeeplink(JsonHelper.parseValue(parseJSONObject, str2, str5));
            }
            str = JsonHelper.parseValue(jSONObject, "l", str5);
            int i = 0;
            if (TextUtils.isEmpty(str) == null) {
                str = str.split("2");
                if (str.length == 2) {
                    translate.setFrom(str[0]);
                    translate.setTo(str[1]);
                    str = Language.getLanguage(translate.getFrom());
                    str2 = Language.getLanguage(translate.getTo());
                    if (str != Language.CHINESE) {
                        translate.setLe(str.getVoiceCode());
                    } else if (str2 == Language.CHINESE) {
                        translate.setLe(Language.ENGLISH.getVoiceCode());
                    } else {
                        translate.setLe(str2.getVoiceCode());
                    }
                }
            }
            translate.setSpeakUrl(JsonHelper.parseValue(jSONObject, "speakUrl", str5));
            translate.setResultSpeakUrl(JsonHelper.parseValue(jSONObject, "tSpeakUrl", str5));
            if (jSONObject.isNull(str4) == null) {
                parseJSONObject = jSONObject.getJSONObject(str4);
                translate.setPhonetic(JsonHelper.parseValue(parseJSONObject, "phonetic", str5));
                translate.setUkPhonetic(JsonHelper.parseValue(parseJSONObject, "uk-phonetic", str5));
                translate.setUsPhonetic(JsonHelper.parseValue(parseJSONObject, "us-phonetic", str5));
                translate.setUSSpeakUrl(JsonHelper.parseValue(parseJSONObject, "us-speech", str5));
                translate.setUKSpeakUrl(JsonHelper.parseValue(parseJSONObject, "uk-speech", str5));
                translate.setExplains(JsonHelper.parseList(parseJSONObject, "explains"));
            }
            if (jSONObject.isNull(str3) == null) {
                str = jSONObject.getJSONArray(str3);
                str2 = new ArrayList();
                while (i < str.length()) {
                    JSONObject jSONObject2 = str.getJSONObject(i);
                    WebExplain webExplain = new WebExplain();
                    webExplain.setKey(JsonHelper.parseValue(jSONObject2, "key", str5));
                    webExplain.setMeans(JsonHelper.parseList(jSONObject2, "value"));
                    str2.add(webExplain);
                    i++;
                }
                translate.setWebExplains(str2);
            }
        } catch (String str6) {
            YouDaoLog.e("json parse error", str6);
        }
        return translate;
    }

    public static TranslateErrorCode a(int i) {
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
