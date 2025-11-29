package p067e.slzhibo.library.utils;

import android.text.TextUtils;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.ydonlinetranslate.Translator;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;
import java.util.List;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m1588a() {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p432i.TranslationUtils.m1588a():java.lang.String");
    }
}
