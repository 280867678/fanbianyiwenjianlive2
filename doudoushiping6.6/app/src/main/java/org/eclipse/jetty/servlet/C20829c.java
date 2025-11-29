package org.eclipse.jetty.servlet;

import java.io.IOException;
import java.util.EnumSet;
import javax.servlet.DispatcherType;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;

/* renamed from: org.eclipse.jetty.servlet.c */
/* loaded from: classes.dex */
public class C20829c implements AbstractC20893e {

    /* renamed from: a */
    public static final int f64865a = 0;

    /* renamed from: b */
    public static final int f64866b = 1;

    /* renamed from: c */
    public static final int f64867c = 2;

    /* renamed from: d */
    public static final int f64868d = 4;

    /* renamed from: e */
    public static final int f64869e = 8;

    /* renamed from: f */
    public static final int f64870f = 16;

    /* renamed from: g */
    public static final int f64871g = 31;

    /* renamed from: h */
    private int f64872h = 0;

    /* renamed from: i */
    private String f64873i;

    /* renamed from: j */
    private transient C20824b f64874j;

    /* renamed from: k */
    private String[] f64875k;

    /* renamed from: l */
    private String[] f64876l;

    /* renamed from: a */
    public static DispatcherType m3878a(String str) {
        if ("request".equalsIgnoreCase(str)) {
            return DispatcherType.REQUEST;
        }
        if ("forward".equalsIgnoreCase(str)) {
            return DispatcherType.FORWARD;
        }
        if ("include".equalsIgnoreCase(str)) {
            return DispatcherType.INCLUDE;
        }
        if ("error".equalsIgnoreCase(str)) {
            return DispatcherType.ERROR;
        }
        if ("async".equalsIgnoreCase(str)) {
            return DispatcherType.ASYNC;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: org.eclipse.jetty.servlet.c$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C208301 {

        /* renamed from: a */
        static final /* synthetic */ int[] f64877a = new int[DispatcherType.values().length];

        static {
            try {
                f64877a[DispatcherType.REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64877a[DispatcherType.ASYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64877a[DispatcherType.FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64877a[DispatcherType.INCLUDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64877a[DispatcherType.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static int m3875a(DispatcherType dispatcherType) {
        int i = C208301.f64877a[dispatcherType.ordinal()];
        if (i == 1) {
            return 1;
        }
        int i2 = 2;
        if (i == 2) {
            return 16;
        }
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                if (i == 5) {
                    return 8;
                }
                throw new IllegalArgumentException(dispatcherType.toString());
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m3877a(String str, int i) {
        if (m3879a(i)) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.f64875k;
                if (i2 >= strArr.length) {
                    break;
                } else if (strArr[i2] != null && PathMap.match(strArr[i2], str, true)) {
                    return true;
                } else {
                    i2++;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m3879a(int i) {
        int i2 = this.f64872h;
        return i2 == 0 ? i == 1 || (i == 16 && this.f64874j.m3913l()) : (i & i2) != 0;
    }

    /* renamed from: a */
    public String m3880a() {
        return this.f64873i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C20824b m3872b() {
        return this.f64874j;
    }

    /* renamed from: c */
    public String[] m3868c() {
        return this.f64875k;
    }

    /* renamed from: a */
    public void m3876a(EnumSet<DispatcherType> enumSet) {
        this.f64872h = 0;
        if (enumSet != null) {
            if (enumSet.contains(DispatcherType.ERROR)) {
                this.f64872h |= 8;
            }
            if (enumSet.contains(DispatcherType.FORWARD)) {
                this.f64872h |= 2;
            }
            if (enumSet.contains(DispatcherType.INCLUDE)) {
                this.f64872h |= 4;
            }
            if (enumSet.contains(DispatcherType.REQUEST)) {
                this.f64872h |= 1;
            }
            if (enumSet.contains(DispatcherType.ASYNC)) {
                this.f64872h |= 16;
            }
        }
    }

    /* renamed from: b */
    public void m3871b(int i) {
        this.f64872h = i;
    }

    /* renamed from: b */
    public void m3870b(String str) {
        this.f64873i = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m3874a(C20824b bVar) {
        this.f64874j = bVar;
        m3870b(bVar.m3925b());
    }

    /* renamed from: a */
    public void m3873a(String[] strArr) {
        this.f64875k = strArr;
    }

    /* renamed from: c */
    public void m3867c(String str) {
        this.f64875k = new String[]{str};
    }

    /* renamed from: d */
    public String[] m3866d() {
        return this.f64876l;
    }

    /* renamed from: b */
    public void m3869b(String[] strArr) {
        this.f64876l = strArr;
    }

    /* renamed from: d */
    public void m3865d(String str) {
        this.f64876l = new String[]{str};
    }

    public String toString() {
        return C20976v.m2934a(this.f64875k) + "/" + C20976v.m2934a(this.f64876l) + "==" + this.f64872h + "=>" + this.f64873i;
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        appendable.append(String.valueOf(this)).append("\n");
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: m */
    public String mo3150m() {
        return C20886b.m3490a((AbstractC20893e) this);
    }
}
