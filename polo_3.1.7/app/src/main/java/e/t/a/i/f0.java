package e.t.a.i;

import android.text.TextUtils;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.ydonlinetranslate.Translator;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;
import e.x.a.a.e;
import java.util.List;

/* compiled from: TranslationUtils.java */
/* loaded from: classes2.dex */
public class f0 {

    /* compiled from: TranslationUtils.java */
    /* loaded from: classes2.dex */
    public static class a implements TranslateListener {

        /* renamed from: a  reason: collision with root package name */
        public String f13864a;

        /* renamed from: b  reason: collision with root package name */
        public String f13865b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ b f13866c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f13867d;

        public a(b bVar, String str) {
            this.f13866c = bVar;
            this.f13867d = str;
        }

        @Override // com.youdao.sdk.ydtranslate.TranslateListener
        public void onError(TranslateErrorCode translateErrorCode, String str) {
            b bVar = this.f13866c;
            if (bVar != null) {
                bVar.a(this.f13867d);
            }
        }

        @Override // com.youdao.sdk.ydtranslate.TranslateListener
        public void onResult(Translate translate, String str, String str2) {
            if (this.f13866c != null) {
                try {
                    this.f13865b = f0.b(translate.getTranslations());
                    this.f13864a = f0.b(translate.getExplains());
                    if (!TextUtils.isEmpty(this.f13865b) || !TextUtils.isEmpty(this.f13864a)) {
                        this.f13866c.a(TextUtils.isEmpty(this.f13865b) ? this.f13864a : this.f13865b);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.youdao.sdk.ydtranslate.TranslateListener
        public void onResult(List<Translate> list, List<String> list2, List<TranslateErrorCode> list3, String str) {
        }
    }

    /* compiled from: TranslationUtils.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(String str);
    }

    public static String b(List<String> list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (String str : list) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static void a(String str, b bVar) {
        Language b2 = e.b(Language.AUTO.getName());
        Translator.getInstance(new TranslateParameters.Builder().source("youdao").from(b2).to(e.b(a())).sound(e.x.a.b.a.f14254d).voice(e.x.a.b.a.f14256f).timeout(3000).build()).lookup(str, "requestId", new a(bVar, str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        if (r1.equals("zh-CN") != false) goto L_0x00b2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a() {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a.i.f0.a():java.lang.String");
    }
}
