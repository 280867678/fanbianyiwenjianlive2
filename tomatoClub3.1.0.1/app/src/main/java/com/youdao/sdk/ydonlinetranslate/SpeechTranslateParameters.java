package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.api.utils.ByteBufferUtils;
import cn.jiguang.net.HttpUtils;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.app.i;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Map;
import java.util.Random;

/* loaded from: classes2.dex */
public final class SpeechTranslateParameters {
    private final String mFormat;
    private final Language mFrom;
    private final int mRate;
    private final String mSound;
    private final String mSource;
    private final int mTimeout;
    private final Language mTo;
    private final String mVoice;

    /* loaded from: classes2.dex */
    public static final class Builder {
        private Language from;
        private String source;
        private Language to;
        private int timeout = ByteBufferUtils.ERROR_CODE;
        private String format = mo.b;
        private int rate = mo.a;
        private String voice = mo.e;
        private String sound = mo.c;

        public Builder() {
            Language language = Language.AUTO;
            this.from = language;
            this.to = language;
        }

        public final SpeechTranslateParameters build() {
            return new SpeechTranslateParameters(this);
        }

        public final Builder from(Language language) {
            this.from = language;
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

        public final Builder to(Language language) {
            this.to = language;
            return this;
        }

        public final Builder voice(String str) {
            this.voice = str;
            return this;
        }
    }

    public SpeechTranslateParameters(Builder builder) {
        this.mSource = builder.source;
        this.mFrom = builder.from;
        this.mTo = builder.to;
        this.mTimeout = builder.timeout;
        this.mFormat = builder.format;
        this.mRate = builder.rate;
        this.mSound = builder.sound;
        this.mVoice = builder.voice;
    }

    public final String getAppKey() {
        return i.b;
    }

    public Language getFrom() {
        return this.mFrom;
    }

    public final String getSource() {
        return this.mSource;
    }

    public final int getTimeout() {
        int i = this.mTimeout;
        return i < 1 ? ByteBufferUtils.ERROR_CODE : i;
    }

    public Language getTo() {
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
        c.put("format", this.mFormat);
        c.put("rate", this.mRate + "");
        c.put("type", "1");
        c.put("channel", "1");
        c.put("sound", this.mSound);
        c.put("voice", this.mVoice);
        int i = this.mTimeout;
        if (i > 0) {
            c.put("timeout", String.valueOf(i));
        }
        return c;
    }
}
