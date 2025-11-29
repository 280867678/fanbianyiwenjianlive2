package p007b.p012b.p013a.p016c.p019c;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: b.b.a.c.c.q */
public class C0670q implements AbstractC0677t {

    /* renamed from: a */
    public static Hashtable<String, String> f276a = new Hashtable<>();

    /* renamed from: d */
    public final ArrayList<C0673c> f277d = new ArrayList<>();

    /* access modifiers changed from: package-private */
    /* renamed from: b.b.a.c.c.q$a */
    public abstract class AbstractC0671a extends AbstractC0666m {
        public AbstractC0671a(C0670q qVar) {
        }
    }

    /* renamed from: b.b.a.c.c.q$b */
    class C0672b implements AbstractC0676s, AbstractC0677t {
        public C0672b() {
        }

        @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0677t
        /* renamed from: a */
        public C0674d mo11399a(String str, String str2) {
            return C0670q.this.mo11399a(str, str2);
        }

        @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0676s
        /* renamed from: a */
        public void mo11403a(AbstractC0663j jVar, AbstractC0667n nVar) {
            C0674d a = mo11399a(jVar.getMethod(), jVar.getPath());
            if (a == null) {
                nVar.mo11384a(TbsListener.ErrorCode.INFO_DISABLE_X5);
                nVar.end();
                return;
            }
            a.f284d.mo11403a(jVar, nVar);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: b.b.a.c.c.q$c */
    public static class C0673c {

        /* renamed from: a */
        public String f279a;

        /* renamed from: b */
        public Pattern f280b;

        /* renamed from: c */
        public AbstractC0676s f281c;

        /* renamed from: d */
        public AbstractC0654a f282d;

        public C0673c() {
        }

        public /* synthetic */ C0673c(C0669p pVar) {
            this();
        }
    }

    /* renamed from: b.b.a.c.c.q$d */
    public static class C0674d {

        /* renamed from: c */
        public final Matcher f283c;

        /* renamed from: d */
        public final AbstractC0676s f284d;

        /* renamed from: e */
        public final AbstractC0654a f285e;

        public C0674d(String str, String str2, Matcher matcher, AbstractC0676s sVar, AbstractC0654a aVar) {
            this.f283c = matcher;
            this.f284d = sVar;
            this.f285e = aVar;
        }

        public /* synthetic */ C0674d(String str, String str2, Matcher matcher, AbstractC0676s sVar, AbstractC0654a aVar, C0669p pVar) {
            this(str, str2, matcher, sVar, aVar);
        }
    }

    static {
        C0670q.class.desiredAssertionStatus();
        new Hashtable();
    }

    public C0670q() {
        f276a.put("js", "application/javascript");
        f276a.put("json", "application/json");
        f276a.put("png", "image/png");
        f276a.put("jpg", "image/jpeg");
        f276a.put("jpeg", "image/jpeg");
        f276a.put("html", "text/html");
        f276a.put("css", "text/css");
        f276a.put("mp4", "video/mp4");
        f276a.put("mov", "video/quicktime");
        f276a.put("wmv", "video/x-ms-wmv");
        f276a.put("txt", "text/plain");
        new C0672b();
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0677t
    /* renamed from: a */
    public C0674d mo11399a(String str, String str2) {
        synchronized (this.f277d) {
            Iterator<C0673c> it = this.f277d.iterator();
            while (it.hasNext()) {
                C0673c next = it.next();
                if (TextUtils.equals(str, next.f279a) || next.f279a == null) {
                    Matcher matcher = next.f280b.matcher(str2);
                    if (matcher.matches()) {
                        if (next.f281c instanceof AbstractC0677t) {
                            return ((AbstractC0677t) next.f281c).mo11399a(str, matcher.group(1));
                        }
                        return new C0674d(str, str2, matcher, next.f281c, next.f282d, null);
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public void mo11400a(String str, AbstractC0676s sVar) {
        mo11401a("GET", str, sVar);
    }

    /* renamed from: a */
    public void mo11401a(String str, String str2, AbstractC0676s sVar) {
        mo11402a(str, str2, sVar, null);
    }

    /* renamed from: a */
    public void mo11402a(String str, String str2, AbstractC0676s sVar, AbstractC0654a aVar) {
        C0673c cVar = new C0673c(null);
        cVar.f280b = Pattern.compile("^" + str2);
        cVar.f281c = sVar;
        cVar.f279a = str;
        cVar.f282d = aVar;
        synchronized (this.f277d) {
            this.f277d.add(cVar);
        }
    }
}
