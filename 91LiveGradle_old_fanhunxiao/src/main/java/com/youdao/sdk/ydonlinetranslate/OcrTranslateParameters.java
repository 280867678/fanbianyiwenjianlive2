package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.utils.ConstantUtils;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.common.Constants;
import com.youdao.sdk.common.YDUrlGenerator;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Map;
import java.util.Random;

public final class OcrTranslateParameters {
    private final LanguageOcrTranslate mFrom;
    private final String mSource;
    private final int mTimeout;
    private final LanguageOcrTranslate mTo;

    public static final class Builder {
        private String format = Constants.SOUND_INPUT_WAV;
        private LanguageOcrTranslate from = LanguageOcrTranslate.AUTO;
        private int rate = Constants.RATE_16000;
        private String sound = Constants.SOUND_OUTPUT_WAV;
        private String source;
        private int timeout = ConstantUtils.MAX_ITEM_NUM;

        /* renamed from: to */
        private LanguageOcrTranslate f2938to = LanguageOcrTranslate.CHINESE;
        private String voice = Constants.VOICE_GIRL_US;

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
        public final Builder mo53298to(LanguageOcrTranslate languageOcrTranslate) {
            this.f2938to = languageOcrTranslate;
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
        this.mTo = builder.f2938to;
        this.mTimeout = builder.timeout;
    }

    public final String getSource() {
        return this.mSource;
    }

    public final String getAppKey() {
        return YouDaoApplication.mAppKey;
    }

    public LanguageOcrTranslate getFrom() {
        return this.mFrom;
    }

    public LanguageOcrTranslate getTo() {
        return this.mTo;
    }

    public final int getTimeout() {
        int i = this.mTimeout;
        return i < 1 ? ConstantUtils.MAX_ITEM_NUM : i;
    }

    /* access modifiers changed from: package-private */
    public Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        YDUrlGenerator yDUrlGenerator = new YDUrlGenerator(context);
        yDUrlGenerator.withAppKey(appKey);
        Map<String, String> generateUrlMap = yDUrlGenerator.generateUrlMap();
        if (getFrom() != null) {
            generateUrlMap.put("from", getFrom().getCode());
        }
        if (getTo() != null) {
            generateUrlMap.put("to", getTo().getCode());
        }
        int nextInt = new Random().nextInt(1000);
        String sign = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        generateUrlMap.put("q", str);
        generateUrlMap.put("salt", String.valueOf(nextInt));
        generateUrlMap.put("signType", "v1");
        generateUrlMap.put("docType", "json");
        generateUrlMap.put("sign", sign);
        generateUrlMap.put("source", this.mSource);
        generateUrlMap.put("type", "1");
        generateUrlMap.put("channel", "1");
        int i = this.mTimeout;
        if (i > 0) {
            generateUrlMap.put("timeout", String.valueOf(i));
        }
        return generateUrlMap;
    }

    public String paramString(Context context, String str) {
        Map<String, String> params = params(context, str);
        StringBuilder sb = new StringBuilder("");
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(key);
                sb.append(SimpleComparison.EQUAL_TO_OPERATION);
                sb.append(Uri.encode(value));
                sb.append("&");
            }
        }
        return sb.toString();
    }
}
