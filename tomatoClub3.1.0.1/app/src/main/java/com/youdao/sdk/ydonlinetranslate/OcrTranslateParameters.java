package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.api.utils.ByteBufferUtils;
import cn.jiguang.net.HttpUtils;
import com.youdao.sdk.app.i;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Map;
import java.util.Random;

/* loaded from: classes2.dex */
public final class OcrTranslateParameters {
    private final LanguageOcrTranslate mFrom;
    private final String mSource;
    private final int mTimeout;
    private final LanguageOcrTranslate mTo;

    /* loaded from: classes2.dex */
    public static final class Builder {
        private String source;
        private LanguageOcrTranslate from = LanguageOcrTranslate.AUTO;
        private LanguageOcrTranslate to = LanguageOcrTranslate.CHINESE;
        private int timeout = ByteBufferUtils.ERROR_CODE;
        private String format = mo.b;
        private int rate = mo.a;
        private String voice = mo.e;
        private String sound = mo.c;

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

        public final Builder to(LanguageOcrTranslate languageOcrTranslate) {
            this.to = languageOcrTranslate;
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
        this.mTo = builder.to;
        this.mTimeout = builder.timeout;
    }

    public final String getAppKey() {
        return i.b;
    }

    public LanguageOcrTranslate getFrom() {
        return this.mFrom;
    }

    public final String getSource() {
        return this.mSource;
    }

    public final int getTimeout() {
        int i = this.mTimeout;
        return i < 1 ? ByteBufferUtils.ERROR_CODE : i;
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
                sb.append(HttpUtils.EQUAL_SIGN);
                sb.append(Uri.encode(value));
                sb.append(HttpUtils.PARAMETERS_SEPARATOR);
            }
        }
        return sb.toString();
    }

    Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        qo qoVar = new qo(context);
        qoVar.q(appKey);
        Map<String, String> c = qoVar.c();
        if (getFrom() != null) {
            c.put("from", getFrom().getCode());
        }
        if (getTo() != null) {
            c.put("to", getTo().getCode());
        }
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        c.put("q", str);
        c.put("salt", String.valueOf(nextInt));
        c.put("signType", "v1");
        c.put("docType", "json");
        c.put("sign", sign);
        c.put("source", this.mSource);
        c.put("type", "1");
        c.put("channel", "1");
        int i = this.mTimeout;
        if (i > 0) {
            c.put("timeout", String.valueOf(i));
        }
        return c;
    }
}
