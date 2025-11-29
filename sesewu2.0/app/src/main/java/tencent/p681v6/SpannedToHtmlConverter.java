package tencent.p681v6;

import android.text.Html;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: tencent.v6.j0 */
/* loaded from: classes.dex */
public final class SpannedToHtmlConverter {

    /* renamed from: a */
    public static final Pattern f22374a = Pattern.compile("(&#13;)?&#10;");

    /* compiled from: SpannedToHtmlConverter.java */
    /* renamed from: tencent.v6.j0$b */
    /* loaded from: classes.dex */
    public static class C5822b {

        /* renamed from: a */
        public final String f22375a;

        public C5822b(String str, Map map, C5821a aVar) {
            this.f22375a = str;
        }
    }

    /* compiled from: SpannedToHtmlConverter.java */
    /* renamed from: tencent.v6.j0$c */
    /* loaded from: classes.dex */
    public static final class C5823c {

        /* renamed from: a */
        public final int f22376a;

        /* renamed from: b */
        public final int f22377b;

        /* renamed from: c */
        public final String f22378c;

        /* renamed from: d */
        public final String f22379d;

        public C5823c(int i, int i2, String str, String str2, C5821a aVar) {
            this.f22376a = i;
            this.f22377b = i2;
            this.f22378c = str;
            this.f22379d = str2;
        }
    }

    /* compiled from: SpannedToHtmlConverter.java */
    /* renamed from: tencent.v6.j0$d */
    /* loaded from: classes.dex */
    public static final class C5824d {

        /* renamed from: a */
        public final List<C5823c> f22380a = new ArrayList();

        /* renamed from: b */
        public final List<C5823c> f22381b = new ArrayList();
    }

    /* renamed from: a */
    public static String m2408a(CharSequence charSequence) {
        return f22374a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
