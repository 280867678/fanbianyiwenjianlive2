package com.youdao.sdk.ydtranslate;

import android.content.Context;
import android.text.TextUtils;
import com.youdao.sdk.app.Language;
import java.io.Serializable;
import java.util.List;
import p067e.p475x.p476a.p477a.C6107e;
import p067e.p475x.p476a.p477a.C6110g;
import p067e.p475x.p476a.p477a.C6111h;

/* loaded from: classes2.dex */
public class Translate implements Serializable {
    public String UKSpeakUrl;
    public String USSpeakUrl;
    public String deeplink;
    public String dictDeeplink;
    public int errorCode;
    public List<String> explains;
    public String from;

    /* renamed from: le */
    public String f11700le;
    public String phonetic;
    public String query;
    public String resultSpeakUrl;
    public String speakUrl;

    /* renamed from: to */
    public String f11701to;
    public List<String> translations;
    public String ukPhonetic;
    public String usPhonetic;
    public List<WebExplain> webExplains;

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getDictDeeplink() {
        return this.dictDeeplink;
    }

    public String getDictWebUrl() {
        if (!TextUtils.isEmpty(this.deeplink)) {
            return this.deeplink;
        }
        return C6111h.m802a(this.query, this.f11700le, C6107e.m822a(this.from), C6107e.m822a(this.f11701to));
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public List<String> getExplains() {
        return this.explains;
    }

    public String getFrom() {
        return this.from;
    }

    public String getLe() {
        return this.f11700le;
    }

    public String getPhonetic() {
        return this.phonetic;
    }

    public String getQuery() {
        return this.query;
    }

    public String getResultSpeakUrl() {
        return this.resultSpeakUrl;
    }

    public String getSpeakUrl() {
        return this.speakUrl;
    }

    public String getTo() {
        return this.f11701to;
    }

    public List<String> getTranslations() {
        return this.translations;
    }

    public String getUKSpeakUrl() {
        return this.UKSpeakUrl;
    }

    public String getUSSpeakUrl() {
        return this.USSpeakUrl;
    }

    public String getUkPhonetic() {
        return this.ukPhonetic;
    }

    public String getUsPhonetic() {
        return this.usPhonetic;
    }

    public List<WebExplain> getWebExplains() {
        return this.webExplains;
    }

    public boolean openDict(Context context) {
        return C6111h.m806a(context, this.query, this.f11700le, C6107e.m822a(this.from), C6107e.m822a(this.f11701to));
    }

    public void openMore(Context context) {
        if (!TextUtils.isEmpty(this.deeplink) && !TextUtils.isEmpty(this.dictDeeplink)) {
            C6111h.m804a(context, this.query, this.f11700le, C6107e.m822a(this.from), C6107e.m822a(this.f11701to), this.deeplink, this.dictDeeplink);
        } else if (!TextUtils.isEmpty(this.deeplink)) {
            C6111h.m803a(context, this.query, this.deeplink, this.from, this.f11701to, this.f11700le);
        } else if (C6110g.m809b(context)) {
            C6111h.m800c(context, this.query, this.f11700le, C6107e.m822a(this.from), C6107e.m822a(this.f11701to));
        } else {
            this.f11701to = this.f11701to.replace(Language.CHINESE.getCode(), "zh-CN");
            this.f11701to = this.f11701to.replace(Language.ENGLISH.getCode(), "en");
            this.from = this.from.replace(Language.CHINESE.getCode(), "zh-CN");
            this.from = this.from.replace(Language.ENGLISH.getCode(), "en");
            C6111h.m803a(context, this.query, (String) null, this.from, this.f11701to, this.f11700le);
        }
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setDictDeeplink(String str) {
        this.dictDeeplink = str;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setExplains(List<String> list) {
        this.explains = list;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setLe(String str) {
        this.f11700le = str;
    }

    public void setPhonetic(String str) {
        this.phonetic = str;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setResultSpeakUrl(String str) {
        this.resultSpeakUrl = str;
    }

    public void setSpeakUrl(String str) {
        this.speakUrl = str;
    }

    public void setTo(String str) {
        this.f11701to = str;
    }

    public void setTranslations(List<String> list) {
        this.translations = list;
    }

    public void setUKSpeakUrl(String str) {
        this.UKSpeakUrl = str;
    }

    public void setUSSpeakUrl(String str) {
        this.USSpeakUrl = str;
    }

    public void setUkPhonetic(String str) {
        this.ukPhonetic = str;
    }

    public void setUsPhonetic(String str) {
        this.usPhonetic = str;
    }

    public void setWebExplains(List<WebExplain> list) {
        this.webExplains = list;
    }

    public boolean success() {
        return this.errorCode == 0;
    }
}
