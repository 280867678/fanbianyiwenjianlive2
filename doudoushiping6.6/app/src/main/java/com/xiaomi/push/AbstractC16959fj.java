package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amazonaws.util.DateUtils;
import com.xiaomi.mipush.sdk.C16737c;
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

/* renamed from: com.xiaomi.push.fj */
/* loaded from: classes3.dex */
public abstract class AbstractC16959fj {

    /* renamed from: f */
    private String f53374f;

    /* renamed from: g */
    private String f53375g;

    /* renamed from: h */
    private String f53376h;

    /* renamed from: i */
    private String f53377i;

    /* renamed from: j */
    private String f53378j;

    /* renamed from: k */
    private String f53379k;

    /* renamed from: l */
    private List<C16955fg> f53380l;

    /* renamed from: m */
    private final Map<String, Object> f53381m;

    /* renamed from: n */
    private C16962fm f53382n;

    /* renamed from: a */
    protected static final String f53369a = Locale.getDefault().getLanguage().toLowerCase();

    /* renamed from: c */
    private static String f53371c = null;

    /* renamed from: b */
    public static final DateFormat f53370b = new SimpleDateFormat(DateUtils.f9162a);

    /* renamed from: d */
    private static String f53372d = C16970ft.m20488a(5) + C16737c.f52603s;

    /* renamed from: e */
    private static long f53373e = 0;

    static {
        f53370b.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public AbstractC16959fj() {
        this.f53374f = f53371c;
        this.f53375g = null;
        this.f53376h = null;
        this.f53377i = null;
        this.f53378j = null;
        this.f53379k = null;
        this.f53380l = new CopyOnWriteArrayList();
        this.f53381m = new HashMap();
        this.f53382n = null;
    }

    public AbstractC16959fj(Bundle bundle) {
        this.f53374f = f53371c;
        this.f53375g = null;
        this.f53376h = null;
        this.f53377i = null;
        this.f53378j = null;
        this.f53379k = null;
        this.f53380l = new CopyOnWriteArrayList();
        this.f53381m = new HashMap();
        this.f53382n = null;
        this.f53376h = bundle.getString("ext_to");
        this.f53377i = bundle.getString("ext_from");
        this.f53378j = bundle.getString("ext_chid");
        this.f53375g = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f53380l = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C16955fg a = C16955fg.m20566a((Bundle) parcelable);
                if (a != null) {
                    this.f53380l.add(a);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f53382n = new C16962fm(bundle2);
        }
    }

    /* renamed from: j */
    public static synchronized String m20529j() {
        String sb;
        synchronized (AbstractC16959fj.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f53372d);
            long j = f53373e;
            f53373e = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: u */
    public static String m20511u() {
        return f53369a;
    }

    /* renamed from: a */
    public void m20532a(C16955fg fgVar) {
        this.f53380l.add(fgVar);
    }

    /* renamed from: a */
    public void m20531a(C16962fm fmVar) {
        this.f53382n = fmVar;
    }

    /* renamed from: b */
    public Bundle mo20430b() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f53374f)) {
            bundle.putString("ext_ns", this.f53374f);
        }
        if (!TextUtils.isEmpty(this.f53377i)) {
            bundle.putString("ext_from", this.f53377i);
        }
        if (!TextUtils.isEmpty(this.f53376h)) {
            bundle.putString("ext_to", this.f53376h);
        }
        if (!TextUtils.isEmpty(this.f53375g)) {
            bundle.putString("ext_pkt_id", this.f53375g);
        }
        if (!TextUtils.isEmpty(this.f53378j)) {
            bundle.putString("ext_chid", this.f53378j);
        }
        C16962fm fmVar = this.f53382n;
        if (fmVar != null) {
            bundle.putBundle("ext_ERROR", fmVar.m20509a());
        }
        List<C16955fg> list = this.f53380l;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            for (C16955fg fgVar : this.f53380l) {
                Bundle e = fgVar.m20558e();
                if (e != null) {
                    i++;
                    bundleArr[i] = e;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* renamed from: b */
    public C16955fg m20530b(String str, String str2) {
        for (C16955fg fgVar : this.f53380l) {
            if (str2 == null || str2.equals(fgVar.m20561b())) {
                if (str.equals(fgVar.m20567a())) {
                    return fgVar;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public abstract String mo20429c();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC16959fj fjVar = (AbstractC16959fj) obj;
        C16962fm fmVar = this.f53382n;
        if (fmVar == null ? fjVar.f53382n != null : !fmVar.equals(fjVar.f53382n)) {
            return false;
        }
        String str = this.f53377i;
        if (str == null ? fjVar.f53377i != null : !str.equals(fjVar.f53377i)) {
            return false;
        }
        if (!this.f53380l.equals(fjVar.f53380l)) {
            return false;
        }
        String str2 = this.f53375g;
        if (str2 == null ? fjVar.f53375g != null : !str2.equals(fjVar.f53375g)) {
            return false;
        }
        String str3 = this.f53378j;
        if (str3 == null ? fjVar.f53378j != null : !str3.equals(fjVar.f53378j)) {
            return false;
        }
        Map<String, Object> map = this.f53381m;
        if (map == null ? fjVar.f53381m != null : !map.equals(fjVar.f53381m)) {
            return false;
        }
        String str4 = this.f53376h;
        if (str4 == null ? fjVar.f53376h != null : !str4.equals(fjVar.f53376h)) {
            return false;
        }
        String str5 = this.f53374f;
        if (str5 != null) {
            if (str5.equals(fjVar.f53374f)) {
                return true;
            }
        } else if (fjVar.f53374f == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f53374f;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f53375g;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f53376h;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f53377i;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f53378j;
        int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f53380l.hashCode()) * 31) + this.f53381m.hashCode()) * 31;
        C16962fm fmVar = this.f53382n;
        if (fmVar != null) {
            i = fmVar.hashCode();
        }
        return hashCode5 + i;
    }

    /* renamed from: k */
    public String m20528k() {
        if ("ID_NOT_AVAILABLE".equals(this.f53375g)) {
            return null;
        }
        if (this.f53375g == null) {
            this.f53375g = m20529j();
        }
        return this.f53375g;
    }

    /* renamed from: k */
    public void m20527k(String str) {
        this.f53375g = str;
    }

    /* renamed from: l */
    public String m20526l() {
        return this.f53378j;
    }

    /* renamed from: l */
    public void m20525l(String str) {
        this.f53378j = str;
    }

    /* renamed from: m */
    public String m20524m() {
        return this.f53376h;
    }

    /* renamed from: m */
    public void m20523m(String str) {
        this.f53376h = str;
    }

    /* renamed from: n */
    public String m20522n() {
        return this.f53377i;
    }

    /* renamed from: n */
    public void m20521n(String str) {
        this.f53377i = str;
    }

    /* renamed from: o */
    public String m20520o() {
        return this.f53379k;
    }

    /* renamed from: o */
    public void m20519o(String str) {
        this.f53379k = str;
    }

    /* renamed from: p */
    public C16955fg m20517p(String str) {
        return m20530b(str, null);
    }

    /* renamed from: p */
    public C16962fm m20518p() {
        return this.f53382n;
    }

    /* renamed from: q */
    public synchronized Object m20515q(String str) {
        if (this.f53381m == null) {
            return null;
        }
        return this.f53381m.get(str);
    }

    /* renamed from: q */
    public synchronized Collection<C16955fg> m20516q() {
        if (this.f53380l == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f53380l));
    }

    /* renamed from: r */
    public synchronized Collection<String> m20514r() {
        if (this.f53381m == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f53381m.keySet()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111 A[SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.String m20513s() {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.AbstractC16959fj.m20513s():java.lang.String");
    }

    /* renamed from: t */
    public String m20512t() {
        return this.f53374f;
    }
}
