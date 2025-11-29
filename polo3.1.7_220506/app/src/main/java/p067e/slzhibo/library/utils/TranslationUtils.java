package p067e.slzhibo.library.utils;

import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.ydonlinetranslate.Translator;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;
import java.util.List;
import java.util.Locale;
import p067e.p475x.p476a.p477a.C6107e;
import p067e.p475x.p476a.p479b.C6132a;

/* renamed from: e.t.a.i.f0 */
/* loaded from: classes2.dex */
public class TranslationUtils {

    /* compiled from: TranslationUtils.java */
    /* renamed from: e.t.a.i.f0$a */
    /* loaded from: classes2.dex */
    public static class C5984a implements TranslateListener {

        /* renamed from: a */
        public String f20066a;

        /* renamed from: b */
        public String f20067b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC5985b f20068c;

        /* renamed from: d */
        public final /* synthetic */ String f20069d;

        public C5984a(AbstractC5985b bVar, String str) {
            this.f20068c = bVar;
            this.f20069d = str;
        }

        @Override // com.youdao.sdk.ydtranslate.TranslateListener
        public void onError(TranslateErrorCode translateErrorCode, String str) {
            AbstractC5985b bVar = this.f20068c;
            if (bVar != null) {
                bVar.mo1584a(this.f20069d);
            }
        }

        @Override // com.youdao.sdk.ydtranslate.TranslateListener
        public void onResult(Translate translate, String str, String str2) {
            if (this.f20068c != null) {
                try {
                    this.f20067b = TranslationUtils.m1585b(translate.getTranslations());
                    this.f20066a = TranslationUtils.m1585b(translate.getExplains());
                    if (!TextUtils.isEmpty(this.f20067b) || !TextUtils.isEmpty(this.f20066a)) {
                        this.f20068c.mo1584a(TextUtils.isEmpty(this.f20067b) ? this.f20066a : this.f20067b);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.youdao.sdk.ydtranslate.TranslateListener
        public void onResult(List<Translate> list, List<String> list2, List<TranslateErrorCode> list3, String str) {
        }
    }

    /* compiled from: TranslationUtils.java */
    /* renamed from: e.t.a.i.f0$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5985b {
        /* renamed from: a */
        void mo1584a(String str);
    }

    /* renamed from: b */
    public static String m1585b(List<String> list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (String str : list) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m1587a(String str, AbstractC5985b bVar) {
        Language b = C6107e.m821b(Language.AUTO.getName());
        Translator.getInstance(new TranslateParameters.Builder().source("youdao").from(b).m11054to(C6107e.m821b(m1588a())).sound(C6132a.f20517d).voice(C6132a.f20519f).timeout(3000).build()).lookup(str, "requestId", new C5984a(bVar, str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        if (r1.equals("zh-CN") != false) goto L_0x00b2;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1588a() {
        Locale locale;
        String name = Language.CHINESE.getName();
        char c = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            locale = LocaleList.getDefault().get(0);
        } else {
            locale = Locale.getDefault();
        }
        String str = locale.getLanguage() + "-" + locale.getCountry();
        switch (str.hashCode()) {
            case 96598594:
                if (str.equals("en-US")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 96747053:
                if (str.equals("es-ES")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 97640813:
                if (str.equals("fr-FR")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 100828572:
                if (str.equals("ja-JP")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 102169200:
                if (str.equals("ko-KR")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 106935917:
                if (str.equals("pt-PT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 108812813:
                if (str.equals("ru-RU")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 112149522:
                if (str.equals("vi-VN")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 115813226:
                break;
            case 115813378:
                if (str.equals("zh-HK")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 115813762:
                if (str.equals("zh-TW")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return Language.CHINESE.getName();
            case 1:
            case 2:
                return Language.TraditionalChinese.getName();
            case 3:
                return Language.JAPANESE.getName();
            case 4:
                return Language.ENGLISH.getName();
            case 5:
                return Language.KOREAN.getName();
            case 6:
                return Language.FRENCH.getName();
            case 7:
                return Language.RUSSIAN.getName();
            case '\b':
                return Language.PORTUGUESE.getName();
            case '\t':
                return Language.SPANISH.getName();
            case '\n':
                return Language.Vietnamese.getName();
            default:
                return name;
        }
    }
}
