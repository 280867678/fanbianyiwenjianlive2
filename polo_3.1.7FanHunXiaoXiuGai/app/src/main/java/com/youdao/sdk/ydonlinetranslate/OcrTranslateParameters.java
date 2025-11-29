package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Map;
import java.util.Random;
import p067e.p103c.p104a.p113k.EncryptManager;
import p067e.p475x.p476a.p477a.C6112i;
import p067e.p475x.p476a.p479b.C6132a;
import p067e.p475x.p476a.p479b.C6136e;

/* loaded from: classes2.dex */
public final class OcrTranslateParameters {
    public final LanguageOcrTranslate mFrom;
    public final String mSource;
    public final int mTimeout;
    public final LanguageOcrTranslate mTo;

    /* loaded from: classes2.dex */
    public static final class Builder {
        public String source;
        public LanguageOcrTranslate from = LanguageOcrTranslate.AUTO;

        /* renamed from: to */
        public LanguageOcrTranslate f11685to = LanguageOcrTranslate.CHINESE;
        public int timeout = 10000;
        public String format = C6132a.f20515b;
        public int rate = C6132a.f20514a;
        public String voice = C6132a.f20518e;
        public String sound = C6132a.f20516c;

        public final OcrTranslateParameters build() {
            return new OcrTranslateParameters(this);
        }

        public final Builder from(LanguageOcrTranslate languageOcrTranslate) {
            this.from = languageOcrTranslate;
            return this;
        }

        public final Builder rate(int i) {
            this.rate = i;
            return this;
        }

        public final Builder source(String str) {
            this.source = str;
            return this;
        }

        public final Builder timeout(int i) {
            this.timeout = i;
            return this;
        }

        /* renamed from: to */
        public final Builder m11072to(LanguageOcrTranslate languageOcrTranslate) {
            this.f11685to = languageOcrTranslate;
            return this;
        }

        public final Builder voice(String str) {
            this.voice = str;
            return this;
        }
    }

    public OcrTranslateParameters(Builder builder) {
        this.mSource = builder.source;
        this.mFrom = builder.from;
        this.mTo = builder.f11685to;
        this.mTimeout = builder.timeout;
    }

    public final String getAppKey() {
        return C6112i.f20482b;
    }

    public LanguageOcrTranslate getFrom() {
        return this.mFrom;
    }

    public final String getSource() {
        return this.mSource;
    }

    public final int getTimeout() {
        int i = this.mTimeout;
        if (i < 1) {
            return 10000;
        }
        return i;
    }

    public LanguageOcrTranslate getTo() {
        return this.mTo;
    }

    public String paramString(Context context, String str) {
        Map<String, String> params = params(context, str);
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        C6136e eVar = new C6136e(context);
        eVar.m729r(appKey);
        Map<String, String> c = eVar.m734c();
        if (getFrom() != null) {
            c.put("from", getFrom().getCode());
        }
        if (getTo() != null) {
            c.put("to", getTo().getCode());
        }
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        c.put(EncryptManager.f13051a, str);
        c.put("salt", String.valueOf(nextInt));
        c.put("signType", "v1");
        c.put("docType", "json");
        c.put("sign", sign);
        c.put(GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, this.mSource);
        c.put("type", "1");
        c.put("channel", "1");
        int i = this.mTimeout;
        if (i > 0) {
            c.put("timeout", String.valueOf(i));
        }
        return c;
    }
}
