package org.eclipse.jetty.http;

import com.alipay.sdk.util.C2794j;
import io.fabric.sdk.android.services.common.IdManager;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20594f;
import org.eclipse.jetty.p561io.C20596g;
import org.eclipse.jetty.p561io.C20597h;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.C20966r;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.StringMap;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.http.h */
/* loaded from: classes.dex */
public class C20538h {

    /* renamed from: a */
    public static final String f63362a = "\"\\\n\r\t\f\b%+ ;=";

    /* renamed from: d */
    public static final String f63365d = ", \t";

    /* renamed from: n */
    private final ArrayList<C20547c> f63380n = new ArrayList<>(20);

    /* renamed from: o */
    private final HashMap<AbstractC20592e, C20547c> f63381o = new HashMap<>(32);

    /* renamed from: h */
    private static final AbstractC20904e f63369h = C20902d.m3444a(C20538h.class);

    /* renamed from: b */
    public static final TimeZone f63363b = TimeZone.getTimeZone("GMT");

    /* renamed from: c */
    public static final C20596g f63364c = new C20596g("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);

    /* renamed from: i */
    private static final String[] f63370i = {"Sat", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    /* renamed from: j */
    private static final String[] f63371j = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec", "Jan"};

    /* renamed from: k */
    private static final ThreadLocal<C20545a> f63372k = new ThreadLocal<C20545a>() { // from class: org.eclipse.jetty.http.h.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C20545a initialValue() {
            return new C20545a();
        }
    };

    /* renamed from: l */
    private static final String[] f63373l = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss", "EEE MMM dd HH:mm:ss yyyy", "EEE, dd MMM yyyy HH:mm:ss", "EEE dd MMM yyyy HH:mm:ss zzz", "EEE dd MMM yyyy HH:mm:ss", "EEE MMM dd yyyy HH:mm:ss zzz", "EEE MMM dd yyyy HH:mm:ss", "EEE MMM-dd-yyyy HH:mm:ss zzz", "EEE MMM-dd-yyyy HH:mm:ss", "dd MMM yyyy HH:mm:ss zzz", "dd MMM yyyy HH:mm:ss", "dd-MMM-yy HH:mm:ss zzz", "dd-MMM-yy HH:mm:ss", "MMM dd HH:mm:ss yyyy zzz", "MMM dd HH:mm:ss yyyy", "EEE MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy zzz", "EEE, MMM dd HH:mm:ss yyyy", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss zzz", "EEE dd-MMM-yy HH:mm:ss"};

    /* renamed from: m */
    private static final ThreadLocal<C20546b> f63374m = new ThreadLocal<C20546b>() { // from class: org.eclipse.jetty.http.h.2
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C20546b initialValue() {
            return new C20546b();
        }
    };

    /* renamed from: e */
    public static final String f63366e = m5733a(0L);

    /* renamed from: f */
    public static final AbstractC20592e f63367f = new C20599j(f63366e);

    /* renamed from: g */
    public static final String f63368g = m5717b(0).trim();

    /* renamed from: p */
    private static ConcurrentMap<String, AbstractC20592e> f63375p = new ConcurrentHashMap();

    /* renamed from: q */
    private static int f63376q = Integer.getInteger("org.eclipse.jetty.http.HttpFields.CACHE", 2000).intValue();

    /* renamed from: r */
    private static final Float f63377r = new Float("1.0");

    /* renamed from: s */
    private static final Float f63378s = new Float(IdManager.f55882c);

    /* renamed from: t */
    private static final StringMap f63379t = new StringMap();

    static {
        f63363b.setID("GMT");
        f63364c.m3106a(f63363b);
        f63379t.put((String) null, (Object) f63377r);
        f63379t.put("1.0", (Object) f63377r);
        f63379t.put("1", (Object) f63377r);
        f63379t.put("0.9", (Object) new Float("0.9"));
        f63379t.put("0.8", (Object) new Float("0.8"));
        f63379t.put("0.7", (Object) new Float("0.7"));
        f63379t.put("0.66", (Object) new Float("0.66"));
        f63379t.put("0.6", (Object) new Float("0.6"));
        f63379t.put("0.5", (Object) new Float("0.5"));
        f63379t.put("0.4", (Object) new Float("0.4"));
        f63379t.put("0.33", (Object) new Float("0.33"));
        f63379t.put("0.3", (Object) new Float("0.3"));
        f63379t.put("0.2", (Object) new Float("0.2"));
        f63379t.put("0.1", (Object) new Float("0.1"));
        f63379t.put("0", (Object) f63378s);
        f63379t.put(IdManager.f55882c, (Object) f63378s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.http.h$a */
    /* loaded from: classes.dex */
    public static class C20545a {

        /* renamed from: a */
        private final StringBuilder f63394a;

        /* renamed from: b */
        private final GregorianCalendar f63395b;

        private C20545a() {
            this.f63394a = new StringBuilder(32);
            this.f63395b = new GregorianCalendar(C20538h.f63363b);
        }

        /* renamed from: a */
        public String m5680a(long j) {
            this.f63394a.setLength(0);
            this.f63395b.setTimeInMillis(j);
            int i = this.f63395b.get(7);
            int i2 = this.f63395b.get(5);
            int i3 = this.f63395b.get(2);
            int i4 = this.f63395b.get(1);
            int i5 = this.f63395b.get(11);
            int i6 = this.f63395b.get(12);
            int i7 = this.f63395b.get(13);
            this.f63394a.append(C20538h.f63370i[i]);
            this.f63394a.append(',');
            this.f63394a.append(' ');
            C20975u.m2967a(this.f63394a, i2);
            this.f63394a.append(' ');
            this.f63394a.append(C20538h.f63371j[i3]);
            this.f63394a.append(' ');
            C20975u.m2967a(this.f63394a, i4 / 100);
            C20975u.m2967a(this.f63394a, i4 % 100);
            this.f63394a.append(' ');
            C20975u.m2967a(this.f63394a, i5);
            this.f63394a.append(':');
            C20975u.m2967a(this.f63394a, i6);
            this.f63394a.append(':');
            C20975u.m2967a(this.f63394a, i7);
            this.f63394a.append(" GMT");
            return this.f63394a.toString();
        }

        /* renamed from: a */
        public void m5679a(StringBuilder sb, long j) {
            this.f63395b.setTimeInMillis(j);
            int i = this.f63395b.get(7);
            int i2 = this.f63395b.get(5);
            int i3 = this.f63395b.get(2);
            int i4 = this.f63395b.get(1) % 10000;
            int i5 = (int) ((j / 1000) % 86400);
            int i6 = i5 % 60;
            int i7 = i5 / 60;
            sb.append(C20538h.f63370i[i]);
            sb.append(',');
            sb.append(' ');
            C20975u.m2967a(sb, i2);
            sb.append('-');
            sb.append(C20538h.f63371j[i3]);
            sb.append('-');
            C20975u.m2967a(sb, i4 / 100);
            C20975u.m2967a(sb, i4 % 100);
            sb.append(' ');
            C20975u.m2967a(sb, i7 / 60);
            sb.append(':');
            C20975u.m2967a(sb, i7 % 60);
            sb.append(':');
            C20975u.m2967a(sb, i6);
            sb.append(" GMT");
        }
    }

    /* renamed from: a */
    public static String m5733a(long j) {
        return f63372k.get().m5680a(j);
    }

    /* renamed from: a */
    public static void m5726a(StringBuilder sb, long j) {
        f63372k.get().m5679a(sb, j);
    }

    /* renamed from: b */
    public static String m5717b(long j) {
        StringBuilder sb = new StringBuilder(28);
        m5726a(sb, j);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.http.h$b */
    /* loaded from: classes.dex */
    public static class C20546b {

        /* renamed from: a */
        final SimpleDateFormat[] f63396a;

        private C20546b() {
            this.f63396a = new SimpleDateFormat[C20538h.f63373l.length];
        }

        /* renamed from: a */
        long m5678a(String str) {
            int i = 0;
            int i2 = 0;
            while (true) {
                SimpleDateFormat[] simpleDateFormatArr = this.f63396a;
                if (i2 < simpleDateFormatArr.length) {
                    if (simpleDateFormatArr[i2] == null) {
                        simpleDateFormatArr[i2] = new SimpleDateFormat(C20538h.f63373l[i2], Locale.US);
                        this.f63396a[i2].setTimeZone(C20538h.f63363b);
                    }
                    try {
                        continue;
                        return ((Date) this.f63396a[i2].parseObject(str)).getTime();
                    } catch (Exception unused) {
                        i2++;
                    }
                } else if (!str.endsWith(" GMT")) {
                    return -1L;
                } else {
                    String substring = str.substring(i, str.length() - 4);
                    while (true) {
                        SimpleDateFormat[] simpleDateFormatArr2 = this.f63396a;
                        if (i >= simpleDateFormatArr2.length) {
                            return -1L;
                        }
                        try {
                            return ((Date) simpleDateFormatArr2[i].parseObject(substring)).getTime();
                        } catch (Exception unused2) {
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static long m5732a(String str) {
        return f63374m.get().m5678a(str);
    }

    /* renamed from: j */
    private AbstractC20592e m5688j(String str) {
        AbstractC20592e eVar = f63375p.get(str);
        if (eVar != null) {
            return eVar;
        }
        try {
            C20599j jVar = new C20599j(str, C20975u.f65395d);
            if (f63376q > 0) {
                if (f63375p.size() > f63376q) {
                    f63375p.clear();
                }
                AbstractC20592e putIfAbsent = f63375p.putIfAbsent(str, jVar);
                if (putIfAbsent != null) {
                    return putIfAbsent;
                }
            }
            return jVar;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public Collection<String> m5735a() {
        ArrayList arrayList = new ArrayList(this.f63380n.size());
        Iterator<C20547c> it2 = this.f63380n.iterator();
        while (it2.hasNext()) {
            C20547c next = it2.next();
            if (next != null) {
                arrayList.add(C20597h.m5409d(next.f63397a));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public Enumeration<String> m5718b() {
        final Enumeration enumeration = Collections.enumeration(this.f63381o.keySet());
        return new Enumeration<String>() { // from class: org.eclipse.jetty.http.h.3
            /* renamed from: a */
            public String nextElement() {
                return enumeration.nextElement().toString();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return enumeration.hasMoreElements();
            }
        };
    }

    /* renamed from: c */
    public int m5710c() {
        return this.f63380n.size();
    }

    /* renamed from: a */
    public C20547c m5734a(int i) {
        return this.f63380n.get(i);
    }

    /* renamed from: k */
    private C20547c m5687k(String str) {
        return this.f63381o.get(C20552k.f63577bt.m5427b(str));
    }

    /* renamed from: h */
    private C20547c m5690h(AbstractC20592e eVar) {
        return this.f63381o.get(C20552k.f63577bt.m5426b(eVar));
    }

    /* renamed from: a */
    public boolean m5722a(AbstractC20592e eVar) {
        return this.f63381o.containsKey(C20552k.f63577bt.m5426b(eVar));
    }

    /* renamed from: b */
    public boolean m5716b(String str) {
        return this.f63381o.containsKey(C20552k.f63577bt.m5427b(str));
    }

    /* renamed from: c */
    public String m5709c(String str) {
        C20547c k = m5687k(str);
        if (k == null) {
            return null;
        }
        return k.m5669d();
    }

    /* renamed from: b */
    public String m5713b(AbstractC20592e eVar) {
        C20547c h = m5690h(eVar);
        if (h == null) {
            return null;
        }
        return h.m5669d();
    }

    /* renamed from: c */
    public AbstractC20592e m5706c(AbstractC20592e eVar) {
        C20547c h = m5690h(eVar);
        if (h == null) {
            return null;
        }
        return h.f63398b;
    }

    /* renamed from: d */
    public Collection<String> m5703d(String str) {
        C20547c k = m5687k(str);
        if (k == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (k != null) {
            arrayList.add(k.m5669d());
            k = k.f63399c;
        }
        return arrayList;
    }

    /* renamed from: e */
    public Enumeration<String> m5699e(String str) {
        final C20547c k = m5687k(str);
        if (k == null) {
            return Collections.enumeration(Collections.emptyList());
        }
        return new Enumeration<String>() { // from class: org.eclipse.jetty.http.h.4

            /* renamed from: a */
            C20547c f63384a;

            {
                this.f63384a = k;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f63384a != null;
            }

            /* renamed from: a */
            public String nextElement() throws NoSuchElementException {
                C20547c cVar = this.f63384a;
                if (cVar != null) {
                    this.f63384a = cVar.f63399c;
                    return cVar.m5669d();
                }
                throw new NoSuchElementException();
            }
        };
    }

    /* renamed from: d */
    public Enumeration<String> m5701d(AbstractC20592e eVar) {
        final C20547c h = m5690h(eVar);
        if (h == null) {
            return Collections.enumeration(Collections.emptyList());
        }
        return new Enumeration<String>() { // from class: org.eclipse.jetty.http.h.5

            /* renamed from: a */
            C20547c f63387a;

            {
                this.f63387a = h;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f63387a != null;
            }

            /* renamed from: a */
            public String nextElement() throws NoSuchElementException {
                C20547c cVar = this.f63387a;
                if (cVar != null) {
                    this.f63387a = cVar.f63399c;
                    return cVar.m5669d();
                }
                throw new NoSuchElementException();
            }
        };
    }

    /* renamed from: a */
    public Enumeration<String> m5730a(String str, final String str2) {
        final Enumeration<String> e = m5699e(str);
        if (e == null) {
            return null;
        }
        return new Enumeration<String>() { // from class: org.eclipse.jetty.http.h.6

            /* renamed from: a */
            C20966r f63390a = null;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                C20966r rVar = this.f63390a;
                if (rVar != null && rVar.hasMoreElements()) {
                    return true;
                }
                while (e.hasMoreElements()) {
                    this.f63390a = new C20966r((String) e.nextElement(), str2, false, false);
                    if (this.f63390a.hasMoreElements()) {
                        return true;
                    }
                }
                this.f63390a = null;
                return false;
            }

            /* renamed from: a */
            public String nextElement() throws NoSuchElementException {
                if (hasMoreElements()) {
                    String str3 = (String) this.f63390a.nextElement();
                    return str3 != null ? str3.trim() : str3;
                }
                throw new NoSuchElementException();
            }
        };
    }

    /* renamed from: b */
    public void m5714b(String str, String str2) {
        if (str2 == null) {
            m5696f(str);
        } else {
            m5719a(C20552k.f63577bt.m5427b(str), m5688j(str2));
        }
    }

    /* renamed from: a */
    public void m5720a(AbstractC20592e eVar, String str) {
        m5719a(C20552k.f63577bt.m5426b(eVar), m5688j(str));
    }

    /* renamed from: a */
    public void m5719a(AbstractC20592e eVar, AbstractC20592e eVar2) {
        m5698e(eVar);
        if (eVar2 != null) {
            if (!(eVar instanceof C20594f.C20595a)) {
                eVar = C20552k.f63577bt.m5426b(eVar);
            }
            if (!(eVar2 instanceof C20594f.C20595a)) {
                eVar2 = C20551j.f63448w.m5426b(eVar2).mo5453c();
            }
            C20547c cVar = new C20547c(eVar, eVar2);
            this.f63380n.add(cVar);
            this.f63381o.put(eVar, cVar);
        }
    }

    /* renamed from: a */
    public void m5728a(String str, List<?> list) {
        if (list == null || list.size() == 0) {
            m5696f(str);
            return;
        }
        AbstractC20592e b = C20552k.f63577bt.m5427b(str);
        Object obj = list.get(0);
        if (obj != null) {
            m5719a(b, C20551j.f63448w.m5427b(obj.toString()));
        } else {
            m5698e(b);
        }
        if (list.size() > 1) {
            Iterator<?> it2 = list.iterator();
            it2.next();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next != null) {
                    m5719a(b, C20551j.f63448w.m5427b(next.toString()));
                }
            }
        }
    }

    /* renamed from: c */
    public void m5707c(String str, String str2) throws IllegalArgumentException {
        if (str2 != null) {
            m5711b(C20552k.f63577bt.m5427b(str), m5688j(str2));
        }
    }

    /* renamed from: b */
    public void m5711b(AbstractC20592e eVar, AbstractC20592e eVar2) throws IllegalArgumentException {
        if (eVar2 != null) {
            if (!(eVar instanceof C20594f.C20595a)) {
                eVar = C20552k.f63577bt.m5426b(eVar);
            }
            AbstractC20592e c = eVar.mo5453c();
            if (!(eVar2 instanceof C20594f.C20595a) && C20551j.m5647a(C20552k.f63577bt.m5423d(c))) {
                eVar2 = C20551j.f63448w.m5426b(eVar2);
            }
            AbstractC20592e c2 = eVar2.mo5453c();
            C20547c cVar = null;
            for (C20547c cVar2 = this.f63381o.get(c); cVar2 != null; cVar2 = cVar2.f63399c) {
                cVar = cVar2;
            }
            C20547c cVar3 = new C20547c(c, c2);
            this.f63380n.add(cVar3);
            if (cVar != null) {
                cVar.f63399c = cVar3;
            } else {
                this.f63381o.put(c, cVar3);
            }
        } else {
            throw new IllegalArgumentException("null value");
        }
    }

    /* renamed from: f */
    public void m5696f(String str) {
        m5698e(C20552k.f63577bt.m5427b(str));
    }

    /* renamed from: e */
    public void m5698e(AbstractC20592e eVar) {
        if (!(eVar instanceof C20594f.C20595a)) {
            eVar = C20552k.f63577bt.m5426b(eVar);
        }
        for (C20547c remove = this.f63381o.remove(eVar); remove != null; remove = remove.f63399c) {
            this.f63380n.remove(remove);
        }
    }

    /* renamed from: g */
    public long m5693g(String str) throws NumberFormatException {
        C20547c k = m5687k(str);
        if (k == null) {
            return -1L;
        }
        return k.m5665h();
    }

    /* renamed from: f */
    public long m5695f(AbstractC20592e eVar) throws NumberFormatException {
        C20547c h = m5690h(eVar);
        if (h == null) {
            return -1L;
        }
        return h.m5665h();
    }

    /* renamed from: h */
    public long m5691h(String str) {
        String a;
        C20547c k = m5687k(str);
        if (k == null || (a = m5727a(C20597h.m5409d(k.f63398b), (Map<String, String>) null)) == null) {
            return -1L;
        }
        long a2 = f63374m.get().m5678a(a);
        if (a2 != -1) {
            return a2;
        }
        throw new IllegalArgumentException("Cannot convert date: " + a);
    }

    /* renamed from: a */
    public void m5721a(AbstractC20592e eVar, long j) {
        m5719a(eVar, C20597h.m5418a(j));
    }

    /* renamed from: a */
    public void m5731a(String str, long j) {
        m5719a(C20552k.f63577bt.m5427b(str), C20597h.m5418a(j));
    }

    /* renamed from: b */
    public void m5715b(String str, long j) {
        m5711b(C20552k.f63577bt.m5427b(str), C20597h.m5418a(j));
    }

    /* renamed from: b */
    public void m5712b(AbstractC20592e eVar, long j) {
        m5711b(eVar, C20597h.m5418a(j));
    }

    /* renamed from: c */
    public void m5705c(AbstractC20592e eVar, long j) {
        m5719a(eVar, new C20599j(m5733a(j)));
    }

    /* renamed from: c */
    public void m5708c(String str, long j) {
        m5705c(C20552k.f63577bt.m5427b(str), j);
    }

    /* renamed from: d */
    public void m5702d(String str, long j) {
        m5711b(C20552k.f63577bt.m5427b(str), new C20599j(m5733a(j)));
    }

    /* renamed from: a */
    public void m5724a(C20537g gVar) {
        m5729a(gVar.m5744a(), gVar.m5743b(), gVar.m5741d(), gVar.m5739f(), gVar.m5740e(), gVar.m5742c(), gVar.m5738g(), gVar.m5736i(), gVar.m5737h());
    }

    /* renamed from: a */
    public void m5729a(String str, String str2, String str3, String str4, long j, String str5, boolean z, boolean z2, int i) {
        boolean z3;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Bad cookie name");
        }
        StringBuilder sb = new StringBuilder(128);
        C20966r.m3016a(sb, str, f63362a);
        sb.append('=');
        String sb2 = sb.toString();
        if (str2 != null && str2.length() > 0) {
            C20966r.m3016a(sb, str2, f63362a);
        }
        if (str5 != null && str5.length() > 0) {
            sb.append(";Comment=");
            C20966r.m3016a(sb, str5, f63362a);
        }
        boolean z4 = false;
        if (str4 == null || str4.length() <= 0) {
            z3 = false;
        } else {
            sb.append(";Path=");
            if (str4.trim().startsWith("\"")) {
                sb.append(str4);
            } else {
                C20966r.m3016a(sb, str4, f63362a);
            }
            z3 = true;
        }
        if (str3 != null && str3.length() > 0) {
            sb.append(";Domain=");
            C20966r.m3016a(sb, str3.toLowerCase(Locale.ENGLISH), f63362a);
            z4 = true;
        }
        if (j >= 0) {
            sb.append(";Expires=");
            if (j == 0) {
                sb.append(f63368g);
            } else {
                m5726a(sb, System.currentTimeMillis() + (1000 * j));
            }
            if (i > 0) {
                sb.append(";Max-Age=");
                sb.append(j);
            }
        }
        if (z) {
            sb.append(";Secure");
        }
        if (z2) {
            sb.append(";HttpOnly");
        }
        String sb3 = sb.toString();
        C20547c cVar = null;
        for (C20547c k = m5687k(C20552k.f63511ag); k != null; k = k.f63399c) {
            String obj = k.f63398b == null ? null : k.f63398b.toString();
            if (obj != null && obj.startsWith(sb2)) {
                if (z4 || obj.contains("Domain")) {
                    if (z4) {
                        if (!obj.contains("Domain=" + str3)) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                if (z3 || obj.contains("Path")) {
                    if (z3) {
                        if (obj.contains("Path=" + str4)) {
                        }
                    } else {
                        continue;
                    }
                }
                this.f63380n.remove(k);
                if (cVar == null) {
                    this.f63381o.put(C20552k.f63612cy, k.f63399c);
                } else {
                    cVar.f63399c = k.f63399c;
                }
                m5711b(C20552k.f63612cy, new C20599j(sb3));
                m5719a(C20552k.f63548bQ, f63367f);
            }
            cVar = k;
        }
        m5711b(C20552k.f63612cy, new C20599j(sb3));
        m5719a(C20552k.f63548bQ, f63367f);
    }

    /* renamed from: g */
    public void m5692g(AbstractC20592e eVar) throws IOException {
        for (int i = 0; i < this.f63380n.size(); i++) {
            C20547c cVar = this.f63380n.get(i);
            if (cVar != null) {
                cVar.m5674a(eVar);
            }
        }
        C20597h.m5411c(eVar);
    }

    public String toString() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < this.f63380n.size(); i++) {
                C20547c cVar = this.f63380n.get(i);
                if (cVar != null) {
                    String a = cVar.m5677a();
                    if (a != null) {
                        stringBuffer.append(a);
                    }
                    stringBuffer.append(": ");
                    String d = cVar.m5669d();
                    if (d != null) {
                        stringBuffer.append(d);
                    }
                    stringBuffer.append("\r\n");
                }
            }
            stringBuffer.append("\r\n");
            return stringBuffer.toString();
        } catch (Exception e) {
            f63369h.mo3407a(e);
            return e.toString();
        }
    }

    /* renamed from: d */
    public void m5704d() {
        this.f63380n.clear();
        this.f63381o.clear();
    }

    /* renamed from: a */
    public void m5723a(C20538h hVar) {
        if (hVar != null) {
            Enumeration<String> b = hVar.m5718b();
            while (b.hasMoreElements()) {
                String nextElement = b.nextElement();
                Enumeration<String> e = hVar.m5699e(nextElement);
                while (e.hasMoreElements()) {
                    m5707c(nextElement, e.nextElement());
                }
            }
        }
    }

    /* renamed from: a */
    public static String m5727a(String str, Map<String, String> map) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(59);
        if (indexOf < 0) {
            return str;
        }
        if (map == null) {
            return str.substring(0, indexOf).trim();
        }
        C20966r rVar = new C20966r(str.substring(indexOf), C2794j.f5764b, false, true);
        while (rVar.hasMoreTokens()) {
            C20966r rVar2 = new C20966r(rVar.nextToken(), "= ");
            if (rVar2.hasMoreTokens()) {
                map.put(rVar2.nextToken(), rVar2.hasMoreTokens() ? rVar2.nextToken() : null);
            }
        }
        return str.substring(0, indexOf).trim();
    }

    /* renamed from: i */
    public static Float m5689i(String str) {
        if (str == null) {
            return f63378s;
        }
        int indexOf = str.indexOf(C2794j.f5764b);
        int i = indexOf + 1;
        if (indexOf < 0 || i == str.length()) {
            return f63377r;
        }
        int i2 = i + 1;
        if (str.charAt(i) == 'q') {
            int i3 = i2 + 1;
            Map.Entry entry = f63379t.getEntry(str, i3, str.length() - i3);
            if (entry != null) {
                return (Float) entry.getValue();
            }
        }
        HashMap hashMap = new HashMap(3);
        m5727a(str, hashMap);
        String str2 = (String) hashMap.get("q");
        Float f = (Float) f63379t.get(str2);
        if (f != null) {
            return f;
        }
        try {
            return new Float(str2);
        } catch (Exception unused) {
            return f63377r;
        }
    }

    /* renamed from: a */
    public static List m5725a(Enumeration enumeration) {
        if (enumeration == null || !enumeration.hasMoreElements()) {
            return Collections.EMPTY_LIST;
        }
        Object obj = null;
        Object obj2 = null;
        while (enumeration.hasMoreElements()) {
            String obj3 = enumeration.nextElement().toString();
            Float i = m5689i(obj3);
            if (i.floatValue() >= 0.001d) {
                obj = LazyList.add(obj, obj3);
                obj2 = LazyList.add(obj2, i);
            }
        }
        List list = LazyList.getList(obj, false);
        if (list.size() < 2) {
            return list;
        }
        List list2 = LazyList.getList(obj2, false);
        Float f = f63378s;
        int size = list.size();
        while (true) {
            int i2 = size - 1;
            if (size > 0) {
                Float f2 = (Float) list2.get(i2);
                if (f.compareTo(f2) > 0) {
                    Object obj4 = list.get(i2);
                    int i3 = i2 + 1;
                    list.set(i2, list.get(i3));
                    list.set(i3, obj4);
                    list2.set(i2, list2.get(i3));
                    list2.set(i3, f2);
                    f = f63378s;
                    size = list.size();
                } else {
                    f = f2;
                    size = i2;
                }
            } else {
                list2.clear();
                return list;
            }
        }
    }

    /* renamed from: org.eclipse.jetty.http.h$c */
    /* loaded from: classes.dex */
    public static final class C20547c {

        /* renamed from: a */
        private AbstractC20592e f63397a;

        /* renamed from: b */
        private AbstractC20592e f63398b;

        /* renamed from: c */
        private C20547c f63399c;

        private C20547c(AbstractC20592e eVar, AbstractC20592e eVar2) {
            this.f63397a = eVar;
            this.f63398b = eVar2;
            this.f63399c = null;
        }

        /* renamed from: a */
        public void m5674a(AbstractC20592e eVar) throws IOException {
            AbstractC20592e eVar2 = this.f63397a;
            int i = -1;
            if ((eVar2 instanceof C20594f.C20595a ? ((C20594f.C20595a) eVar2).m5422C() : -1) >= 0) {
                eVar.mo5455b(this.f63397a);
            } else {
                int j = this.f63397a.mo5444j();
                int s = this.f63397a.mo5437s();
                while (j < s) {
                    j++;
                    byte i2 = this.f63397a.mo5353i(j);
                    if (!(i2 == 10 || i2 == 13 || i2 == 58)) {
                        eVar.mo5462a(i2);
                    }
                }
            }
            eVar.mo5462a(AbstractC20557o.f63714a);
            eVar.mo5462a(AbstractC20557o.f63715b);
            AbstractC20592e eVar3 = this.f63398b;
            if (eVar3 instanceof C20594f.C20595a) {
                i = ((C20594f.C20595a) eVar3).m5422C();
            }
            if (i >= 0) {
                eVar.mo5455b(this.f63398b);
            } else {
                int j2 = this.f63398b.mo5444j();
                int s2 = this.f63398b.mo5437s();
                while (j2 < s2) {
                    j2++;
                    byte i3 = this.f63398b.mo5353i(j2);
                    if (!(i3 == 10 || i3 == 13)) {
                        eVar.mo5462a(i3);
                    }
                }
            }
            C20597h.m5411c(eVar);
        }

        /* renamed from: a */
        public String m5677a() {
            return C20597h.m5409d(this.f63397a);
        }

        /* renamed from: b */
        AbstractC20592e m5673b() {
            return this.f63397a;
        }

        /* renamed from: c */
        public int m5671c() {
            return C20552k.f63577bt.m5423d(this.f63397a);
        }

        /* renamed from: d */
        public String m5669d() {
            return C20597h.m5409d(this.f63398b);
        }

        /* renamed from: e */
        public AbstractC20592e m5668e() {
            return this.f63398b;
        }

        /* renamed from: f */
        public int m5667f() {
            return C20551j.f63448w.m5423d(this.f63398b);
        }

        /* renamed from: g */
        public int m5666g() {
            return (int) m5665h();
        }

        /* renamed from: h */
        public long m5665h() {
            return C20597h.m5413b(this.f63398b);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(m5677a());
            sb.append("=");
            sb.append(this.f63398b);
            sb.append(this.f63399c == null ? "" : "->");
            sb.append("]");
            return sb.toString();
        }
    }
}
