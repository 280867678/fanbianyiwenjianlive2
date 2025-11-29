package d.c.b.a.b;

import a.b.a.g0;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import d.c.b.a.b.c;
import d.c.b.a.e.o;
import d.c.b.a.e.p;
import d.c.b.a.e.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: FileLoader.java */
/* loaded from: classes.dex */
public class b {
    @g0

    /* renamed from: c  reason: collision with root package name */
    private final o f7305c;

    /* renamed from: d  reason: collision with root package name */
    private Context f7306d;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f7304b = new Handler(Looper.getMainLooper());

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, c> f7303a = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbstractC0187b f7307a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f7308b;

        a(AbstractC0187b bVar, File file) {
            this.f7307a = bVar;
            this.f7308b = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7307a.a(this.f7308b.length(), this.f7308b.length());
            this.f7307a.a(p.a(this.f7308b, null));
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: d.c.b.a.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0187b extends c.a {
        File a(String str);

        void a(String str, File file);

        File b(String str);
    }

    public b(Context context, @g0 o oVar) {
        this.f7306d = context;
        this.f7305c = oVar;
    }

    private c b(String str, AbstractC0187b bVar, boolean z) {
        String str2;
        File b2 = bVar != null ? bVar.b(str) : null;
        if (b2 == null) {
            str2 = new File(a(), new String(Base64.encode(str.getBytes(), 0))).getAbsolutePath();
        } else {
            str2 = b2.getAbsolutePath();
        }
        return new c(str, str2, bVar, z);
    }

    public void a(String str, AbstractC0187b bVar) {
        a(str, bVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        String f7310a;

        /* renamed from: b  reason: collision with root package name */
        String f7311b;

        /* renamed from: c  reason: collision with root package name */
        List<AbstractC0187b> f7312c;

        /* renamed from: d  reason: collision with root package name */
        boolean f7313d;

        /* renamed from: e  reason: collision with root package name */
        d.c.b.a.b.c f7314e;

        c(String str, String str2, AbstractC0187b bVar, boolean z) {
            this.f7310a = str;
            this.f7311b = str2;
            this.f7313d = z;
            a(bVar);
        }

        void a(AbstractC0187b bVar) {
            if (bVar != null) {
                if (this.f7312c == null) {
                    this.f7312c = Collections.synchronizedList(new ArrayList());
                }
                this.f7312c.add(bVar);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return ((c) obj).f7310a.equals(this.f7310a);
            }
            return super.equals(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: FileLoader.java */
        /* loaded from: classes.dex */
        public class a implements c.a {
            a() {
            }

            @Override // d.c.b.a.b.c.a
            public void a(long j2, long j3) {
                List<AbstractC0187b> list = c.this.f7312c;
                if (list != null) {
                    for (AbstractC0187b bVar : list) {
                        try {
                            bVar.a(j2, j3);
                        } catch (Throwable th) {
                            r.a(th, "file loader onDownloadProgress error", new Object[0]);
                        }
                    }
                }
            }

            @Override // d.c.b.a.e.p.a
            public void b(p<File> pVar) {
                List<AbstractC0187b> list = c.this.f7312c;
                if (list != null) {
                    for (AbstractC0187b bVar : list) {
                        try {
                            bVar.b(pVar);
                        } catch (Throwable th) {
                            r.a(th, "file loader onErrorResponse error", new Object[0]);
                        }
                    }
                    c.this.f7312c.clear();
                }
                b.this.f7303a.remove(c.this.f7310a);
            }

            @Override // d.c.b.a.e.p.a
            public void a(p<File> pVar) {
                List<AbstractC0187b> list = c.this.f7312c;
                if (list != null) {
                    for (AbstractC0187b bVar : list) {
                        try {
                            bVar.a(pVar);
                        } catch (Throwable th) {
                            r.a(th, "file loader onResponse error", new Object[0]);
                        }
                        try {
                            bVar.a(c.this.f7310a, pVar.f7462a);
                        } catch (Throwable th2) {
                            r.a(th2, "file loader putFile error", new Object[0]);
                        }
                    }
                    c.this.f7312c.clear();
                }
                b.this.f7303a.remove(c.this.f7310a);
            }
        }

        void a() {
            this.f7314e = new d.c.b.a.b.c(this.f7311b, this.f7310a, new a());
            d.c.b.a.b.c cVar = this.f7314e;
            cVar.setTag("FileLoader#" + this.f7310a);
            b.this.f7305c.a(this.f7314e);
        }
    }

    public void a(String str, AbstractC0187b bVar, boolean z) {
        c cVar;
        if (!TextUtils.isEmpty(str)) {
            if (!a(str) || (cVar = this.f7303a.get(str)) == null) {
                File a2 = bVar.a(str);
                if (a2 == null || bVar == null) {
                    a(b(str, bVar, z));
                } else {
                    this.f7304b.post(new a(bVar, a2));
                }
            } else {
                cVar.a(bVar);
            }
        }
    }

    private void a(c cVar) {
        if (cVar != null) {
            cVar.a();
            this.f7303a.put(cVar.f7310a, cVar);
        }
    }

    private boolean a(String str) {
        return this.f7303a.containsKey(str);
    }

    private String a() {
        File file = new File(d.c.b.a.c.a(this.f7306d), "fileLoader");
        file.mkdirs();
        return file.getAbsolutePath();
    }
}
