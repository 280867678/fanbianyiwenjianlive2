package com.xiaomi.push;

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

/* renamed from: com.xiaomi.push.gc */
/* loaded from: classes2.dex */
public abstract class AbstractC6506gc {

    /* renamed from: a */
    private C6512gg f24712a;

    /* renamed from: a */
    private List<C6500fz> f24713a;

    /* renamed from: a */
    private final Map<String, Object> f24714a;

    /* renamed from: d */
    private String f24715d;

    /* renamed from: e */
    private String f24716e;

    /* renamed from: f */
    private String f24717f;

    /* renamed from: g */
    private String f24718g;

    /* renamed from: h */
    private String f24719h;

    /* renamed from: i */
    private String f24720i;

    /* renamed from: a */
    protected static final String f24708a = Locale.getDefault().getLanguage().toLowerCase();

    /* renamed from: b */
    private static String f24710b = null;

    /* renamed from: a */
    public static final DateFormat f24709a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

    /* renamed from: c */
    private static String f24711c = C6520gn.m1728a(5) + "-";

    /* renamed from: a */
    private static long f24707a = 0;

    static {
        f24709a.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public AbstractC6506gc() {
        this.f24715d = f24710b;
        this.f24716e = null;
        this.f24717f = null;
        this.f24718g = null;
        this.f24719h = null;
        this.f24720i = null;
        this.f24713a = new CopyOnWriteArrayList();
        this.f24714a = new HashMap();
        this.f24712a = null;
    }

    public AbstractC6506gc(Bundle bundle) {
        this.f24715d = f24710b;
        this.f24716e = null;
        this.f24717f = null;
        this.f24718g = null;
        this.f24719h = null;
        this.f24720i = null;
        this.f24713a = new CopyOnWriteArrayList();
        this.f24714a = new HashMap();
        this.f24712a = null;
        this.f24717f = bundle.getString("ext_to");
        this.f24718g = bundle.getString("ext_from");
        this.f24719h = bundle.getString("ext_chid");
        this.f24716e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f24713a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C6500fz a = C6500fz.m1820a((Bundle) parcelable);
                if (a != null) {
                    this.f24713a.add(a);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f24712a = new C6512gg(bundle2);
        }
    }

    /* renamed from: i */
    public static synchronized String m1769i() {
        String sb;
        synchronized (AbstractC6506gc.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f24711c);
            long j = f24707a;
            f24707a = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: q */
    public static String m1756q() {
        return f24708a;
    }

    /* renamed from: a */
    public Bundle mo26343a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f24715d)) {
            bundle.putString("ext_ns", this.f24715d);
        }
        if (!TextUtils.isEmpty(this.f24718g)) {
            bundle.putString("ext_from", this.f24718g);
        }
        if (!TextUtils.isEmpty(this.f24717f)) {
            bundle.putString("ext_to", this.f24717f);
        }
        if (!TextUtils.isEmpty(this.f24716e)) {
            bundle.putString("ext_pkt_id", this.f24716e);
        }
        if (!TextUtils.isEmpty(this.f24719h)) {
            bundle.putString("ext_chid", this.f24719h);
        }
        C6512gg ggVar = this.f24712a;
        if (ggVar != null) {
            bundle.putBundle("ext_ERROR", ggVar.m1749a());
        }
        List<C6500fz> list = this.f24713a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            for (C6500fz fzVar : this.f24713a) {
                Bundle a = fzVar.m1823a();
                if (a != null) {
                    i++;
                    bundleArr[i] = a;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* renamed from: a */
    public C6500fz mo1750a(String str) {
        return mo1770a(str, null);
    }

    /* renamed from: a */
    public C6500fz mo1770a(String str, String str2) {
        for (C6500fz fzVar : this.f24713a) {
            if (str2 == null || str2.equals(fzVar.m1814b())) {
                if (str.equals(fzVar.m1821a())) {
                    return fzVar;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C6512gg m1776a() {
        return this.f24712a;
    }

    /* renamed from: a */
    public synchronized Object m1771a(String str) {
        if (this.f24714a == null) {
            return null;
        }
        return this.f24714a.get(str);
    }

    /* renamed from: a */
    public abstract String m1775a();

    /* renamed from: a */
    public synchronized Collection<C6500fz> m1774a() {
        if (this.f24713a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f24713a));
    }

    /* renamed from: a */
    public void m1773a(C6500fz fzVar) {
        this.f24713a.add(fzVar);
    }

    /* renamed from: a */
    public void m1772a(C6512gg ggVar) {
        this.f24712a = ggVar;
    }

    /* renamed from: b */
    public synchronized Collection<String> mo1729b() {
        if (this.f24714a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f24714a.keySet()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC6506gc gcVar = (AbstractC6506gc) obj;
        C6512gg ggVar = this.f24712a;
        if (ggVar == null ? gcVar.f24712a != null : !ggVar.equals(gcVar.f24712a)) {
            return false;
        }
        String str = this.f24718g;
        if (str == null ? gcVar.f24718g != null : !str.equals(gcVar.f24718g)) {
            return false;
        }
        if (!this.f24713a.equals(gcVar.f24713a)) {
            return false;
        }
        String str2 = this.f24716e;
        if (str2 == null ? gcVar.f24716e != null : !str2.equals(gcVar.f24716e)) {
            return false;
        }
        String str3 = this.f24719h;
        if (str3 == null ? gcVar.f24719h != null : !str3.equals(gcVar.f24719h)) {
            return false;
        }
        Map<String, Object> map = this.f24714a;
        if (map == null ? gcVar.f24714a != null : !map.equals(gcVar.f24714a)) {
            return false;
        }
        String str4 = this.f24717f;
        if (str4 == null ? gcVar.f24717f != null : !str4.equals(gcVar.f24717f)) {
            return false;
        }
        String str5 = this.f24715d;
        if (str5 != null) {
            if (str5.equals(gcVar.f24715d)) {
                return true;
            }
        } else if (gcVar.f24715d == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f24715d;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24716e;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f24717f;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f24718g;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f24719h;
        int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f24713a.hashCode()) * 31) + this.f24714a.hashCode()) * 31;
        C6512gg ggVar = this.f24712a;
        if (ggVar != null) {
            i = ggVar.hashCode();
        }
        return hashCode5 + i;
    }

    /* renamed from: j */
    public String m1768j() {
        if ("ID_NOT_AVAILABLE".equals(this.f24716e)) {
            return null;
        }
        if (this.f24716e == null) {
            this.f24716e = m1769i();
        }
        return this.f24716e;
    }

    /* renamed from: k */
    public String m1767k() {
        return this.f24719h;
    }

    /* renamed from: k */
    public void m1766k(String str) {
        this.f24716e = str;
    }

    /* renamed from: l */
    public String m1765l() {
        return this.f24717f;
    }

    /* renamed from: l */
    public void m1764l(String str) {
        this.f24719h = str;
    }

    /* renamed from: m */
    public String m1763m() {
        return this.f24718g;
    }

    /* renamed from: m */
    public void m1762m(String str) {
        this.f24717f = str;
    }

    /* renamed from: n */
    public String m1761n() {
        return this.f24720i;
    }

    /* renamed from: n */
    public void m1760n(String str) {
        this.f24718g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111 A[SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.String m1759o() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.AbstractC6506gc.m1759o():java.lang.String");
    }

    /* renamed from: o */
    public void m1758o(String str) {
        this.f24720i = str;
    }

    /* renamed from: p */
    public String m1757p() {
        return this.f24715d;
    }
}
