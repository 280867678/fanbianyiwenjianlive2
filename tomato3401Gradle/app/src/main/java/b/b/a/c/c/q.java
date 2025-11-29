package b.b.a.c.c;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class q implements t {

    /* renamed from: a  reason: collision with root package name */
    public static Hashtable<String, String> f106a = new Hashtable<>();
    public final ArrayList<c> d = new ArrayList<>();

    /* loaded from: classes2.dex */
    abstract class a extends m {
        public a(q qVar) {
        }
    }

    /* loaded from: classes2.dex */
    class b implements s, t {
        public b() {
        }

        @Override // b.b.a.c.c.t
        public d a(String str, String str2) {
            return q.this.a(str, str2);
        }

        @Override // b.b.a.c.c.s
        public void a(j jVar, n nVar) {
            d a2 = a(jVar.getMethod(), jVar.getPath());
            if (a2 == null) {
                nVar.a(TbsListener.ErrorCode.INFO_DISABLE_X5);
                nVar.end();
                return;
            }
            a2.d.a(jVar, nVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public String f108a;

        /* renamed from: b  reason: collision with root package name */
        public Pattern f109b;
        public s c;
        public b.b.a.c.c.a d;

        public c() {
        }

        public /* synthetic */ c(p pVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static class d {
        public final Matcher c;
        public final s d;
        public final b.b.a.c.c.a e;

        public d(String str, String str2, Matcher matcher, s sVar, b.b.a.c.c.a aVar) {
            this.c = matcher;
            this.d = sVar;
            this.e = aVar;
        }

        public /* synthetic */ d(String str, String str2, Matcher matcher, s sVar, b.b.a.c.c.a aVar, p pVar) {
            this(str, str2, matcher, sVar, aVar);
        }
    }

    static {
        q.class.desiredAssertionStatus();
        new Hashtable();
    }

    public q() {
        f106a.put("js", "application/javascript");
        f106a.put("json", "application/json");
        f106a.put("png", "image/png");
        f106a.put("jpg", "image/jpeg");
        f106a.put("jpeg", "image/jpeg");
        f106a.put("html", "text/html");
        f106a.put("css", "text/css");
        f106a.put("mp4", "video/mp4");
        f106a.put("mov", "video/quicktime");
        f106a.put("wmv", "video/x-ms-wmv");
        f106a.put("txt", "text/plain");
        new b();
    }

    @Override // b.b.a.c.c.t
    public d a(String str, String str2) {
        synchronized (this.d) {
            Iterator<c> it2 = this.d.iterator();
            while (it2.hasNext()) {
                c next = it2.next();
                if (TextUtils.equals(str, next.f108a) || next.f108a == null) {
                    Matcher matcher = next.f109b.matcher(str2);
                    if (matcher.matches()) {
                        if (next.c instanceof t) {
                            return ((t) next.c).a(str, matcher.group(1));
                        }
                        return new d(str, str2, matcher, next.c, next.d, null);
                    }
                }
            }
            return null;
        }
    }

    public void a(String str, s sVar) {
        a("GET", str, sVar);
    }

    public void a(String str, String str2, s sVar) {
        a(str, str2, sVar, null);
    }

    public void a(String str, String str2, s sVar, b.b.a.c.c.a aVar) {
        c cVar = new c(null);
        cVar.f109b = Pattern.compile("^" + str2);
        cVar.c = sVar;
        cVar.f108a = str;
        cVar.d = aVar;
        synchronized (this.d) {
            this.d.add(cVar);
        }
    }
}
