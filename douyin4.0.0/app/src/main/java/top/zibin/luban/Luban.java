package top.zibin.luban;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: top.zibin.luban.f */
/* loaded from: classes2.dex */
public class Luban implements Handler.Callback {

    /* renamed from: a */
    private static final String f37622a = "Luban";

    /* renamed from: b */
    private static final String f37623b = "luban_disk_cache";

    /* renamed from: c */
    private static final int f37624c = 0;

    /* renamed from: d */
    private static final int f37625d = 1;

    /* renamed from: e */
    private static final int f37626e = 2;

    /* renamed from: f */
    private String f37627f;

    /* renamed from: g */
    private boolean f37628g;

    /* renamed from: h */
    private int f37629h;

    /* renamed from: i */
    private OnRenameListener f37630i;

    /* renamed from: j */
    private OnCompressListener f37631j;

    /* renamed from: k */
    private CompressionPredicate f37632k;

    /* renamed from: l */
    private List<InputStreamProvider> f37633l;

    /* renamed from: m */
    private Handler f37634m;

    private Luban(C7633a aVar) {
        this.f37627f = aVar.f37639b;
        this.f37630i = aVar.f37642e;
        this.f37633l = aVar.f37645h;
        this.f37631j = aVar.f37643f;
        this.f37629h = aVar.f37641d;
        this.f37632k = aVar.f37644g;
        this.f37634m = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    public static C7633a m480a(Context context) {
        return new C7633a(context);
    }

    /* renamed from: a */
    private File m479a(Context context, String str) {
        if (TextUtils.isEmpty(this.f37627f)) {
            this.f37627f = m472b(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f37627f);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    /* renamed from: b */
    private File m471b(Context context, String str) {
        if (TextUtils.isEmpty(this.f37627f)) {
            this.f37627f = m472b(context).getAbsolutePath();
        }
        return new File(this.f37627f + "/" + str);
    }

    /* renamed from: b */
    private File m472b(Context context) {
        return m468c(context, f37623b);
    }

    /* renamed from: c */
    private static File m468c(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(f37622a, 6)) {
            Log.e(f37622a, "default disk cache dir is null");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m469c(final Context context) {
        List<InputStreamProvider> list = this.f37633l;
        if (list == null || (list.size() == 0 && this.f37631j != null)) {
            this.f37631j.mo439a(new NullPointerException("image file cannot be null"));
        }
        Iterator<InputStreamProvider> it = this.f37633l.iterator();
        while (it.hasNext()) {
            final InputStreamProvider next = it.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: top.zibin.luban.f.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Luban.this.f37634m.sendMessage(Luban.this.f37634m.obtainMessage(1));
                        Luban.this.f37634m.sendMessage(Luban.this.f37634m.obtainMessage(0, Luban.this.m478a(context, next)));
                    } catch (IOException e) {
                        Luban.this.f37634m.sendMessage(Luban.this.f37634m.obtainMessage(2, e));
                    }
                }
            });
            it.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m477a(InputStreamProvider eVar, Context context) throws IOException {
        return new C7631d(eVar, m479a(context, Checker.SINGLE.m490a(eVar)), this.f37628g).m483a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public List<File> m467d(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<InputStreamProvider> it = this.f37633l.iterator();
        while (it.hasNext()) {
            arrayList.add(m478a(context, it.next()));
            it.remove();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m478a(Context context, InputStreamProvider eVar) throws IOException {
        File a = m479a(context, Checker.SINGLE.m490a(eVar));
        OnRenameListener hVar = this.f37630i;
        if (hVar != null) {
            a = m471b(context, hVar.m438a(eVar.mo442b()));
        }
        CompressionPredicate cVar = this.f37632k;
        if (cVar != null) {
            if (!cVar.mo484a(eVar.mo442b()) || !Checker.SINGLE.m492a(this.f37629h, eVar.mo442b())) {
                return new File(eVar.mo442b());
            }
            return new C7631d(eVar, a, this.f37628g).m483a();
        } else if (Checker.SINGLE.m492a(this.f37629h, eVar.mo442b())) {
            return new C7631d(eVar, a, this.f37628g).m483a();
        } else {
            return new File(eVar.mo442b());
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f37631j == null) {
            return false;
        }
        switch (message.what) {
            case 0:
                this.f37631j.mo440a((File) message.obj);
                break;
            case 1:
                this.f37631j.mo441a();
                break;
            case 2:
                this.f37631j.mo439a((Throwable) message.obj);
                break;
        }
        return false;
    }

    /* compiled from: Luban.java */
    /* renamed from: top.zibin.luban.f$a */
    /* loaded from: classes2.dex */
    public static class C7633a {

        /* renamed from: a */
        private Context f37638a;

        /* renamed from: b */
        private String f37639b;

        /* renamed from: c */
        private boolean f37640c;

        /* renamed from: e */
        private OnRenameListener f37642e;

        /* renamed from: f */
        private OnCompressListener f37643f;

        /* renamed from: g */
        private CompressionPredicate f37644g;

        /* renamed from: d */
        private int f37641d = 100;

        /* renamed from: h */
        private List<InputStreamProvider> f37645h = new ArrayList();

        /* renamed from: a */
        public C7633a m465a(int i) {
            return this;
        }

        C7633a(Context context) {
            this.f37638a = context;
        }

        /* renamed from: c */
        private Luban m450c() {
            return new Luban(this);
        }

        /* renamed from: a */
        public C7633a m459a(InputStreamProvider eVar) {
            this.f37645h.add(eVar);
            return this;
        }

        /* renamed from: a */
        public C7633a m463a(final File file) {
            this.f37645h.add(new InputStreamProvider() { // from class: top.zibin.luban.f.a.1
                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: a */
                public InputStream mo443a() throws IOException {
                    return new FileInputStream(file);
                }

                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: b */
                public String mo442b() {
                    return file.getAbsolutePath();
                }
            });
            return this;
        }

        /* renamed from: a */
        public C7633a m462a(final String str) {
            this.f37645h.add(new InputStreamProvider() { // from class: top.zibin.luban.f.a.2
                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: a */
                public InputStream mo443a() throws IOException {
                    return new FileInputStream(str);
                }

                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: b */
                public String mo442b() {
                    return str;
                }
            });
            return this;
        }

        /* renamed from: a */
        public <T> C7633a m461a(List<T> list) {
            for (T t : list) {
                if (t instanceof String) {
                    m462a((String) t);
                } else if (t instanceof File) {
                    m463a((File) t);
                } else if (t instanceof Uri) {
                    m464a((Uri) t);
                } else {
                    throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                }
            }
            return this;
        }

        /* renamed from: a */
        public C7633a m464a(final Uri uri) {
            this.f37645h.add(new InputStreamProvider() { // from class: top.zibin.luban.f.a.3
                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: a */
                public InputStream mo443a() throws IOException {
                    return C7633a.this.f37638a.getContentResolver().openInputStream(uri);
                }

                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: b */
                public String mo442b() {
                    return uri.getPath();
                }
            });
            return this;
        }

        /* renamed from: a */
        public C7633a m456a(OnRenameListener hVar) {
            this.f37642e = hVar;
            return this;
        }

        /* renamed from: a */
        public C7633a m457a(OnCompressListener gVar) {
            this.f37643f = gVar;
            return this;
        }

        /* renamed from: b */
        public C7633a m452b(String str) {
            this.f37639b = str;
            return this;
        }

        /* renamed from: a */
        public C7633a m455a(boolean z) {
            this.f37640c = z;
            return this;
        }

        /* renamed from: b */
        public C7633a m453b(int i) {
            this.f37641d = i;
            return this;
        }

        /* renamed from: a */
        public C7633a m460a(CompressionPredicate cVar) {
            this.f37644g = cVar;
            return this;
        }

        /* renamed from: a */
        public void m466a() {
            m450c().m469c(this.f37638a);
        }

        /* renamed from: c */
        public File m449c(final String str) throws IOException {
            return m450c().m477a(new InputStreamProvider() { // from class: top.zibin.luban.f.a.4
                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: a */
                public InputStream mo443a() throws IOException {
                    return new FileInputStream(str);
                }

                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: b */
                public String mo442b() {
                    return str;
                }
            }, this.f37638a);
        }

        /* renamed from: b */
        public List<File> m454b() throws IOException {
            return m450c().m467d(this.f37638a);
        }
    }
}
