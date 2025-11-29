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
    private static final String f34104a = "Luban";

    /* renamed from: b */
    private static final String f34105b = "luban_disk_cache";

    /* renamed from: c */
    private static final int f34106c = 0;

    /* renamed from: d */
    private static final int f34107d = 1;

    /* renamed from: e */
    private static final int f34108e = 2;

    /* renamed from: f */
    private String f34109f;

    /* renamed from: g */
    private boolean f34110g;

    /* renamed from: h */
    private int f34111h;

    /* renamed from: i */
    private OnRenameListener f34112i;

    /* renamed from: j */
    private OnCompressListener f34113j;

    /* renamed from: k */
    private CompressionPredicate f34114k;

    /* renamed from: l */
    private List<InputStreamProvider> f34115l;

    /* renamed from: m */
    private Handler f34116m;

    private Luban(C6565a aVar) {
        this.f34109f = aVar.f34121b;
        this.f34112i = aVar.f34124e;
        this.f34115l = aVar.f34127h;
        this.f34113j = aVar.f34125f;
        this.f34111h = aVar.f34123d;
        this.f34114k = aVar.f34126g;
        this.f34116m = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    public static C6565a m480a(Context context) {
        return new C6565a(context);
    }

    /* renamed from: a */
    private File m479a(Context context, String str) {
        if (TextUtils.isEmpty(this.f34109f)) {
            this.f34109f = m472b(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f34109f);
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
        if (TextUtils.isEmpty(this.f34109f)) {
            this.f34109f = m472b(context).getAbsolutePath();
        }
        return new File(this.f34109f + "/" + str);
    }

    /* renamed from: b */
    private File m472b(Context context) {
        return m468c(context, f34105b);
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
        if (Log.isLoggable(f34104a, 6)) {
            Log.e(f34104a, "default disk cache dir is null");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m469c(final Context context) {
        List<InputStreamProvider> list = this.f34115l;
        if (list == null || (list.size() == 0 && this.f34113j != null)) {
            this.f34113j.mo439a(new NullPointerException("image file cannot be null"));
        }
        Iterator<InputStreamProvider> it = this.f34115l.iterator();
        while (it.hasNext()) {
            final InputStreamProvider next = it.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: top.zibin.luban.f.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Luban.this.f34116m.sendMessage(Luban.this.f34116m.obtainMessage(1));
                        Luban.this.f34116m.sendMessage(Luban.this.f34116m.obtainMessage(0, Luban.this.m478a(context, next)));
                    } catch (IOException e) {
                        Luban.this.f34116m.sendMessage(Luban.this.f34116m.obtainMessage(2, e));
                    }
                }
            });
            it.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m477a(InputStreamProvider eVar, Context context) throws IOException {
        return new C6563d(eVar, m479a(context, Checker.SINGLE.m490a(eVar)), this.f34110g).m483a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public List<File> m467d(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<InputStreamProvider> it = this.f34115l.iterator();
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
        OnRenameListener hVar = this.f34112i;
        if (hVar != null) {
            a = m471b(context, hVar.m438a(eVar.mo442b()));
        }
        CompressionPredicate cVar = this.f34114k;
        if (cVar != null) {
            if (!cVar.mo484a(eVar.mo442b()) || !Checker.SINGLE.m492a(this.f34111h, eVar.mo442b())) {
                return new File(eVar.mo442b());
            }
            return new C6563d(eVar, a, this.f34110g).m483a();
        } else if (Checker.SINGLE.m492a(this.f34111h, eVar.mo442b())) {
            return new C6563d(eVar, a, this.f34110g).m483a();
        } else {
            return new File(eVar.mo442b());
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f34113j == null) {
            return false;
        }
        switch (message.what) {
            case 0:
                this.f34113j.mo440a((File) message.obj);
                break;
            case 1:
                this.f34113j.mo441a();
                break;
            case 2:
                this.f34113j.mo439a((Throwable) message.obj);
                break;
        }
        return false;
    }

    /* compiled from: Luban.java */
    /* renamed from: top.zibin.luban.f$a */
    /* loaded from: classes2.dex */
    public static class C6565a {

        /* renamed from: a */
        private Context f34120a;

        /* renamed from: b */
        private String f34121b;

        /* renamed from: c */
        private boolean f34122c;

        /* renamed from: e */
        private OnRenameListener f34124e;

        /* renamed from: f */
        private OnCompressListener f34125f;

        /* renamed from: g */
        private CompressionPredicate f34126g;

        /* renamed from: d */
        private int f34123d = 100;

        /* renamed from: h */
        private List<InputStreamProvider> f34127h = new ArrayList();

        /* renamed from: a */
        public C6565a m465a(int i) {
            return this;
        }

        C6565a(Context context) {
            this.f34120a = context;
        }

        /* renamed from: c */
        private Luban m450c() {
            return new Luban(this);
        }

        /* renamed from: a */
        public C6565a m459a(InputStreamProvider eVar) {
            this.f34127h.add(eVar);
            return this;
        }

        /* renamed from: a */
        public C6565a m463a(final File file) {
            this.f34127h.add(new InputStreamProvider() { // from class: top.zibin.luban.f.a.1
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
        public C6565a m462a(final String str) {
            this.f34127h.add(new InputStreamProvider() { // from class: top.zibin.luban.f.a.2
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
        public <T> C6565a m461a(List<T> list) {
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
        public C6565a m464a(final Uri uri) {
            this.f34127h.add(new InputStreamProvider() { // from class: top.zibin.luban.f.a.3
                @Override // top.zibin.luban.InputStreamProvider
                /* renamed from: a */
                public InputStream mo443a() throws IOException {
                    return C6565a.this.f34120a.getContentResolver().openInputStream(uri);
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
        public C6565a m456a(OnRenameListener hVar) {
            this.f34124e = hVar;
            return this;
        }

        /* renamed from: a */
        public C6565a m457a(OnCompressListener gVar) {
            this.f34125f = gVar;
            return this;
        }

        /* renamed from: b */
        public C6565a m452b(String str) {
            this.f34121b = str;
            return this;
        }

        /* renamed from: a */
        public C6565a m455a(boolean z) {
            this.f34122c = z;
            return this;
        }

        /* renamed from: b */
        public C6565a m453b(int i) {
            this.f34123d = i;
            return this;
        }

        /* renamed from: a */
        public C6565a m460a(CompressionPredicate cVar) {
            this.f34126g = cVar;
            return this;
        }

        /* renamed from: a */
        public void m466a() {
            m450c().m469c(this.f34120a);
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
            }, this.f34120a);
        }

        /* renamed from: b */
        public List<File> m454b() throws IOException {
            return m450c().m467d(this.f34120a);
        }
    }
}
