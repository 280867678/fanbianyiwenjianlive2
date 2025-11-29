package top.zibin.luban;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.one.cucumber.utils.C10723w;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: top.zibin.luban.e */
/* loaded from: classes.dex */
public class C22212e implements Handler.Callback {

    /* renamed from: a */
    private static final String f67674a = "Luban";

    /* renamed from: b */
    private static final String f67675b = "luban_disk_cache";

    /* renamed from: c */
    private static final int f67676c = 0;

    /* renamed from: d */
    private static final int f67677d = 1;

    /* renamed from: e */
    private static final int f67678e = 2;

    /* renamed from: f */
    private String f67679f;

    /* renamed from: g */
    private boolean f67680g;

    /* renamed from: h */
    private int f67681h;

    /* renamed from: i */
    private AbstractC22220g f67682i;

    /* renamed from: j */
    private AbstractC22219f f67683j;

    /* renamed from: k */
    private AbstractC22209b f67684k;

    /* renamed from: l */
    private List<AbstractC22211d> f67685l;

    /* renamed from: m */
    private Handler f67686m;

    private C22212e(C22214a aVar) {
        this.f67679f = aVar.f67691b;
        this.f67682i = aVar.f67694e;
        this.f67685l = aVar.f67697h;
        this.f67683j = aVar.f67695f;
        this.f67681h = aVar.f67693d;
        this.f67684k = aVar.f67696g;
        this.f67686m = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    public static C22214a m223a(Context context) {
        return new C22214a(context);
    }

    /* renamed from: a */
    private File m222a(Context context, String str) {
        if (TextUtils.isEmpty(this.f67679f)) {
            this.f67679f = m215b(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f67679f);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = C10723w.f36402a;
        }
        sb.append(str);
        return new File(sb.toString());
    }

    /* renamed from: b */
    private File m214b(Context context, String str) {
        if (TextUtils.isEmpty(this.f67679f)) {
            this.f67679f = m215b(context).getAbsolutePath();
        }
        return new File(this.f67679f + "/" + str);
    }

    /* renamed from: b */
    private File m215b(Context context) {
        return m211c(context, f67675b);
    }

    /* renamed from: c */
    private static File m211c(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(f67674a, 6)) {
            Log.e(f67674a, "default disk cache dir is null");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m212c(final Context context) {
        List<AbstractC22211d> list = this.f67685l;
        if (list == null || (list.size() == 0 && this.f67683j != null)) {
            this.f67683j.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<AbstractC22211d> it2 = this.f67685l.iterator();
        while (it2.hasNext()) {
            final AbstractC22211d next = it2.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: top.zibin.luban.e.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C22212e.this.f67686m.sendMessage(C22212e.this.f67686m.obtainMessage(1));
                        C22212e.this.f67686m.sendMessage(C22212e.this.f67686m.obtainMessage(0, C22212e.this.m221a(context, next)));
                    } catch (IOException e) {
                        C22212e.this.f67686m.sendMessage(C22212e.this.f67686m.obtainMessage(2, e));
                    }
                }
            });
            it2.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m220a(AbstractC22211d dVar, Context context) throws IOException {
        return new C22210c(dVar, m222a(context, Checker.SINGLE.extSuffix(dVar)), this.f67680g).m226a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public List<File> m210d(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC22211d> it2 = this.f67685l.iterator();
        while (it2.hasNext()) {
            arrayList.add(m221a(context, it2.next()));
            it2.remove();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m221a(Context context, AbstractC22211d dVar) throws IOException {
        File a = m222a(context, Checker.SINGLE.extSuffix(dVar));
        AbstractC22220g gVar = this.f67682i;
        if (gVar != null) {
            a = m214b(context, gVar.m184a(dVar.mo185b()));
        }
        AbstractC22209b bVar = this.f67684k;
        if (bVar != null) {
            if (!bVar.m227a(dVar.mo185b()) || !Checker.SINGLE.needCompress(this.f67681h, dVar.mo185b())) {
                return new File(dVar.mo185b());
            }
            return new C22210c(dVar, a, this.f67680g).m226a();
        } else if (Checker.SINGLE.needCompress(this.f67681h, dVar.mo185b())) {
            return new C22210c(dVar, a, this.f67680g).m226a();
        } else {
            return new File(dVar.mo185b());
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f67683j == null) {
            return false;
        }
        int i = message.what;
        if (i == 0) {
            this.f67683j.onSuccess((File) message.obj);
        } else if (i == 1) {
            this.f67683j.onStart();
        } else if (i == 2) {
            this.f67683j.onError((Throwable) message.obj);
        }
        return false;
    }

    /* renamed from: top.zibin.luban.e$a */
    /* loaded from: classes.dex */
    public static class C22214a {

        /* renamed from: a */
        private Context f67690a;

        /* renamed from: b */
        private String f67691b;

        /* renamed from: c */
        private boolean f67692c;

        /* renamed from: e */
        private AbstractC22220g f67694e;

        /* renamed from: f */
        private AbstractC22219f f67695f;

        /* renamed from: g */
        private AbstractC22209b f67696g;

        /* renamed from: d */
        private int f67693d = 100;

        /* renamed from: h */
        private List<AbstractC22211d> f67697h = new ArrayList();

        /* renamed from: a */
        public C22214a m208a(int i) {
            return this;
        }

        C22214a(Context context) {
            this.f67690a = context;
        }

        /* renamed from: c */
        private C22212e m193c() {
            return new C22212e(this);
        }

        /* renamed from: a */
        public C22214a m202a(AbstractC22211d dVar) {
            this.f67697h.add(dVar);
            return this;
        }

        /* renamed from: a */
        public C22214a m206a(final File file) {
            this.f67697h.add(new AbstractC22211d() { // from class: top.zibin.luban.e.a.1
                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: a */
                public InputStream mo186a() throws IOException {
                    return new FileInputStream(file);
                }

                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: b */
                public String mo185b() {
                    return file.getAbsolutePath();
                }
            });
            return this;
        }

        /* renamed from: a */
        public C22214a m205a(final String str) {
            this.f67697h.add(new AbstractC22211d() { // from class: top.zibin.luban.e.a.2
                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: a */
                public InputStream mo186a() throws IOException {
                    return new FileInputStream(str);
                }

                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: b */
                public String mo185b() {
                    return str;
                }
            });
            return this;
        }

        /* renamed from: a */
        public <T> C22214a m204a(List<T> list) {
            for (T t : list) {
                if (t instanceof String) {
                    m205a((String) t);
                } else if (t instanceof File) {
                    m206a((File) t);
                } else if (t instanceof Uri) {
                    m207a((Uri) t);
                } else {
                    throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                }
            }
            return this;
        }

        /* renamed from: a */
        public C22214a m207a(final Uri uri) {
            this.f67697h.add(new AbstractC22211d() { // from class: top.zibin.luban.e.a.3
                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: a */
                public InputStream mo186a() throws IOException {
                    return C22214a.this.f67690a.getContentResolver().openInputStream(uri);
                }

                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: b */
                public String mo185b() {
                    return uri.getPath();
                }
            });
            return this;
        }

        /* renamed from: a */
        public C22214a m199a(AbstractC22220g gVar) {
            this.f67694e = gVar;
            return this;
        }

        /* renamed from: a */
        public C22214a m200a(AbstractC22219f fVar) {
            this.f67695f = fVar;
            return this;
        }

        /* renamed from: b */
        public C22214a m195b(String str) {
            this.f67691b = str;
            return this;
        }

        /* renamed from: a */
        public C22214a m198a(boolean z) {
            this.f67692c = z;
            return this;
        }

        /* renamed from: b */
        public C22214a m196b(int i) {
            this.f67693d = i;
            return this;
        }

        /* renamed from: a */
        public C22214a m203a(AbstractC22209b bVar) {
            this.f67696g = bVar;
            return this;
        }

        /* renamed from: a */
        public void m209a() {
            m193c().m212c(this.f67690a);
        }

        /* renamed from: c */
        public File m192c(final String str) throws IOException {
            return m193c().m220a(new AbstractC22211d() { // from class: top.zibin.luban.e.a.4
                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: a */
                public InputStream mo186a() throws IOException {
                    return new FileInputStream(str);
                }

                @Override // top.zibin.luban.AbstractC22211d
                /* renamed from: b */
                public String mo185b() {
                    return str;
                }
            }, this.f67690a);
        }

        /* renamed from: b */
        public List<File> m197b() throws IOException {
            return m193c().m210d(this.f67690a);
        }
    }
}
