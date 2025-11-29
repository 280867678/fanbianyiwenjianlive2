package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import e.c.a.k.q;
import e.x.a.a.i;
import e.x.a.b.a;
import e.x.a.b.e;
import java.util.Map;
import java.util.Random;

/* loaded from: classes2.dex */
public final class SpeechTranslateParameters {
    public final String mFormat;
    public final Language mFrom;
    public final int mRate;
    public final String mSound;
    public final String mSource;
    public final int mTimeout;
    public final Language mTo;
    public final String mVoice;

    /* loaded from: classes2.dex */
    public static final class Builder {
        public Language from;
        public String source;
        public Language to;
        public int timeout = 10000;
        public String format = a.f14252b;
        public int rate = a.f14251a;
        public String voice = a.f14255e;
        public String sound = a.f14253c;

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

        public final Builder rate(int i2) {
            this.rate = i2;
            return this;
        }

        public final Builder source(String str) {
            this.source = str;
            return this;
        }

        public final Builder timeout(int i2) {
            this.timeout = i2;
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
        return i.f14219b;
    }

    public Language getFrom() {
        return this.mFrom;
    }

    public final String getSource() {
        return this.mSource;
    }

    public final int getTimeout() {
        int i2 = this.mTimeout;
        if (i2 < 1) {
            return 10000;
        }
        return i2;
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
                sb.append("=");
                sb.append(Uri.encode(value));
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        e eVar = new e(context);
        eVar.r(appKey);
        Map<String, String> c2 = eVar.c();
        if (getFrom() != null) {
            c2.put("from", getFrom().getCode());
        }
        if (getTo() != null) {
            c2.put("to", getTo().getCode());
        }
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        c2.put(q.f8590a, str);
        c2.put("salt", String.valueOf(nextInt));
        c2.put("signType", "v1");
        c2.put("docType", "json");
        c2.put("sign", sign);
        c2.put(GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME, this.mSource);
        c2.put("format", this.mFormat);
        c2.put("rate", this.mRate + "");
        c2.put("type", "1");
        c2.put("channel", "1");
        c2.put("sound", this.mSound);
        c2.put("voice", this.mVoice);
        int i2 = this.mTimeout;
        if (i2 > 0) {
            c2.put("timeout", String.valueOf(i2));
        }
        return c2;
    }
}
