package io.fabric.sdk.android.services.p462b;

import android.content.Context;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17622j;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: io.fabric.sdk.android.services.b.d */
/* loaded from: classes.dex */
public abstract class AbstractC17582d<T> {

    /* renamed from: a */
    public static final String f55805a = "_";

    /* renamed from: b */
    public static final int f55806b = 8000;

    /* renamed from: c */
    public static final int f55807c = 1;

    /* renamed from: d */
    public static final int f55808d = 100;

    /* renamed from: e */
    protected final Context f55809e;

    /* renamed from: f */
    protected final AbstractC17581c<T> f55810f;

    /* renamed from: g */
    protected final AbstractC17622j f55811g;

    /* renamed from: h */
    protected final AbstractC17591g f55812h;

    /* renamed from: i */
    protected volatile long f55813i;

    /* renamed from: j */
    protected final List<AbstractC17592h> f55814j = new CopyOnWriteArrayList();

    /* renamed from: k */
    private final int f55815k;

    /* renamed from: a */
    protected abstract String mo17980a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public int mo17972c() {
        return 8000;
    }

    public AbstractC17582d(Context context, AbstractC17581c<T> cVar, AbstractC17622j jVar, AbstractC17591g gVar, int i) throws IOException {
        this.f55809e = context.getApplicationContext();
        this.f55810f = cVar;
        this.f55812h = gVar;
        this.f55811g = jVar;
        this.f55813i = this.f55811g.mo17756a();
        this.f55815k = i;
    }

    /* renamed from: a */
    public void m17977a(T t) throws IOException {
        byte[] a = this.f55810f.mo17981a(t);
        m17979a(a.length);
        this.f55812h.mo17943a(a);
    }

    /* renamed from: a */
    public void m17978a(AbstractC17592h hVar) {
        if (hVar != null) {
            this.f55814j.add(hVar);
        }
    }

    /* renamed from: d */
    public boolean m17971d() throws IOException {
        String str;
        boolean z = true;
        if (!this.f55812h.mo17942b()) {
            str = mo17980a();
            this.f55812h.mo17945a(str);
            CommonUtils.m17916a(this.f55809e, 4, C17558d.f55732a, String.format(Locale.US, "generated new file %s", str));
            this.f55813i = this.f55811g.mo17756a();
        } else {
            str = null;
            z = false;
        }
        m17973b(str);
        return z;
    }

    /* renamed from: a */
    private void m17979a(int i) throws IOException {
        if (!this.f55812h.mo17948a(i, mo17972c())) {
            CommonUtils.m17916a(this.f55809e, 4, C17558d.f55732a, String.format(Locale.US, "session analytics events file is %d bytes, new event is %d bytes, this is over flush limit of %d, rolling it over", Integer.valueOf(this.f55812h.mo17950a()), Integer.valueOf(i), Integer.valueOf(mo17972c())));
            m17971d();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public int mo17974b() {
        return this.f55815k;
    }

    /* renamed from: e */
    public long m17970e() {
        return this.f55813i;
    }

    /* renamed from: b */
    private void m17973b(String str) {
        for (AbstractC17592h hVar : this.f55814j) {
            try {
                hVar.mo17956a(str);
            } catch (Exception e) {
                CommonUtils.m17912a(this.f55809e, "One of the roll over listeners threw an exception", e);
            }
        }
    }

    /* renamed from: f */
    public List<File> m17969f() {
        return this.f55812h.mo17949a(1);
    }

    /* renamed from: a */
    public void m17975a(List<File> list) {
        this.f55812h.mo17944a(list);
    }

    /* renamed from: g */
    public void m17968g() {
        AbstractC17591g gVar = this.f55812h;
        gVar.mo17944a(gVar.mo17939e());
        this.f55812h.mo17938f();
    }

    /* renamed from: h */
    public void m17967h() {
        List<File> e = this.f55812h.mo17939e();
        int b = mo17974b();
        if (e.size() > b) {
            int size = e.size() - b;
            CommonUtils.m17914a(this.f55809e, String.format(Locale.US, "Found %d files in  roll over directory, this is greater than %d, deleting %d oldest files", Integer.valueOf(e.size()), Integer.valueOf(b), Integer.valueOf(size)));
            TreeSet treeSet = new TreeSet(new Comparator<C17584a>() { // from class: io.fabric.sdk.android.services.b.d.1
                /* renamed from: a */
                public int compare(C17584a aVar, C17584a aVar2) {
                    return (int) (aVar.f55818b - aVar2.f55818b);
                }
            });
            for (File file : e) {
                treeSet.add(new C17584a(file, m17976a(file.getName())));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = treeSet.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C17584a) it2.next()).f55817a);
                if (arrayList.size() == size) {
                    break;
                }
            }
            this.f55812h.mo17944a(arrayList);
        }
    }

    /* renamed from: a */
    public long m17976a(String str) {
        String[] split = str.split(f55805a);
        if (split.length != 3) {
            return 0L;
        }
        try {
            return Long.valueOf(split[2]).longValue();
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.fabric.sdk.android.services.b.d$a */
    /* loaded from: classes.dex */
    public static class C17584a {

        /* renamed from: a */
        final File f55817a;

        /* renamed from: b */
        final long f55818b;

        public C17584a(File file, long j) {
            this.f55817a = file;
            this.f55818b = j;
        }
    }
}
