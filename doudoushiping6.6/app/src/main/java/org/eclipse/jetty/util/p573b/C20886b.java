package org.eclipse.jetty.util.p573b;

import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.b.b */
/* loaded from: classes.dex */
public class C20886b extends AbstractC20884a implements AbstractC20892d, AbstractC20893e {

    /* renamed from: a */
    private static final AbstractC20904e f65057a = C20902d.m3444a(C20886b.class);

    /* renamed from: b */
    private final List<C20887a> f65058b = new CopyOnWriteArrayList();

    /* renamed from: c */
    private boolean f65059c = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.util.b.b$a */
    /* loaded from: classes.dex */
    public class C20887a {

        /* renamed from: a */
        final Object f65060a;

        /* renamed from: b */
        volatile boolean f65061b = true;

        C20887a(Object obj) {
            this.f65060a = obj;
        }

        public String toString() {
            return "{" + this.f65060a + C16737c.f52602r + this.f65061b + C2794j.f5766d;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        for (C20887a aVar : this.f65058b) {
            if (aVar.f65061b && (aVar.f65060a instanceof AbstractC20896h)) {
                AbstractC20896h hVar = (AbstractC20896h) aVar.f65060a;
                if (!hVar.isRunning()) {
                    hVar.start();
                }
            }
        }
        this.f65059c = true;
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f65059c = false;
        super.doStop();
        ArrayList<C20887a> arrayList = new ArrayList(this.f65058b);
        Collections.reverse(arrayList);
        for (C20887a aVar : arrayList) {
            if (aVar.f65061b && (aVar.f65060a instanceof AbstractC20896h)) {
                AbstractC20896h hVar = (AbstractC20896h) aVar.f65060a;
                if (hVar.isRunning()) {
                    hVar.stop();
                }
            }
        }
    }

    /* renamed from: q */
    public void mo3455q() {
        ArrayList<C20887a> arrayList = new ArrayList(this.f65058b);
        Collections.reverse(arrayList);
        for (C20887a aVar : arrayList) {
            if ((aVar.f65060a instanceof AbstractC20892d) && aVar.f65061b) {
                ((AbstractC20892d) aVar.f65060a).mo3455q();
            }
        }
        this.f65058b.clear();
    }

    /* renamed from: c */
    public boolean m3484c(Object obj) {
        for (C20887a aVar : this.f65058b) {
            if (aVar.f65060a == obj) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m3483d(Object obj) {
        for (C20887a aVar : this.f65058b) {
            if (aVar.f65060a == obj) {
                return aVar.f65061b;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean mo3492a(Object obj) {
        return m3491a(obj, !(obj instanceof AbstractC20896h) || !((AbstractC20896h) obj).isStarted());
    }

    /* renamed from: a */
    public boolean m3491a(Object obj, boolean z) {
        if (m3484c(obj)) {
            return false;
        }
        C20887a aVar = new C20887a(obj);
        aVar.f65061b = z;
        this.f65058b.add(aVar);
        if (!(obj instanceof AbstractC20896h)) {
            return true;
        }
        AbstractC20896h hVar = (AbstractC20896h) obj;
        if (!z || !this.f65059c) {
            return true;
        }
        try {
            hVar.start();
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: e */
    public void m3481e(Object obj) {
        for (C20887a aVar : this.f65058b) {
            if (aVar.f65060a == obj) {
                aVar.f65061b = true;
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: f */
    public void m3479f(Object obj) {
        for (C20887a aVar : this.f65058b) {
            if (aVar.f65060a == obj) {
                aVar.f65061b = false;
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: al */
    public Collection<Object> m3489al() {
        return m3482e(Object.class);
    }

    /* renamed from: e */
    public <T> List<T> m3482e(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (C20887a aVar : this.f65058b) {
            if (cls.isInstance(aVar.f65060a)) {
                arrayList.add(aVar.f65060a);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public <T> T m3480f(Class<T> cls) {
        for (C20887a aVar : this.f65058b) {
            if (cls.isInstance(aVar.f65060a)) {
                return (T) aVar.f65060a;
            }
        }
        return null;
    }

    /* renamed from: am */
    public void m3488am() {
        this.f65058b.clear();
    }

    /* renamed from: b */
    public boolean mo3485b(Object obj) {
        for (C20887a aVar : this.f65058b) {
            if (aVar.f65060a == obj) {
                this.f65058b.remove(aVar);
                return true;
            }
        }
        return false;
    }

    /* renamed from: an */
    public void m3487an() {
        try {
            mo3151a((Appendable) System.err, "");
        } catch (IOException e) {
            f65057a.mo3407a(e);
        }
    }

    /* renamed from: m */
    public String mo3150m() {
        return m3490a((AbstractC20893e) this);
    }

    /* renamed from: a */
    public static String m3490a(AbstractC20893e eVar) {
        StringBuilder sb = new StringBuilder();
        try {
            eVar.mo3151a(sb, "");
        } catch (IOException e) {
            f65057a.mo3407a(e);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public void m3486b(Appendable appendable) throws IOException {
        mo3151a(appendable, "");
    }

    /* renamed from: a */
    protected void mo3495a(Appendable appendable) throws IOException {
        appendable.append(String.valueOf(this)).append(" - ").append(getState()).append("\n");
    }

    /* renamed from: a */
    public static void m3494a(Appendable appendable, Object obj) throws IOException {
        try {
            if (obj instanceof AbstractC20896h) {
                appendable.append(String.valueOf(obj)).append(" - ").append(AbstractC20884a.getState((AbstractC20896h) obj)).append("\n");
            } else {
                appendable.append(String.valueOf(obj)).append("\n");
            }
        } catch (Throwable th) {
            appendable.append(" => ").append(th.toString()).append('\n');
        }
    }

    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        mo3495a(appendable);
        int size = this.f65058b.size();
        if (size != 0) {
            int i = 0;
            for (C20887a aVar : this.f65058b) {
                i++;
                appendable.append(str).append(" +- ");
                if (!aVar.f65061b) {
                    m3494a(appendable, aVar.f65060a);
                } else if (aVar.f65060a instanceof AbstractC20893e) {
                    AbstractC20893e eVar = (AbstractC20893e) aVar.f65060a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(i == size ? "    " : " |  ");
                    eVar.mo3151a(appendable, sb.toString());
                } else {
                    m3494a(appendable, aVar.f65060a);
                }
            }
            if (i != size) {
                appendable.append(str).append(" |\n");
            }
        }
    }

    /* renamed from: a */
    public static void m3493a(Appendable appendable, String str, Collection<?>... collectionArr) throws IOException {
        if (collectionArr.length != 0) {
            int i = 0;
            for (Collection<?> collection : collectionArr) {
                i += collection.size();
            }
            if (i != 0) {
                int i2 = 0;
                for (Collection<?> collection2 : collectionArr) {
                    for (Object obj : collection2) {
                        i2++;
                        appendable.append(str).append(" +- ");
                        if (obj instanceof AbstractC20893e) {
                            AbstractC20893e eVar = (AbstractC20893e) obj;
                            StringBuilder sb = new StringBuilder();
                            sb.append(str);
                            sb.append(i2 == i ? "    " : " |  ");
                            eVar.mo3151a(appendable, sb.toString());
                        } else {
                            m3494a(appendable, obj);
                        }
                    }
                    if (i2 != i) {
                        appendable.append(str).append(" |\n");
                    }
                }
            }
        }
    }
}
