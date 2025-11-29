package com.youdao.sdk.ydtranslate;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.xiaomi.mipush.sdk.C16737c;
import com.youdao.sdk.app.C17329i;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.p449a.C17309b;
import com.youdao.sdk.p449a.C17315g;
import java.util.Map;
import java.util.Random;
import p477jc.chatinput.menu.Menu;

/* loaded from: classes5.dex */
public final class TranslateParameters {
    private final Language mFrom;
    private final String mSound;
    private final String mSource;
    private final int mTimeout;
    private final Language mTo;
    private final String mVoice;
    private final boolean useAutoConvertLine;
    private final boolean useAutoConvertWord;

    /* loaded from: classes5.dex */
    public static final class Builder {
        private Language from;
        private String source;
        private int timeout;

        /* renamed from: to */
        private Language f55183to;
        private boolean useAutoConvertLine = true;
        private boolean useAutoConvertWord = true;
        private String voice = C17309b.f55030h;
        private String sound = C17309b.f55029g;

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

        /* renamed from: to */
        public final Builder m18598to(Language language) {
            this.f55183to = language;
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
        this.mTo = builder.f55183to;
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
        return C17329i.f55093a;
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
        a.put("offline", "0");
        a.put("sound", this.mSound);
        a.put(Menu.TAG_VOICE, this.mVoice);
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

    public String getTranslateType() {
        if (this.mFrom == Language.SPANISH && this.mTo == Language.CHINESE) {
            return this.mTo.getCode() + C16737c.f52603s + this.mFrom.getCode();
        } else if (this.mFrom == Language.INDO && this.mTo == Language.ENGLISH) {
            return this.mTo.getCode() + C16737c.f52603s + this.mFrom.getCode();
        } else {
            return this.mFrom.getCode() + C16737c.f52603s + this.mTo.getCode();
        }
    }
}
