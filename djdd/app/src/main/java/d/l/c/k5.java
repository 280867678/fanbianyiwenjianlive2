package d.l.c;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class k5 {

    /* renamed from: b  reason: collision with root package name */
    private String f10526b;

    /* renamed from: c  reason: collision with root package name */
    private String f10527c;

    /* renamed from: d  reason: collision with root package name */
    private String f10528d;

    /* renamed from: e  reason: collision with root package name */
    private String f10529e;

    /* renamed from: f  reason: collision with root package name */
    private String f10530f;

    /* renamed from: g  reason: collision with root package name */
    private String f10531g;

    /* renamed from: h  reason: collision with root package name */
    private List<h5> f10532h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, Object> f10533i;

    /* renamed from: j  reason: collision with root package name */
    private o5 f10534j;

    /* renamed from: k  reason: collision with root package name */
    protected static final String f10525k = Locale.getDefault().getLanguage().toLowerCase();
    private static String l = null;

    /* renamed from: a  reason: collision with root package name */
    public static final DateFormat f10524a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    private static String m = v5.a(5) + "-";
    private static long n = 0;

    static {
        f10524a.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public k5() {
        this.f10526b = l;
        this.f10527c = null;
        this.f10528d = null;
        this.f10529e = null;
        this.f10530f = null;
        this.f10531g = null;
        this.f10532h = new CopyOnWriteArrayList();
        this.f10533i = new HashMap();
        this.f10534j = null;
    }

    public k5(Bundle bundle) {
        this.f10526b = l;
        this.f10527c = null;
        this.f10528d = null;
        this.f10529e = null;
        this.f10530f = null;
        this.f10531g = null;
        this.f10532h = new CopyOnWriteArrayList();
        this.f10533i = new HashMap();
        this.f10534j = null;
        this.f10528d = bundle.getString("ext_to");
        this.f10529e = bundle.getString("ext_from");
        this.f10530f = bundle.getString("ext_chid");
        this.f10527c = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f10532h = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                h5 a2 = h5.a((Bundle) parcelable);
                if (a2 != null) {
                    this.f10532h.add(a2);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f10534j = new o5(bundle2);
        }
    }

    public static synchronized String j() {
        String sb;
        synchronized (k5.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m);
            long j2 = n;
            n = 1 + j2;
            sb2.append(Long.toString(j2));
            sb = sb2.toString();
        }
        return sb;
    }

    public static String k() {
        return f10525k;
    }

    /* renamed from: a */
    public Bundle mo5839a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f10526b)) {
            bundle.putString("ext_ns", this.f10526b);
        }
        if (!TextUtils.isEmpty(this.f10529e)) {
            bundle.putString("ext_from", this.f10529e);
        }
        if (!TextUtils.isEmpty(this.f10528d)) {
            bundle.putString("ext_to", this.f10528d);
        }
        if (!TextUtils.isEmpty(this.f10527c)) {
            bundle.putString("ext_pkt_id", this.f10527c);
        }
        if (!TextUtils.isEmpty(this.f10530f)) {
            bundle.putString("ext_chid", this.f10530f);
        }
        o5 o5Var = this.f10534j;
        if (o5Var != null) {
            bundle.putBundle("ext_ERROR", o5Var.a());
        }
        List<h5> list = this.f10532h;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i2 = 0;
            for (h5 h5Var : this.f10532h) {
                Bundle a2 = h5Var.a();
                if (a2 != null) {
                    i2++;
                    bundleArr[i2] = a2;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    public h5 a(String str) {
        return a(str, null);
    }

    public h5 a(String str, String str2) {
        for (h5 h5Var : this.f10532h) {
            if (str2 == null || str2.equals(h5Var.b())) {
                if (str.equals(h5Var.m5718a())) {
                    return h5Var;
                }
            }
        }
        return null;
    }

    public o5 a() {
        return this.f10534j;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized Object m5811a(String str) {
        if (this.f10533i == null) {
            return null;
        }
        return this.f10533i.get(str);
    }

    /* renamed from: a  reason: collision with other method in class */
    public abstract String m5812a();

    /* renamed from: a  reason: collision with other method in class */
    public synchronized Collection<h5> m5813a() {
        if (this.f10532h == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f10532h));
    }

    public void a(h5 h5Var) {
        this.f10532h.add(h5Var);
    }

    public void a(o5 o5Var) {
        this.f10534j = o5Var;
    }

    public synchronized Collection<String> b() {
        if (this.f10533i == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f10533i.keySet()));
    }

    public void b(String str) {
        this.f10527c = str;
    }

    public String c() {
        if ("ID_NOT_AVAILABLE".equals(this.f10527c)) {
            return null;
        }
        if (this.f10527c == null) {
            this.f10527c = j();
        }
        return this.f10527c;
    }

    public void c(String str) {
        this.f10530f = str;
    }

    public String d() {
        return this.f10530f;
    }

    public void d(String str) {
        this.f10528d = str;
    }

    public String e() {
        return this.f10528d;
    }

    public void e(String str) {
        this.f10529e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k5 k5Var = (k5) obj;
        o5 o5Var = this.f10534j;
        if (o5Var == null ? k5Var.f10534j != null : !o5Var.equals(k5Var.f10534j)) {
            return false;
        }
        String str = this.f10529e;
        if (str == null ? k5Var.f10529e != null : !str.equals(k5Var.f10529e)) {
            return false;
        }
        if (!this.f10532h.equals(k5Var.f10532h)) {
            return false;
        }
        String str2 = this.f10527c;
        if (str2 == null ? k5Var.f10527c != null : !str2.equals(k5Var.f10527c)) {
            return false;
        }
        String str3 = this.f10530f;
        if (str3 == null ? k5Var.f10530f != null : !str3.equals(k5Var.f10530f)) {
            return false;
        }
        Map<String, Object> map = this.f10533i;
        if (map == null ? k5Var.f10533i != null : !map.equals(k5Var.f10533i)) {
            return false;
        }
        String str4 = this.f10528d;
        if (str4 == null ? k5Var.f10528d != null : !str4.equals(k5Var.f10528d)) {
            return false;
        }
        String str5 = this.f10526b;
        String str6 = k5Var.f10526b;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return true;
            }
        } else if (str6 == null) {
            return true;
        }
        return false;
    }

    public String f() {
        return this.f10529e;
    }

    public void f(String str) {
        this.f10531g = str;
    }

    public String g() {
        return this.f10531g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.String h() {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.k5.h():java.lang.String");
    }

    public int hashCode() {
        String str = this.f10526b;
        int i2 = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f10527c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10528d;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f10529e;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f10530f;
        int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f10532h.hashCode()) * 31) + this.f10533i.hashCode()) * 31;
        o5 o5Var = this.f10534j;
        if (o5Var != null) {
            i2 = o5Var.hashCode();
        }
        return hashCode5 + i2;
    }

    public String i() {
        return this.f10526b;
    }
}
