package org.eclipse.jetty.security;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.security.auth.Subject;
import org.eclipse.jetty.security.MappedLoginService;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.util.Scanner;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.security.Credential;

/* renamed from: org.eclipse.jetty.security.n */
/* loaded from: classes.dex */
public class C20645n extends AbstractC20884a {

    /* renamed from: a */
    private static final AbstractC20904e f64119a = C20902d.m3444a(C20645n.class);

    /* renamed from: b */
    private String f64120b;

    /* renamed from: c */
    private AbstractC20925e f64121c;

    /* renamed from: d */
    private Scanner f64122d;

    /* renamed from: e */
    private int f64123e = 0;

    /* renamed from: f */
    private AbstractC20642k f64124f = new C20638g();

    /* renamed from: g */
    private boolean f64125g = true;

    /* renamed from: h */
    private final List<String> f64126h = new ArrayList();

    /* renamed from: i */
    private final Map<String, AbstractC20671ac> f64127i = new HashMap();

    /* renamed from: j */
    private List<AbstractC20648a> f64128j;

    /* renamed from: org.eclipse.jetty.security.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC20648a {
        /* renamed from: a */
        void mo5221a(String str, Credential credential, String[] strArr);

        /* renamed from: d */
        void mo5220d(String str);
    }

    /* renamed from: a */
    public String m5233a() {
        return this.f64120b;
    }

    /* renamed from: a */
    public void m5231a(String str) {
        this.f64120b = str;
    }

    /* renamed from: b */
    public AbstractC20671ac m5226b(String str) {
        return this.f64127i.get(str);
    }

    /* renamed from: b */
    public AbstractC20925e m5227b() throws IOException {
        if (this.f64121c == null) {
            this.f64121c = AbstractC20925e.m3345c(this.f64120b);
        }
        return this.f64121c;
    }

    /* renamed from: a */
    public void m5232a(int i) {
        this.f64123e = i;
    }

    /* renamed from: c */
    public int m5224c() {
        return this.f64123e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m5222d() throws IOException {
        if (this.f64120b != null) {
            if (f64119a.mo3403b()) {
                f64119a.mo3394c("Load " + this + " from " + this.f64120b, new Object[0]);
            }
            Properties properties = new Properties();
            if (m5227b().mo3330a()) {
                properties.load(m5227b().mo3322f());
            }
            HashSet hashSet = new HashSet();
            for (Map.Entry entry : properties.entrySet()) {
                String trim = ((String) entry.getKey()).trim();
                String trim2 = ((String) entry.getValue()).trim();
                String str = null;
                int indexOf = trim2.indexOf(44);
                if (indexOf > 0) {
                    str = trim2.substring(indexOf + 1).trim();
                    trim2 = trim2.substring(0, indexOf).trim();
                }
                if (trim != null && trim.length() > 0 && trim2 != null && trim2.length() > 0) {
                    String[] strArr = AbstractC20642k.f64104a;
                    if (str != null && str.length() > 0) {
                        strArr = str.split(C16737c.f52602r);
                    }
                    hashSet.add(trim);
                    Credential credential = Credential.getCredential(trim2);
                    MappedLoginService.KnownUser knownUser = new MappedLoginService.KnownUser(trim, credential);
                    Subject subject = new Subject();
                    subject.getPrincipals().add(knownUser);
                    subject.getPrivateCredentials().add(credential);
                    if (str != null) {
                        for (String str2 : strArr) {
                            subject.getPrincipals().add(new MappedLoginService.RolePrincipal(str2));
                        }
                    }
                    subject.setReadOnly();
                    this.f64127i.put(trim, this.f64124f.mo5243a(subject, knownUser, strArr));
                    m5230a(trim, credential, strArr);
                }
            }
            synchronized (this.f64126h) {
                if (!this.f64125g) {
                    for (String str3 : this.f64126h) {
                        if (!hashSet.contains(str3)) {
                            this.f64127i.remove(str3);
                            m5223c(str3);
                        }
                    }
                }
                this.f64126h.clear();
                this.f64126h.addAll(hashSet);
            }
            this.f64125g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        if (m5224c() > 0) {
            this.f64122d = new Scanner();
            this.f64122d.m3651a(m5224c());
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(m5227b().mo3323e().getParentFile());
            this.f64122d.m3645a(arrayList);
            this.f64122d.m3648a(new FilenameFilter() { // from class: org.eclipse.jetty.security.n.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    try {
                        return new File(file, str).compareTo(C20645n.this.m5227b().mo3323e()) == 0;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            });
            this.f64122d.m3643a(new Scanner.AbstractC20849a() { // from class: org.eclipse.jetty.security.n.2
                public String toString() {
                    return "PropertyUserStore$Scanner";
                }

                @Override // org.eclipse.jetty.util.Scanner.AbstractC20849a
                /* renamed from: a */
                public void mo3619a(List<String> list) throws Exception {
                    if (list != null && !list.isEmpty() && list.size() == 1 && AbstractC20925e.m3345c(list.get(0)).mo3323e().equals(C20645n.this.f64121c.mo3323e())) {
                        C20645n.this.m5222d();
                    }
                }
            });
            this.f64122d.m3635b(true);
            this.f64122d.m3642a(false);
            this.f64122d.start();
            return;
        }
        m5222d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        Scanner scanner = this.f64122d;
        if (scanner != null) {
            scanner.stop();
        }
        this.f64122d = null;
    }

    /* renamed from: a */
    private void m5230a(String str, Credential credential, String[] strArr) {
        List<AbstractC20648a> list = this.f64128j;
        if (list != null) {
            for (AbstractC20648a aVar : list) {
                aVar.mo5221a(str, credential, strArr);
            }
        }
    }

    /* renamed from: c */
    private void m5223c(String str) {
        List<AbstractC20648a> list = this.f64128j;
        if (list != null) {
            for (AbstractC20648a aVar : list) {
                aVar.mo5220d(str);
            }
        }
    }

    /* renamed from: a */
    public void m5229a(AbstractC20648a aVar) {
        if (this.f64128j == null) {
            this.f64128j = new ArrayList();
        }
        this.f64128j.add(aVar);
    }
}
