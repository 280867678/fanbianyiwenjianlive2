package com.youdao.sdk.ydtranslate;

import android.content.Context;
import android.text.TextUtils;
import com.youdao.sdk.app.Language;
import e.x.a.a.e;
import e.x.a.a.g;
import e.x.a.a.h;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class Translate implements Serializable {
    public String UKSpeakUrl;
    public String USSpeakUrl;
    public String deeplink;
    public String dictDeeplink;
    public int errorCode;
    public List<String> explains;
    public String from;
    public String le;
    public String phonetic;
    public String query;
    public String resultSpeakUrl;
    public String speakUrl;
    public String to;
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
        return h.a(this.query, this.le, e.a(this.from), e.a(this.to));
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
        return this.le;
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
        return this.to;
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
        return h.a(context, this.query, this.le, e.a(this.from), e.a(this.to));
    }

    public void openMore(Context context) {
        if (!TextUtils.isEmpty(this.deeplink) && !TextUtils.isEmpty(this.dictDeeplink)) {
            h.a(context, this.query, this.le, e.a(this.from), e.a(this.to), this.deeplink, this.dictDeeplink);
        } else if (!TextUtils.isEmpty(this.deeplink)) {
            h.a(context, this.query, this.deeplink, this.from, this.to, this.le);
        } else if (g.b(context)) {
            h.c(context, this.query, this.le, e.a(this.from), e.a(this.to));
        } else {
            this.to = this.to.replace(Language.CHINESE.getCode(), "zh-CN");
            this.to = this.to.replace(Language.ENGLISH.getCode(), "en");
            this.from = this.from.replace(Language.CHINESE.getCode(), "zh-CN");
            this.from = this.from.replace(Language.ENGLISH.getCode(), "en");
            h.a(context, this.query, (String) null, this.from, this.to, this.le);
        }
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setDictDeeplink(String str) {
        this.dictDeeplink = str;
    }

    public void setErrorCode(int i2) {
        this.errorCode = i2;
    }

    public void setExplains(List<String> list) {
        this.explains = list;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setLe(String str) {
        this.le = str;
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
        this.to = str;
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
