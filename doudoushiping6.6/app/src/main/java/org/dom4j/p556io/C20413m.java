package org.dom4j.p556io;

import com.tomatolive.library.utils.ConstantUtils;
import kotlin.text.C19749ac;

/* renamed from: org.dom4j.io.m */
/* loaded from: classes.dex */
public class C20413m implements Cloneable {

    /* renamed from: a */
    protected static final String f62882a = "  ";

    /* renamed from: b */
    private boolean f62883b;

    /* renamed from: c */
    private boolean f62884c;

    /* renamed from: d */
    private String f62885d;

    /* renamed from: e */
    private boolean f62886e;

    /* renamed from: f */
    private String f62887f;

    /* renamed from: g */
    private boolean f62888g;

    /* renamed from: h */
    private boolean f62889h;

    /* renamed from: i */
    private String f62890i;

    /* renamed from: j */
    private boolean f62891j;

    /* renamed from: k */
    private boolean f62892k;

    /* renamed from: l */
    private boolean f62893l;

    /* renamed from: m */
    private int f62894m;

    /* renamed from: n */
    private char f62895n;

    public C20413m() {
        this.f62883b = false;
        this.f62884c = true;
        this.f62885d = "UTF-8";
        this.f62886e = false;
        this.f62887f = null;
        this.f62888g = false;
        this.f62889h = false;
        this.f62890i = "\n";
        this.f62891j = false;
        this.f62892k = false;
        this.f62893l = false;
        this.f62894m = 0;
        this.f62895n = C19749ac.f60351a;
    }

    public C20413m(String str) {
        this.f62883b = false;
        this.f62884c = true;
        this.f62885d = "UTF-8";
        this.f62886e = false;
        this.f62887f = null;
        this.f62888g = false;
        this.f62889h = false;
        this.f62890i = "\n";
        this.f62891j = false;
        this.f62892k = false;
        this.f62893l = false;
        this.f62894m = 0;
        this.f62895n = C19749ac.f60351a;
        this.f62887f = str;
    }

    public C20413m(String str, boolean z) {
        this.f62883b = false;
        this.f62884c = true;
        this.f62885d = "UTF-8";
        this.f62886e = false;
        this.f62887f = null;
        this.f62888g = false;
        this.f62889h = false;
        this.f62890i = "\n";
        this.f62891j = false;
        this.f62892k = false;
        this.f62893l = false;
        this.f62894m = 0;
        this.f62895n = C19749ac.f60351a;
        this.f62887f = str;
        this.f62889h = z;
    }

    public C20413m(String str, boolean z, String str2) {
        this.f62883b = false;
        this.f62884c = true;
        this.f62885d = "UTF-8";
        this.f62886e = false;
        this.f62887f = null;
        this.f62888g = false;
        this.f62889h = false;
        this.f62890i = "\n";
        this.f62891j = false;
        this.f62892k = false;
        this.f62893l = false;
        this.f62894m = 0;
        this.f62895n = C19749ac.f60351a;
        this.f62887f = str;
        this.f62889h = z;
        this.f62885d = str2;
    }

    /* renamed from: a */
    public String m6408a() {
        return this.f62890i;
    }

    /* renamed from: a */
    public void m6405a(String str) {
        this.f62890i = str;
    }

    /* renamed from: b */
    public boolean m6402b() {
        return this.f62889h;
    }

    /* renamed from: a */
    public void m6404a(boolean z) {
        this.f62889h = z;
    }

    /* renamed from: c */
    public String m6398c() {
        return this.f62885d;
    }

    /* renamed from: b */
    public void m6400b(String str) {
        if (str != null) {
            this.f62885d = str;
        }
    }

    /* renamed from: d */
    public boolean m6395d() {
        return this.f62886e;
    }

    /* renamed from: b */
    public void m6399b(boolean z) {
        this.f62886e = z;
    }

    /* renamed from: c */
    public void m6396c(boolean z) {
        this.f62883b = z;
    }

    /* renamed from: e */
    public boolean m6393e() {
        return this.f62883b;
    }

    /* renamed from: d */
    public void m6394d(boolean z) {
        this.f62884c = z;
    }

    /* renamed from: f */
    public boolean m6391f() {
        return this.f62884c;
    }

    /* renamed from: g */
    public boolean m6389g() {
        return this.f62888g;
    }

    /* renamed from: e */
    public void m6392e(boolean z) {
        this.f62888g = z;
    }

    /* renamed from: h */
    public boolean m6387h() {
        return this.f62891j;
    }

    /* renamed from: f */
    public void m6390f(boolean z) {
        this.f62891j = z;
    }

    /* renamed from: i */
    public boolean m6385i() {
        return this.f62892k;
    }

    /* renamed from: g */
    public void m6388g(boolean z) {
        this.f62892k = z;
    }

    /* renamed from: j */
    public String m6383j() {
        return this.f62887f;
    }

    /* renamed from: c */
    public void m6397c(String str) {
        if (str != null && str.length() <= 0) {
            str = null;
        }
        this.f62887f = str;
    }

    /* renamed from: h */
    public void m6386h(boolean z) {
        if (z) {
            this.f62887f = "  ";
        } else {
            this.f62887f = null;
        }
    }

    /* renamed from: a */
    public void m6406a(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        this.f62887f = stringBuffer.toString();
    }

    /* renamed from: k */
    public boolean m6382k() {
        return this.f62893l;
    }

    /* renamed from: i */
    public void m6384i(boolean z) {
        this.f62893l = z;
    }

    /* renamed from: l */
    public int m6381l() {
        return this.f62894m;
    }

    /* renamed from: b */
    public void m6401b(int i) {
        this.f62894m = i;
    }

    /* renamed from: m */
    public char m6380m() {
        return this.f62895n;
    }

    /* renamed from: a */
    public void m6407a(char c) {
        if (c == '\'' || c == '\"') {
            this.f62895n = c;
            return;
        }
        throw new IllegalArgumentException("Invalid attribute quote character (" + c + ")");
    }

    /* renamed from: a */
    public int m6403a(String[] strArr, int i) {
        int length = strArr.length;
        while (i < length) {
            if (!strArr[i].equals("-suppressDeclaration")) {
                if (!strArr[i].equals("-omitEncoding")) {
                    if (!strArr[i].equals("-indent")) {
                        if (!strArr[i].equals("-indentSize")) {
                            if (!strArr[i].startsWith("-expandEmpty")) {
                                if (!strArr[i].equals("-encoding")) {
                                    if (!strArr[i].equals("-newlines")) {
                                        if (!strArr[i].equals("-lineSeparator")) {
                                            if (!strArr[i].equals("-trimText")) {
                                                if (!strArr[i].equals("-padText")) {
                                                    if (!strArr[i].startsWith("-xhtml")) {
                                                        break;
                                                    }
                                                    m6384i(true);
                                                } else {
                                                    m6388g(true);
                                                }
                                            } else {
                                                m6390f(true);
                                            }
                                        } else {
                                            i++;
                                            m6405a(strArr[i]);
                                        }
                                    } else {
                                        m6404a(true);
                                    }
                                } else {
                                    i++;
                                    m6400b(strArr[i]);
                                }
                            } else {
                                m6392e(true);
                            }
                        } else {
                            i++;
                            m6406a(Integer.parseInt(strArr[i]));
                        }
                    } else {
                        i++;
                        m6397c(strArr[i]);
                    }
                } else {
                    m6399b(true);
                }
            } else {
                m6396c(true);
            }
            i++;
        }
        return i;
    }

    /* renamed from: n */
    public static C20413m m6379n() {
        C20413m mVar = new C20413m();
        mVar.m6406a(2);
        mVar.m6404a(true);
        mVar.m6390f(true);
        mVar.m6388g(true);
        return mVar;
    }

    /* renamed from: o */
    public static C20413m m6378o() {
        C20413m mVar = new C20413m();
        mVar.m6386h(false);
        mVar.m6404a(false);
        mVar.m6390f(true);
        return mVar;
    }
}
