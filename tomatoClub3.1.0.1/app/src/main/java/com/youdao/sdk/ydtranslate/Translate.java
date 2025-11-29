package com.youdao.sdk.ydtranslate;

import android.content.Context;
import android.text.TextUtils;
import com.tomatolive.library.utils.TranslationUtils;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.app.e;
import com.youdao.sdk.app.g;
import com.youdao.sdk.app.h;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class Translate implements Serializable {
    private String UKSpeakUrl;
    private String USSpeakUrl;
    private String deeplink;
    private String dictDeeplink;
    private int errorCode;
    private List<String> explains;
    private String from;
    private String le;
    private String phonetic;
    private String query;
    private String resultSpeakUrl;
    private String speakUrl;
    private String to;
    private List<String> translations;
    private String ukPhonetic;
    private String usPhonetic;
    private List<WebExplain> webExplains;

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
            this.to = this.to.replace(Language.CHINESE.getCode(), TranslationUtils.CH);
            this.to = this.to.replace(Language.ENGLISH.getCode(), "en");
            this.from = this.from.replace(Language.CHINESE.getCode(), TranslationUtils.CH);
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
