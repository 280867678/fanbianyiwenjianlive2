package com.youdao.sdk.ydonlinetranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.sys.a;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.LogConstants;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.common.Constants;
import com.youdao.sdk.common.YDUrlGenerator;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import java.util.Map;
import java.util.Map.Entry;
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
        private int timeout = 10000;
        private LanguageOcrTranslate to = LanguageOcrTranslate.CHINESE;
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

        public final Builder to(LanguageOcrTranslate languageOcrTranslate) {
            this.to = languageOcrTranslate;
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
        this.mTo = builder.to;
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
        return i < 1 ? 10000 : i;
    }

    Map<String, String> params(Context context, String str) {
        String appKey = getAppKey();
        YDUrlGenerator yDUrlGenerator = new YDUrlGenerator(context);
        yDUrlGenerator.withAppKey(appKey);
        Map<String, String> generateUrlMap = yDUrlGenerator.generateUrlMap();
        if (getFrom() != null) {
            generateUrlMap.put(ApiConstant.FROM, getFrom().getCode());
        }
        if (getTo() != null) {
            generateUrlMap.put("to", getTo().getCode());
        }
        int nextInt = new Random().nextInt(1000);
        context = new TranslateSdk().sign(context, appKey, str, String.valueOf(nextInt));
        generateUrlMap.put("q", str);
        generateUrlMap.put("salt", String.valueOf(nextInt));
        generateUrlMap.put("signType", "v1");
        generateUrlMap.put("docType", "json");
        generateUrlMap.put("sign", context);
        generateUrlMap.put(LogConstants.ENTER_SOURCE, this.mSource);
        context = "1";
        generateUrlMap.put("type", context);
        generateUrlMap.put("channel", context);
        context = this.mTimeout;
        if (context > null) {
            generateUrlMap.put("timeout", String.valueOf(context));
        }
        return generateUrlMap;
    }

    public String paramString(Context context, String str) {
        context = params(context, str);
        str = new StringBuilder("");
        for (Entry entry : context.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!TextUtils.isEmpty(str3)) {
                str.append(str2);
                str.append("=");
                str.append(Uri.encode(str3));
                str.append(a.b);
            }
        }
        return str.toString();
    }
}
