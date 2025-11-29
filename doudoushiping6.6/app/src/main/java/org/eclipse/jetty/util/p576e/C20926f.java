package org.eclipse.jetty.util.p576e;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.StringTokenizer;

/* renamed from: org.eclipse.jetty.util.e.f */
/* loaded from: classes.dex */
public class C20926f extends AbstractC20925e {

    /* renamed from: a */
    private AbstractC20925e[] f65145a;

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3325c(AbstractC20925e eVar) throws MalformedURLException {
        return false;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: d */
    public long mo3324d() {
        return -1L;
    }

    public C20926f() {
        this.f65145a = new AbstractC20925e[0];
    }

    public C20926f(AbstractC20925e... eVarArr) {
        AbstractC20925e[] eVarArr2;
        ArrayList arrayList = new ArrayList();
        for (AbstractC20925e eVar : eVarArr) {
            if (eVar != null) {
                if (eVar instanceof C20926f) {
                    for (AbstractC20925e eVar2 : ((C20926f) eVar).m3331m()) {
                        arrayList.add(eVar2);
                    }
                } else {
                    arrayList.add(eVar);
                }
            }
        }
        this.f65145a = (AbstractC20925e[]) arrayList.toArray(new AbstractC20925e[arrayList.size()]);
        for (AbstractC20925e eVar3 : this.f65145a) {
            if (!eVar3.mo3330a() || !eVar3.mo3326c()) {
                throw new IllegalArgumentException(eVar3 + " is not an existing directory.");
            }
        }
    }

    public C20926f(String[] strArr) {
        this.f65145a = new AbstractC20925e[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            try {
                this.f65145a[i] = AbstractC20925e.m3345c(strArr[i]);
                if (!this.f65145a[i].mo3330a() || !this.f65145a[i].mo3326c()) {
                    throw new IllegalArgumentException(this.f65145a[i] + " is not an existing directory.");
                }
            } catch (IllegalArgumentException e) {
                throw e;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public C20926f(String str) {
        m3333f(str);
    }

    /* renamed from: m */
    public AbstractC20925e[] m3331m() {
        return this.f65145a;
    }

    /* renamed from: a */
    public void m3334a(AbstractC20925e[] eVarArr) {
        if (eVarArr == null) {
            eVarArr = new AbstractC20925e[0];
        }
        this.f65145a = eVarArr;
    }

    /* renamed from: f */
    public void m3333f(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",;");
        int countTokens = stringTokenizer.countTokens();
        if (countTokens != 0) {
            this.f65145a = new AbstractC20925e[countTokens];
            int i = 0;
            while (stringTokenizer.hasMoreTokens()) {
                try {
                    this.f65145a[i] = AbstractC20925e.m3345c(stringTokenizer.nextToken().trim());
                    if (!this.f65145a[i].mo3330a() || !this.f65145a[i].mo3326c()) {
                        throw new IllegalArgumentException(this.f65145a[i] + " is not an existing directory.");
                    }
                    i++;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
            return;
        }
        throw new IllegalArgumentException("ResourceCollection@setResourcesAsCSV(String)  argument must be a string containing one or more comma-separated resource strings.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public AbstractC20925e mo3329a(String str) throws IOException, MalformedURLException {
        if (this.f65145a == null) {
            throw new IllegalStateException("*resources* not set.");
        } else if (str == null) {
            throw new MalformedURLException();
        } else if (str.length() == 0 || "/".equals(str)) {
            return this;
        } else {
            int i = 0;
            AbstractC20925e eVar = null;
            while (true) {
                AbstractC20925e[] eVarArr = this.f65145a;
                if (i >= eVarArr.length) {
                    break;
                }
                eVar = eVarArr[i].mo3329a(str);
                if (!eVar.mo3330a()) {
                    i++;
                } else if (!eVar.mo3326c()) {
                    return eVar;
                }
            }
            int i2 = i + 1;
            ArrayList arrayList = null;
            while (true) {
                AbstractC20925e[] eVarArr2 = this.f65145a;
                if (i2 >= eVarArr2.length) {
                    break;
                }
                AbstractC20925e a = eVarArr2[i2].mo3329a(str);
                if (a.mo3330a() && a.mo3326c()) {
                    if (eVar != null) {
                        arrayList = new ArrayList();
                        arrayList.add(eVar);
                        eVar = null;
                    }
                    arrayList.add(a);
                }
                i2++;
            }
            if (eVar != null) {
                return eVar;
            }
            if (arrayList != null) {
                return new C20926f((AbstractC20925e[]) arrayList.toArray(new AbstractC20925e[arrayList.size()]));
            }
            return null;
        }
    }

    /* renamed from: g */
    protected Object m3332g(String str) throws IOException, MalformedURLException {
        int i = 0;
        AbstractC20925e eVar = null;
        while (true) {
            AbstractC20925e[] eVarArr = this.f65145a;
            if (i >= eVarArr.length) {
                break;
            }
            eVar = eVarArr[i].mo3329a(str);
            if (!eVar.mo3330a()) {
                i++;
            } else if (!eVar.mo3326c()) {
                return eVar;
            }
        }
        int i2 = i + 1;
        ArrayList arrayList = null;
        while (true) {
            AbstractC20925e[] eVarArr2 = this.f65145a;
            if (i2 >= eVarArr2.length) {
                break;
            }
            AbstractC20925e a = eVarArr2[i2].mo3329a(str);
            if (a.mo3330a() && a.mo3326c()) {
                if (eVar != null) {
                    arrayList = new ArrayList();
                    arrayList.add(eVar);
                }
                arrayList.add(a);
            }
            i2++;
        }
        if (eVar != null) {
            return eVar;
        }
        if (arrayList != null) {
            return arrayList;
        }
        return null;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: h */
    public boolean mo3320h() throws SecurityException {
        throw new UnsupportedOperationException();
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3330a() {
        if (this.f65145a != null) {
            return true;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: e */
    public File mo3323e() throws IOException {
        AbstractC20925e[] eVarArr = this.f65145a;
        if (eVarArr != null) {
            for (AbstractC20925e eVar : eVarArr) {
                File e = eVar.mo3323e();
                if (e != null) {
                    return e;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: f */
    public InputStream mo3322f() throws IOException {
        AbstractC20925e[] eVarArr = this.f65145a;
        if (eVarArr != null) {
            for (AbstractC20925e eVar : eVarArr) {
                InputStream f = eVar.mo3322f();
                if (f != null) {
                    return f;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: l */
    public String mo3318l() {
        AbstractC20925e[] eVarArr = this.f65145a;
        if (eVarArr != null) {
            for (AbstractC20925e eVar : eVarArr) {
                String l = eVar.mo3318l();
                if (l != null) {
                    return l;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: g */
    public OutputStream mo3321g() throws IOException, SecurityException {
        AbstractC20925e[] eVarArr = this.f65145a;
        if (eVarArr != null) {
            for (AbstractC20925e eVar : eVarArr) {
                OutputStream g = eVar.mo3321g();
                if (g != null) {
                    return g;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: p */
    public URL mo3316p() {
        AbstractC20925e[] eVarArr = this.f65145a;
        if (eVarArr != null) {
            for (AbstractC20925e eVar : eVarArr) {
                URL p = eVar.mo3316p();
                if (p != null) {
                    return p;
                }
            }
            return null;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3326c() {
        if (this.f65145a != null) {
            return true;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: b */
    public long mo3327b() {
        AbstractC20925e[] eVarArr = this.f65145a;
        if (eVarArr != null) {
            for (AbstractC20925e eVar : eVarArr) {
                long b = eVar.mo3327b();
                if (b != -1) {
                    return b;
                }
            }
            return -1L;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: i */
    public String[] mo3319i() {
        if (this.f65145a != null) {
            HashSet hashSet = new HashSet();
            for (AbstractC20925e eVar : this.f65145a) {
                for (String str : eVar.mo3319i()) {
                    hashSet.add(str);
                }
            }
            String[] strArr = (String[]) hashSet.toArray(new String[hashSet.size()]);
            Arrays.sort(strArr);
            return strArr;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    public void aq_() {
        AbstractC20925e[] eVarArr = this.f65145a;
        if (eVarArr != null) {
            for (AbstractC20925e eVar : eVarArr) {
                eVar.aq_();
            }
            return;
        }
        throw new IllegalStateException("*resources* not set.");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3328a(AbstractC20925e eVar) throws SecurityException {
        throw new UnsupportedOperationException();
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public void mo3335a(File file) throws IOException {
        int length = this.f65145a.length;
        while (true) {
            int i = length - 1;
            if (length > 0) {
                this.f65145a[i].mo3335a(file);
                length = i;
            } else {
                return;
            }
        }
    }

    public String toString() {
        AbstractC20925e[] eVarArr = this.f65145a;
        return eVarArr == null ? "[]" : String.valueOf(Arrays.asList(eVarArr));
    }
}
