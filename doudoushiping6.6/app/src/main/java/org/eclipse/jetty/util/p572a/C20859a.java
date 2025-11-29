package org.eclipse.jetty.util.p572a;

import com.alipay.sdk.util.C2794j;
import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.Bugly;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.C20966r;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.seamless.xhtml.XHTML;

/* renamed from: org.eclipse.jetty.util.a.a */
/* loaded from: classes.dex */
public class C20859a {

    /* renamed from: a */
    static final AbstractC20904e f65010a = C20902d.m3444a(C20859a.class);

    /* renamed from: b */
    public static final C20859a f65011b = new C20859a();

    /* renamed from: c */
    private Map<String, AbstractC20863c> f65012c = new ConcurrentHashMap();

    /* renamed from: d */
    private int f65013d = 1024;

    /* renamed from: org.eclipse.jetty.util.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC20862b {
        /* renamed from: a */
        void mo3537a(Map map);

        /* renamed from: a */
        void mo3536a(AbstractC20866f fVar);
    }

    /* renamed from: org.eclipse.jetty.util.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC20863c {
        /* renamed from: a */
        Object mo3500a(Map map);

        /* renamed from: a */
        void mo3501a(Object obj, AbstractC20866f fVar);
    }

    /* renamed from: org.eclipse.jetty.util.a.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC20864d {
        /* renamed from: a */
        void mo3535a(Appendable appendable);
    }

    /* renamed from: org.eclipse.jetty.util.a.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC20866f {
        /* renamed from: a */
        void mo3534a(Class cls);

        /* renamed from: a */
        void mo3533a(Object obj);

        /* renamed from: a */
        void mo3532a(String str, double d);

        /* renamed from: a */
        void mo3531a(String str, long j);

        /* renamed from: a */
        void mo3530a(String str, Object obj);

        /* renamed from: a */
        void mo3529a(String str, boolean z);
    }

    /* renamed from: org.eclipse.jetty.util.a.a$h */
    /* loaded from: classes.dex */
    public interface AbstractC20868h {
        /* renamed from: a */
        boolean mo3526a();

        /* renamed from: b */
        char mo3525b();

        /* renamed from: c */
        char mo3524c();

        /* renamed from: d */
        char[] mo3523d();
    }

    @Deprecated
    /* renamed from: a */
    public static void m3557a(C20859a aVar) {
    }

    /* renamed from: c */
    protected C20859a m3544c(String str) {
        return this;
    }

    /* renamed from: d */
    protected C20859a m3542d() {
        return this;
    }

    /* renamed from: a */
    public int m3596a() {
        return this.f65013d;
    }

    /* renamed from: a */
    public void m3594a(int i) {
        this.f65013d = i;
    }

    /* renamed from: a */
    public static void m3577a(Class cls, AbstractC20863c cVar) {
        f65011b.m3551b(cls, cVar);
    }

    /* renamed from: b */
    public static C20859a m3554b() {
        return f65011b;
    }

    /* renamed from: a */
    public static String m3576a(Object obj) {
        StringBuilder sb = new StringBuilder(f65011b.m3596a());
        f65011b.m3586a(sb, obj);
        return sb.toString();
    }

    /* renamed from: a */
    public static String m3561a(Map map) {
        StringBuilder sb = new StringBuilder(f65011b.m3596a());
        f65011b.m3583a((Appendable) sb, (Map<?, ?>) map);
        return sb.toString();
    }

    /* renamed from: a */
    public static String m3555a(Object[] objArr) {
        StringBuilder sb = new StringBuilder(f65011b.m3596a());
        f65011b.m3552b(sb, objArr);
        return sb.toString();
    }

    /* renamed from: a */
    public static Object m3575a(String str) {
        return f65011b.m3558a((AbstractC20868h) new C20869i(str), false);
    }

    /* renamed from: a */
    public static Object m3572a(String str, boolean z) {
        return f65011b.m3558a(new C20869i(str), z);
    }

    /* renamed from: a */
    public static Object m3591a(Reader reader) throws IOException {
        return f65011b.m3558a((AbstractC20868h) new C20867g(reader), false);
    }

    /* renamed from: a */
    public static Object m3590a(Reader reader, boolean z) throws IOException {
        return f65011b.m3558a(new C20867g(reader), z);
    }

    @Deprecated
    /* renamed from: a */
    public static Object m3593a(InputStream inputStream) throws IOException {
        return f65011b.m3558a((AbstractC20868h) new C20869i(C20950k.m3095a(inputStream)), false);
    }

    @Deprecated
    /* renamed from: a */
    public static Object m3592a(InputStream inputStream, boolean z) throws IOException {
        return f65011b.m3558a(new C20869i(C20950k.m3095a(inputStream)), z);
    }

    /* renamed from: b */
    public String m3550b(Object obj) {
        StringBuilder sb = new StringBuilder(m3596a());
        m3586a(sb, obj);
        return sb.toString();
    }

    /* renamed from: b */
    public Object m3549b(String str) {
        return m3560a((AbstractC20868h) new C20869i(str));
    }

    @Deprecated
    /* renamed from: a */
    public void m3568a(StringBuffer stringBuffer, Object obj) {
        m3586a((Appendable) stringBuffer, obj);
    }

    /* renamed from: a */
    public void m3586a(Appendable appendable, Object obj) {
        try {
            if (obj == null) {
                appendable.append(Constants.f8361n);
            } else if (obj instanceof Map) {
                m3583a(appendable, (Map) obj);
            } else if (obj instanceof String) {
                m3585a(appendable, (String) obj);
            } else if (obj instanceof Number) {
                m3587a(appendable, (Number) obj);
            } else if (obj instanceof Boolean) {
                m3588a(appendable, (Boolean) obj);
            } else if (obj.getClass().isArray()) {
                m3552b(appendable, obj);
            } else if (obj instanceof Character) {
                m3585a(appendable, obj.toString());
            } else if (obj instanceof AbstractC20862b) {
                m3582a(appendable, (AbstractC20862b) obj);
            } else if (obj instanceof AbstractC20864d) {
                m3580a(appendable, (AbstractC20864d) obj);
            } else {
                AbstractC20863c a = m3579a((Class) obj.getClass());
                if (a != null) {
                    m3581a(appendable, a, obj);
                } else if (obj instanceof Collection) {
                    m3584a(appendable, (Collection) obj);
                } else {
                    m3585a(appendable, obj.toString());
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m3571a(StringBuffer stringBuffer) {
        m3589a((Appendable) stringBuffer);
    }

    /* renamed from: a */
    public void m3589a(Appendable appendable) {
        try {
            appendable.append(Constants.f8361n);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m3563a(StringBuffer stringBuffer, AbstractC20863c cVar, Object obj) {
        m3581a((Appendable) stringBuffer, cVar, obj);
    }

    /* renamed from: a */
    public void m3581a(Appendable appendable, final AbstractC20863c cVar, final Object obj) {
        m3582a(appendable, new AbstractC20862b() { // from class: org.eclipse.jetty.util.a.a.1
            @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20862b
            /* renamed from: a */
            public void mo3537a(Map map) {
            }

            @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20862b
            /* renamed from: a */
            public void mo3536a(AbstractC20866f fVar) {
                cVar.mo3501a(obj, fVar);
            }
        });
    }

    @Deprecated
    /* renamed from: a */
    public void m3564a(StringBuffer stringBuffer, AbstractC20862b bVar) {
        m3582a((Appendable) stringBuffer, bVar);
    }

    /* renamed from: a */
    public void m3582a(Appendable appendable, AbstractC20862b bVar) {
        C20861a aVar = new C20861a(appendable);
        bVar.mo3536a(aVar);
        aVar.m3538a();
    }

    @Deprecated
    /* renamed from: a */
    public void m3562a(StringBuffer stringBuffer, AbstractC20864d dVar) {
        dVar.mo3535a(stringBuffer);
    }

    /* renamed from: a */
    public void m3580a(Appendable appendable, AbstractC20864d dVar) {
        dVar.mo3535a(appendable);
    }

    @Deprecated
    /* renamed from: a */
    public void m3565a(StringBuffer stringBuffer, Map<?, ?> map) {
        m3583a((Appendable) stringBuffer, map);
    }

    /* renamed from: a */
    public void m3583a(Appendable appendable, Map<?, ?> map) {
        try {
            if (map == null) {
                m3589a(appendable);
                return;
            }
            appendable.append('{');
            Iterator<Map.Entry<?, ?>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<?, ?> next = it2.next();
                C20966r.m3017a(appendable, next.getKey().toString());
                appendable.append(':');
                m3586a(appendable, next.getValue());
                if (it2.hasNext()) {
                    appendable.append(',');
                }
            }
            appendable.append('}');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m3566a(StringBuffer stringBuffer, Collection collection) {
        m3584a((Appendable) stringBuffer, collection);
    }

    /* renamed from: a */
    public void m3584a(Appendable appendable, Collection collection) {
        try {
            if (collection == null) {
                m3589a(appendable);
                return;
            }
            appendable.append('[');
            boolean z = true;
            for (Object obj : collection) {
                if (!z) {
                    appendable.append(',');
                }
                z = false;
                m3586a(appendable, obj);
            }
            appendable.append(']');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m3547b(StringBuffer stringBuffer, Object obj) {
        m3552b((Appendable) stringBuffer, obj);
    }

    /* renamed from: b */
    public void m3552b(Appendable appendable, Object obj) {
        try {
            if (obj == null) {
                m3589a(appendable);
                return;
            }
            appendable.append('[');
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                if (i != 0) {
                    appendable.append(',');
                }
                m3586a(appendable, Array.get(obj, i));
            }
            appendable.append(']');
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m3570a(StringBuffer stringBuffer, Boolean bool) {
        m3588a((Appendable) stringBuffer, bool);
    }

    /* renamed from: a */
    public void m3588a(Appendable appendable, Boolean bool) {
        try {
            if (bool == null) {
                m3589a(appendable);
            } else {
                appendable.append(bool.booleanValue() ? "true" : Bugly.SDK_IS_DEV);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m3569a(StringBuffer stringBuffer, Number number) {
        m3587a((Appendable) stringBuffer, number);
    }

    /* renamed from: a */
    public void m3587a(Appendable appendable, Number number) {
        try {
            if (number == null) {
                m3589a(appendable);
            } else {
                appendable.append(String.valueOf(number));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m3567a(StringBuffer stringBuffer, String str) {
        m3585a((Appendable) stringBuffer, str);
    }

    /* renamed from: a */
    public void m3585a(Appendable appendable, String str) {
        if (str == null) {
            m3589a(appendable);
        } else {
            C20966r.m3017a(appendable, str);
        }
    }

    /* renamed from: a */
    protected String m3556a(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2);
    }

    /* renamed from: c */
    protected Map<String, Object> m3545c() {
        return new HashMap();
    }

    /* renamed from: b */
    protected Object[] m3553b(int i) {
        return new Object[i];
    }

    /* renamed from: a */
    protected Object m3578a(Class cls, Map map) {
        if (cls == null || !AbstractC20862b.class.isAssignableFrom(cls)) {
            AbstractC20863c a = m3579a(cls);
            return a != null ? a.mo3500a(map) : map;
        }
        try {
            AbstractC20862b bVar = (AbstractC20862b) cls.newInstance();
            bVar.mo3537a(map);
            return bVar;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public void m3551b(Class cls, AbstractC20863c cVar) {
        this.f65012c.put(cls.getName(), cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        r5 = r5.getSuperclass();
        r0 = r4.f65012c.get(r5.getName());
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c m3579a(java.lang.Class r5) {
        /*
            r4 = this;
            java.util.Map<java.lang.String, org.eclipse.jetty.util.a.a$c> r0 = r4.f65012c
            java.lang.String r1 = r5.getName()
            java.lang.Object r0 = r0.get(r1)
            org.eclipse.jetty.util.a.a$c r0 = (org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c) r0
            if (r0 != 0) goto L16
            org.eclipse.jetty.util.a.a r1 = org.eclipse.jetty.util.p572a.C20859a.f65011b
            if (r4 == r1) goto L16
            org.eclipse.jetty.util.a.a$c r0 = r1.m3579a(r5)
        L16:
            if (r0 != 0) goto L4d
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r5 == r1) goto L4d
            java.lang.Class[] r1 = r5.getInterfaces()
            r2 = 0
        L21:
            if (r0 != 0) goto L3a
            if (r1 == 0) goto L3a
            int r3 = r1.length
            if (r2 >= r3) goto L3a
            java.util.Map<java.lang.String, org.eclipse.jetty.util.a.a$c> r0 = r4.f65012c
            int r3 = r2 + 1
            r2 = r1[r2]
            java.lang.String r2 = r2.getName()
            java.lang.Object r0 = r0.get(r2)
            org.eclipse.jetty.util.a.a$c r0 = (org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c) r0
            r2 = r3
            goto L21
        L3a:
            if (r0 != 0) goto L16
            java.lang.Class r5 = r5.getSuperclass()
            java.util.Map<java.lang.String, org.eclipse.jetty.util.a.a$c> r0 = r4.f65012c
            java.lang.String r1 = r5.getName()
            java.lang.Object r0 = r0.get(r1)
            org.eclipse.jetty.util.a.a$c r0 = (org.eclipse.jetty.util.p572a.C20859a.AbstractC20863c) r0
            goto L16
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p572a.C20859a.m3579a(java.lang.Class):org.eclipse.jetty.util.a.a$c");
    }

    /* renamed from: a */
    public void m3574a(String str, AbstractC20863c cVar) {
        this.f65012c.put(str, cVar);
    }

    /* renamed from: d */
    public AbstractC20863c m3541d(String str) {
        C20859a aVar;
        AbstractC20863c cVar = this.f65012c.get(str);
        return (cVar != null || this == (aVar = f65011b)) ? cVar : aVar.m3541d(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
        if (r4 != '\r') goto L36;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m3558a(org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h r10, boolean r11) {
        /*
            r9 = this;
            if (r11 != 0) goto L7
            java.lang.Object r10 = r9.m3560a(r10)
            return r10
        L7:
            r11 = 0
            r0 = 0
            r1 = 1
            r2 = 0
            r3 = 1
        Lc:
            boolean r4 = r10.mo3526a()
            if (r4 == 0) goto L5e
            char r4 = r10.mo3524c()
            r5 = 3
            r6 = 47
            r7 = 42
            r8 = 2
            if (r2 != r1) goto L2a
            if (r4 == r7) goto L25
            if (r4 == r6) goto L23
            goto L5a
        L23:
            r2 = -1
            goto L5a
        L25:
            if (r3 != r1) goto L30
            r2 = 0
            r3 = 2
            goto L5a
        L2a:
            if (r2 <= r1) goto L3b
            if (r4 == r7) goto L39
            if (r4 == r6) goto L32
        L30:
            r2 = 2
            goto L5a
        L32:
            if (r2 != r5) goto L30
            if (r3 != r8) goto L37
            return r11
        L37:
            r2 = 0
            goto L5a
        L39:
            r2 = 3
            goto L5a
        L3b:
            if (r2 >= 0) goto L46
            r5 = 10
            if (r4 == r5) goto L37
            r5 = 13
            if (r4 == r5) goto L37
            goto L5a
        L46:
            boolean r8 = java.lang.Character.isWhitespace(r4)
            if (r8 != 0) goto L5a
            if (r4 != r6) goto L50
            r2 = 1
            goto L5a
        L50:
            if (r4 != r7) goto L53
            goto L39
        L53:
            if (r11 != 0) goto L5a
            java.lang.Object r11 = r9.m3560a(r10)
            goto Lc
        L5a:
            r10.mo3525b()
            goto Lc
        L5e:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p572a.C20859a.m3558a(org.eclipse.jetty.util.a.a$h, boolean):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r1 != 3) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m3560a(org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
        L2:
            boolean r2 = r10.mo3526a()
            r3 = 0
            if (r2 == 0) goto Lb4
            char r2 = r10.mo3524c()
            r4 = 3
            r5 = 42
            r6 = 2
            r7 = 47
            r8 = 1
            if (r1 != r8) goto L1f
            if (r2 == r5) goto L25
            if (r2 == r7) goto L1c
            goto La5
        L1c:
            r1 = -1
            goto La5
        L1f:
            if (r1 <= r8) goto L2e
            if (r2 == r5) goto L2b
            if (r2 == r7) goto L28
        L25:
            r1 = 2
            goto La5
        L28:
            if (r1 != r4) goto L25
            goto L39
        L2b:
            r1 = 3
            goto La5
        L2e:
            if (r1 >= 0) goto L3b
            r3 = 10
            if (r2 == r3) goto L39
            r3 = 13
            if (r2 == r3) goto L39
            goto La5
        L39:
            r1 = 0
            goto La5
        L3b:
            r4 = 34
            if (r2 == r4) goto Laf
            r4 = 45
            if (r2 == r4) goto Laa
            if (r2 == r7) goto La4
            r4 = 78
            if (r2 == r4) goto L9e
            r4 = 91
            if (r2 == r4) goto L99
            r4 = 102(0x66, float:1.43E-43)
            if (r2 == r4) goto L91
            r4 = 110(0x6e, float:1.54E-43)
            if (r2 == r4) goto L8b
            r4 = 123(0x7b, float:1.72E-43)
            if (r2 == r4) goto L86
            r4 = 116(0x74, float:1.63E-43)
            if (r2 == r4) goto L7e
            r4 = 117(0x75, float:1.64E-43)
            if (r2 == r4) goto L78
            boolean r3 = java.lang.Character.isDigit(r2)
            if (r3 == 0) goto L6c
            java.lang.Number r10 = r9.m3539e(r10)
            return r10
        L6c:
            boolean r3 = java.lang.Character.isWhitespace(r2)
            if (r3 == 0) goto L73
            goto La5
        L73:
            java.lang.Object r10 = r9.m3559a(r10, r2)
            return r10
        L78:
            java.lang.String r0 = "undefined"
            m3548b(r0, r10)
            return r3
        L7e:
            java.lang.String r0 = "true"
            m3548b(r0, r10)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L86:
            java.lang.Object r10 = r9.m3546b(r10)
            return r10
        L8b:
            java.lang.String r0 = "null"
            m3548b(r0, r10)
            return r3
        L91:
            java.lang.String r0 = "false"
            m3548b(r0, r10)
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        L99:
            java.lang.Object r10 = r9.m3543c(r10)
            return r10
        L9e:
            java.lang.String r0 = "NaN"
            m3548b(r0, r10)
            return r3
        La4:
            r1 = 1
        La5:
            r10.mo3525b()
            goto L2
        Laa:
            java.lang.Number r10 = r9.m3539e(r10)
            return r10
        Laf:
            java.lang.String r10 = r9.m3540d(r10)
            return r10
        Lb4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p572a.C20859a.m3560a(org.eclipse.jetty.util.a.a$h):java.lang.Object");
    }

    /* renamed from: a */
    protected Object m3559a(AbstractC20868h hVar, char c) {
        throw new IllegalStateException("unknown char '" + c + "'(" + ((int) c) + ") in " + hVar);
    }

    /* renamed from: b */
    protected Object m3546b(AbstractC20868h hVar) {
        if (hVar.mo3525b() == '{') {
            Map<String, Object> c = m3545c();
            char a = m3573a("\"}", hVar);
            while (true) {
                if (!hVar.mo3526a()) {
                    break;
                } else if (a == '}') {
                    hVar.mo3525b();
                    break;
                } else {
                    String d = m3540d(hVar);
                    m3595a(':', hVar);
                    hVar.mo3525b();
                    c.put(d, m3544c(d).m3560a(hVar));
                    m3573a(",}", hVar);
                    if (hVar.mo3525b() == '}') {
                        break;
                    }
                    a = m3573a("\"}", hVar);
                }
            }
            String str = (String) c.get("x-class");
            if (str != null) {
                AbstractC20863c d2 = m3541d(str);
                if (d2 != null) {
                    return d2.mo3500a(c);
                }
                f65010a.mo3414a("No Convertor for x-class '{}'", str);
            }
            String str2 = (String) c.get(XHTML.ATTR.CLASS);
            if (str2 != null) {
                try {
                    return m3578a(C20958m.m3064a(C20859a.class, str2), c);
                } catch (ClassNotFoundException unused) {
                    f65010a.mo3414a("No Class for '{}'", str2);
                }
            }
            return c;
        }
        throw new IllegalStateException();
    }

    /* renamed from: c */
    protected Object m3543c(AbstractC20868h hVar) {
        if (hVar.mo3525b() == '[') {
            ArrayList arrayList = null;
            Object obj = null;
            boolean z = true;
            int i = 0;
            while (hVar.mo3526a()) {
                char c = hVar.mo3524c();
                if (c != ',') {
                    if (c == ']') {
                        hVar.mo3525b();
                        if (i == 0) {
                            return m3553b(0);
                        }
                        if (i != 1) {
                            return arrayList.toArray(m3553b(arrayList.size()));
                        }
                        Object[] b = m3553b(1);
                        Array.set(b, 0, obj);
                        return b;
                    } else if (Character.isWhitespace(c)) {
                        hVar.mo3525b();
                    } else {
                        i++;
                        if (i == 0) {
                            obj = m3542d().m3560a(hVar);
                        } else if (arrayList == null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(obj);
                            arrayList2.add(m3542d().m3560a(hVar));
                            obj = null;
                            arrayList = arrayList2;
                        } else {
                            arrayList.add(m3542d().m3560a(hVar));
                            obj = null;
                        }
                        z = false;
                    }
                } else if (!z) {
                    hVar.mo3525b();
                    z = true;
                } else {
                    throw new IllegalStateException();
                }
            }
            throw new IllegalStateException("unexpected end of array");
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        if (r4 == '\"') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        if (r4 == '/') goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        if (r4 == '\\') goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
        if (r4 == 'b') goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        if (r4 == 'f') goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
        if (r4 == 'n') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
        if (r4 == 'r') goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
        if (r4 == 't') goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
        if (r4 == 'u') goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
        r13 = r5 + 1;
        r3[r5] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        r13 = r5 + 1;
        r3[r5] = (char) ((((org.eclipse.jetty.util.C20976v.m2952a((byte) r21.mo3525b()) << 12) + (org.eclipse.jetty.util.C20976v.m2952a((byte) r21.mo3525b()) << 8)) + (org.eclipse.jetty.util.C20976v.m2952a((byte) r21.mo3525b()) << 4)) + org.eclipse.jetty.util.C20976v.m2952a((byte) r21.mo3525b()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
        r13 = r5 + 1;
        r3[r5] = '\t';
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
        r13 = r5 + 1;
        r3[r5] = '\r';
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
        r13 = r5 + 1;
        r3[r5] = '\n';
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
        r13 = r5 + 1;
        r3[r5] = '\f';
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ab, code lost:
        r13 = r5 + 1;
        r3[r5] = '\b';
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
        r13 = r5 + 1;
        r3[r5] = '\\';
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b7, code lost:
        r13 = r5 + 1;
        r3[r5] = com.fasterxml.jackson.core.C4781d.f14060a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
        r13 = r5 + 1;
        r3[r5] = kotlin.text.C19749ac.f60351a;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ec -> B:48:0x00ee). Please submit an issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.String m3540d(org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h r21) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p572a.C20859a.m3540d(org.eclipse.jetty.util.a.a$h):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[LOOP:1: B:28:0x0068->B:37:0x0080, LOOP_START] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Number m3539e(org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h r12) {
        /*
            r11 = this;
            r0 = 0
            r2 = 0
            r2 = r0
            r4 = 0
        L5:
            boolean r5 = r12.mo3526a()
            r6 = 46
            r7 = 101(0x65, float:1.42E-43)
            r8 = 69
            r9 = 43
            r10 = 45
            if (r5 == 0) goto L5a
            char r5 = r12.mo3524c()
            if (r5 == r9) goto L49
            if (r5 == r8) goto L33
            if (r5 == r7) goto L33
            if (r5 == r10) goto L49
            if (r5 == r6) goto L33
            switch(r5) {
                case 48: goto L27;
                case 49: goto L27;
                case 50: goto L27;
                case 51: goto L27;
                case 52: goto L27;
                case 53: goto L27;
                case 54: goto L27;
                case 55: goto L27;
                case 56: goto L27;
                case 57: goto L27;
                default: goto L26;
            }
        L26:
            goto L5a
        L27:
            r6 = 10
            long r2 = r2 * r6
            int r5 = r5 + (-48)
            long r5 = (long) r5
            long r2 = r2 + r5
            r12.mo3525b()
            goto L5
        L33:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 16
            r0.<init>(r1)
            if (r4 == 0) goto L3f
            r0.append(r10)
        L3f:
            r0.append(r2)
            r0.append(r5)
            r12.mo3525b()
            goto L5b
        L49:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto L52
            r4 = 1
            r12.mo3525b()
            goto L5
        L52:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "bad number"
            r12.<init>(r0)
            throw r12
        L5a:
            r0 = 0
        L5b:
            if (r0 != 0) goto L68
            if (r4 == 0) goto L63
            r0 = -1
            long r2 = r2 * r0
        L63:
            java.lang.Long r12 = java.lang.Long.valueOf(r2)
            return r12
        L68:
            boolean r1 = r12.mo3526a()
            if (r1 == 0) goto L87
            char r1 = r12.mo3524c()
            if (r1 == r9) goto L80
            if (r1 == r8) goto L80
            if (r1 == r7) goto L80
            if (r1 == r10) goto L80
            if (r1 == r6) goto L80
            switch(r1) {
                case 48: goto L80;
                case 49: goto L80;
                case 50: goto L80;
                case 51: goto L80;
                case 52: goto L80;
                case 53: goto L80;
                case 54: goto L80;
                case 55: goto L80;
                case 56: goto L80;
                case 57: goto L80;
                default: goto L7f;
            }
        L7f:
            goto L87
        L80:
            r0.append(r1)
            r12.mo3525b()
            goto L68
        L87:
            java.lang.Double r12 = new java.lang.Double
            java.lang.String r0 = r0.toString()
            r12.<init>(r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p572a.C20859a.m3539e(org.eclipse.jetty.util.a.a$h):java.lang.Number");
    }

    /* renamed from: a */
    protected void m3595a(char c, AbstractC20868h hVar) {
        while (hVar.mo3526a()) {
            char c2 = hVar.mo3524c();
            if (c2 != c) {
                if (Character.isWhitespace(c2)) {
                    hVar.mo3525b();
                } else {
                    throw new IllegalStateException("Unexpected '" + c2 + " while seeking '" + c + "'");
                }
            } else {
                return;
            }
        }
        throw new IllegalStateException("Expected '" + c + "'");
    }

    /* renamed from: a */
    protected char m3573a(String str, AbstractC20868h hVar) {
        while (hVar.mo3526a()) {
            char c = hVar.mo3524c();
            if (str.indexOf(c) >= 0) {
                return c;
            }
            if (Character.isWhitespace(c)) {
                hVar.mo3525b();
            } else {
                throw new IllegalStateException("Unexpected '" + c + "' while seeking one of '" + str + "'");
            }
        }
        throw new IllegalStateException("Expected one of '" + str + "'");
    }

    /* renamed from: b */
    protected static void m3548b(String str, AbstractC20868h hVar) {
        int i = 0;
        while (hVar.mo3526a() && i < str.length()) {
            char b = hVar.mo3525b();
            i++;
            if (b != str.charAt(i)) {
                throw new IllegalStateException("Unexpected '" + b + " while seeking  \"" + str + "\"");
            }
        }
        if (i < str.length()) {
            throw new IllegalStateException("Expected \"" + str + "\"");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.util.a.a$a */
    /* loaded from: classes.dex */
    public final class C20861a implements AbstractC20866f {

        /* renamed from: a */
        char f65017a;

        /* renamed from: c */
        private final Appendable f65019c;

        private C20861a(Appendable appendable) {
            this.f65017a = '{';
            this.f65019c = appendable;
        }

        /* renamed from: a */
        public void m3538a() {
            try {
                if (this.f65017a == '{') {
                    this.f65019c.append("{}");
                } else if (this.f65017a != 0) {
                    this.f65019c.append(C2794j.f5766d);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20866f
        /* renamed from: a */
        public void mo3533a(Object obj) {
            if (this.f65017a != 0) {
                C20859a.this.m3586a(this.f65019c, obj);
                this.f65017a = (char) 0;
                return;
            }
            throw new IllegalStateException();
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20866f
        /* renamed from: a */
        public void mo3534a(Class cls) {
            try {
                if (this.f65017a != 0) {
                    this.f65019c.append(this.f65017a);
                    this.f65019c.append("\"class\":");
                    C20859a.this.m3586a(this.f65019c, (Object) cls.getName());
                    this.f65017a = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20866f
        /* renamed from: a */
        public void mo3530a(String str, Object obj) {
            try {
                if (this.f65017a != 0) {
                    this.f65019c.append(this.f65017a);
                    C20966r.m3017a(this.f65019c, str);
                    this.f65019c.append(':');
                    C20859a.this.m3586a(this.f65019c, obj);
                    this.f65017a = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20866f
        /* renamed from: a */
        public void mo3532a(String str, double d) {
            try {
                if (this.f65017a != 0) {
                    this.f65019c.append(this.f65017a);
                    C20966r.m3017a(this.f65019c, str);
                    this.f65019c.append(':');
                    C20859a.this.m3587a(this.f65019c, (Number) Double.valueOf(d));
                    this.f65017a = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20866f
        /* renamed from: a */
        public void mo3531a(String str, long j) {
            try {
                if (this.f65017a != 0) {
                    this.f65019c.append(this.f65017a);
                    C20966r.m3017a(this.f65019c, str);
                    this.f65019c.append(':');
                    C20859a.this.m3587a(this.f65019c, (Number) Long.valueOf(j));
                    this.f65017a = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20866f
        /* renamed from: a */
        public void mo3529a(String str, boolean z) {
            try {
                if (this.f65017a != 0) {
                    this.f65019c.append(this.f65017a);
                    C20966r.m3017a(this.f65019c, str);
                    this.f65019c.append(':');
                    C20859a.this.m3588a(this.f65019c, z ? Boolean.TRUE : Boolean.FALSE);
                    this.f65017a = ',';
                    return;
                }
                throw new IllegalStateException();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: org.eclipse.jetty.util.a.a$i */
    /* loaded from: classes.dex */
    public static class C20869i implements AbstractC20868h {

        /* renamed from: a */
        private final String f65024a;

        /* renamed from: b */
        private int f65025b;

        /* renamed from: c */
        private char[] f65026c;

        public C20869i(String str) {
            this.f65024a = str;
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: a */
        public boolean mo3526a() {
            if (this.f65025b < this.f65024a.length()) {
                return true;
            }
            this.f65026c = null;
            return false;
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: b */
        public char mo3525b() {
            String str = this.f65024a;
            int i = this.f65025b;
            this.f65025b = i + 1;
            return str.charAt(i);
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: c */
        public char mo3524c() {
            return this.f65024a.charAt(this.f65025b);
        }

        public String toString() {
            return this.f65024a.substring(0, this.f65025b) + "|||" + this.f65024a.substring(this.f65025b);
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: d */
        public char[] mo3523d() {
            if (this.f65026c == null) {
                this.f65026c = new char[this.f65024a.length()];
            }
            return this.f65026c;
        }
    }

    /* renamed from: org.eclipse.jetty.util.a.a$g */
    /* loaded from: classes.dex */
    public static class C20867g implements AbstractC20868h {

        /* renamed from: a */
        private Reader f65021a;

        /* renamed from: b */
        private int f65022b = -1;

        /* renamed from: c */
        private char[] f65023c;

        public C20867g(Reader reader) {
            this.f65021a = reader;
        }

        /* renamed from: a */
        public void m3528a(Reader reader) {
            this.f65021a = reader;
            this.f65022b = -1;
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: a */
        public boolean mo3526a() {
            m3527e();
            if (this.f65022b >= 0) {
                return true;
            }
            this.f65023c = null;
            return false;
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: b */
        public char mo3525b() {
            m3527e();
            char c = (char) this.f65022b;
            this.f65022b = -1;
            return c;
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: c */
        public char mo3524c() {
            m3527e();
            return (char) this.f65022b;
        }

        /* renamed from: e */
        private void m3527e() {
            if (this.f65022b < 0) {
                try {
                    this.f65022b = this.f65021a.read();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20868h
        /* renamed from: d */
        public char[] mo3523d() {
            if (this.f65023c == null) {
                this.f65023c = new char[1024];
            }
            return this.f65023c;
        }
    }

    /* renamed from: org.eclipse.jetty.util.a.a$e */
    /* loaded from: classes.dex */
    public static class C20865e implements AbstractC20864d {

        /* renamed from: a */
        private String f65020a;

        public C20865e(String str) {
            if (C20859a.f65010a.mo3403b()) {
                C20859a.m3575a(str);
            }
            this.f65020a = str;
        }

        public String toString() {
            return this.f65020a;
        }

        @Override // org.eclipse.jetty.util.p572a.C20859a.AbstractC20864d
        /* renamed from: a */
        public void mo3535a(Appendable appendable) {
            try {
                appendable.append(this.f65020a);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
