package com.youdao.sdk.ydtranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.sys.a;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.LogConstants;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.app.YouDaoApplication;
import com.youdao.sdk.common.Constants;
import com.youdao.sdk.common.YDUrlGenerator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import org.apache.commons.cli.HelpFormatter;

public final class TranslateParameters {
    private final Language mFrom;
    private final String mSound;
    private final String mSource;
    private final int mTimeout;
    private final Language mTo;
    private final String mVoice;
    private final boolean useAutoConvertLine;
    private final boolean useAutoConvertWord;

    public static final class Builder {
        private Language from;
        private String sound = Constants.SOUND_OUTPUT_MP3;
        private String source;
        private int timeout;
        private Language to;
        private boolean useAutoConvertLine = true;
        private boolean useAutoConvertWord = true;
        private String voice = Constants.VOICE_GIRL_US;

        public final Builder voice(String str) {
            this.voice = str;
            return this;
        }

        public final Builder sound(String str) {
            this.sound = str;
            return this;
        }

        public final Builder source(String str) {
            this.source = str;
            return this;
        }

        public final Builder from(Language language) {
            this.from = language;
            return this;
        }

        public final Builder to(Language language) {
            this.to = language;
            return this;
        }

        public final Builder timeout(int i) {
            this.timeout = i;
            return this;
        }

        public final Builder useAutoConvertLine(boolean z) {
            this.useAutoConvertLine = z;
            return this;
        }

        public final Builder useAutoConvertWord(boolean z) {
            this.useAutoConvertWord = z;
            return this;
        }

        public final TranslateParameters build() {
            return new TranslateParameters(this);
        }
    }

    public TranslateParameters(Builder builder) {
        this.mSource = builder.source;
        this.mFrom = builder.from;
        this.mTo = builder.to;
        this.mTimeout = builder.timeout;
        this.useAutoConvertLine = builder.useAutoConvertLine;
        this.useAutoConvertWord = builder.useAutoConvertWord;
        this.mSound = builder.sound;
        this.mVoice = builder.voice;
    }

    public final String getSource() {
        return this.mSource;
    }

    public final String getAppKey() {
        return YouDaoApplication.mAppKey;
    }

    public Language getFrom() {
        Language language = this.mFrom;
        return language == null ? Language.CHINESE : language;
    }

    public Language getTo() {
        Language language = this.mTo;
        return language == null ? Language.ENGLISH : language;
    }

    public boolean isUseAutoConvertLine() {
        return this.useAutoConvertLine;
    }

    public boolean isUseAutoConvertWord() {
        return this.useAutoConvertWord;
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
        generateUrlMap.put("offline", "0");
        generateUrlMap.put("sound", this.mSound);
        generateUrlMap.put("voice", this.mVoice);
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

    public String getTranslateType() {
        Language language = this.mFrom;
        Language language2 = Language.SPANISH;
        String str = HelpFormatter.DEFAULT_OPT_PREFIX;
        StringBuilder stringBuilder;
        if (language == language2 && this.mTo == Language.CHINESE) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.mTo.getCode());
            stringBuilder.append(str);
            stringBuilder.append(this.mFrom.getCode());
            return stringBuilder.toString();
        } else if (this.mFrom == Language.INDO && this.mTo == Language.ENGLISH) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.mTo.getCode());
            stringBuilder.append(str);
            stringBuilder.append(this.mFrom.getCode());
            return stringBuilder.toString();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.mFrom.getCode());
            stringBuilder.append(str);
            stringBuilder.append(this.mTo.getCode());
            return stringBuilder.toString();
        }
    }
}
