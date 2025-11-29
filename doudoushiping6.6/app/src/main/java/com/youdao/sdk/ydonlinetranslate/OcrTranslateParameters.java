package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.p449a.C17309b;
import com.youdao.sdk.p449a.C17315g;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Map;
import java.util.Random;

/* loaded from: classes5.dex */
public final class OcrTranslateParameters {
    private final LanguageOcrTranslate mFrom;
    private final String mSource;
    private final int mTimeout;
    private final LanguageOcrTranslate mTo;

    /* loaded from: classes5.dex */
    public static final class Builder {
        private String source;
        private LanguageOcrTranslate from = LanguageOcrTranslate.AUTO;

        /* renamed from: to */
        private LanguageOcrTranslate f55166to = LanguageOcrTranslate.CHINESE;
        private int timeout = 10000;
        private String format = C17309b.f55026d;
        private int rate = C17309b.f55023a;
        private String voice = C17309b.f55030h;
        private String sound = C17309b.f55028f;

        public final Builder voice(String str) {
            this.voice = str;
            return this;
        }

        public final Builder source(String str) {
            this.source = str;
            return this;
        }

        public final Builder from(LanguageOcrTranslate languageOcrTranslate) {
            this.from = languageOcrTranslate;
            return this;
        }

        /* renamed from: to */
        public final Builder m18616to(LanguageOcrTranslate languageOcrTranslate) {
            this.f55166to = languageOcrTranslate;
            return this;
        }

        public final Builder timeout(int i) {
            this.timeout = i;
            return this;
        }

        public final Builder rate(int i) {
            this.rate = i;
            return this;
        }

        public final OcrTranslateParameters build() {
            return new OcrTranslateParameters(this);
        }
    }

    public OcrTranslateParameters(Builder builder) {
        this.mSource = builder.source;
        this.mFrom = builder.from;
        this.mTo = builder.f55166to;
        this.mTimeout = builder.timeout;
    }

    public final String getSource() {
        return this.mSource;
    }

    public final String getAppKey() {
        return C17329i.f55093a;
    }

    public LanguageOcrTranslate getFrom() {
        return this.mFrom;
    }

    public LanguageOcrTranslate getTo() {
        return this.mTo;
    }

    public final int getTimeout() {
        int i = this.mTimeout;
        if (i < 1) {
            return 10000;
        }
        return i;
    }

    Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        C17315g gVar = new C17315g(context);
        gVar.mo18638g(appKey);
        Map<String, String> a = gVar.mo18650a();
        if (getFrom() != null) {
            a.put("from", getFrom().getCode());
        }
        if (getTo() != null) {
            a.put("to", getTo().getCode());
        }
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        a.put("q", str);
        a.put("salt", String.valueOf(nextInt));
        a.put("signType", "v1");
        a.put("docType", "json");
        a.put("sign", sign);
        a.put("source", this.mSource);
        a.put("type", "1");
        a.put("channel", "1");
        int i = this.mTimeout;
        if (i > 0) {
            a.put("timeout", String.valueOf(i));
        }
        return a;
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
                sb.append(C2773a.f5664b);
            }
        }
        return sb.toString();
    }
}
