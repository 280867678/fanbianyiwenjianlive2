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

/* compiled from: Luban.java */
/* loaded from: classes2.dex */
public class f implements Handler.Callback {
    private static final int A0 = 2;
    private static final String w0 = "Luban";
    private static final String x0 = "luban_disk_cache";
    private static final int y0 = 0;
    private static final int z0 = 1;
    private String o0;
    private boolean p0;
    private int q0;
    private h r0;
    private g s0;
    private c t0;
    private List<e> u0;
    private Handler v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Luban.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        final /* synthetic */ Context o0;
        final /* synthetic */ e p0;

        a(Context context, e eVar) {
            this.o0 = context;
            this.p0 = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f.this.v0.sendMessage(f.this.v0.obtainMessage(1));
                f.this.v0.sendMessage(f.this.v0.obtainMessage(0, f.this.a(this.o0, this.p0)));
            } catch (IOException e) {
                f.this.v0.sendMessage(f.this.v0.obtainMessage(2, e));
            }
        }
    }

    /* compiled from: Luban.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Context f10640a;

        /* renamed from: b  reason: collision with root package name */
        private String f10641b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10642c;
        private h e;
        private g f;
        private top.zibin.luban.c g;

        /* renamed from: d  reason: collision with root package name */
        private int f10643d = 100;
        private List<e> h = new ArrayList();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Luban.java */
        /* loaded from: classes2.dex */
        public class a implements e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ File f10644a;

            a(File file) {
                this.f10644a = file;
            }

            @Override // top.zibin.luban.e
            public InputStream open() throws IOException {
                return new FileInputStream(this.f10644a);
            }

            @Override // top.zibin.luban.e
            public String t() {
                return this.f10644a.getAbsolutePath();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Luban.java */
        /* renamed from: top.zibin.luban.f$b$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0400b implements e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f10646a;

            C0400b(String str) {
                this.f10646a = str;
            }

            @Override // top.zibin.luban.e
            public InputStream open() throws IOException {
                return new FileInputStream(this.f10646a);
            }

            @Override // top.zibin.luban.e
            public String t() {
                return this.f10646a;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Luban.java */
        /* loaded from: classes2.dex */
        public class c implements e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Uri f10648a;

            c(Uri uri) {
                this.f10648a = uri;
            }

            @Override // top.zibin.luban.e
            public InputStream open() throws IOException {
                return b.this.f10640a.getContentResolver().openInputStream(this.f10648a);
            }

            @Override // top.zibin.luban.e
            public String t() {
                return this.f10648a.getPath();
            }
        }

        /* compiled from: Luban.java */
        /* loaded from: classes2.dex */
        class d implements e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f10650a;

            d(String str) {
                this.f10650a = str;
            }

            @Override // top.zibin.luban.e
            public InputStream open() throws IOException {
                return new FileInputStream(this.f10650a);
            }

            @Override // top.zibin.luban.e
            public String t() {
                return this.f10650a;
            }
        }

        b(Context context) {
            this.f10640a = context;
        }

        public b b(int i) {
            return this;
        }

        private f c() {
            return new f(this, null);
        }

        public b a(e eVar) {
            this.h.add(eVar);
            return this;
        }

        public b b(String str) {
            this.h.add(new C0400b(str));
            return this;
        }

        public b a(File file) {
            this.h.add(new a(file));
            return this;
        }

        public void b() {
            c().c(this.f10640a);
        }

        public b c(String str) {
            this.f10641b = str;
            return this;
        }

        public <T> b a(List<T> list) {
            for (T t : list) {
                if (t instanceof String) {
                    b((String) t);
                } else if (t instanceof File) {
                    a((File) t);
                } else if (t instanceof Uri) {
                    a((Uri) t);
                } else {
                    throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                }
            }
            return this;
        }

        public b a(Uri uri) {
            this.h.add(new c(uri));
            return this;
        }

        public b a(h hVar) {
            this.e = hVar;
            return this;
        }

        public b a(g gVar) {
            this.f = gVar;
            return this;
        }

        public b a(boolean z) {
            this.f10642c = z;
            return this;
        }

        public b a(int i) {
            this.f10643d = i;
            return this;
        }

        public b a(top.zibin.luban.c cVar) {
            this.g = cVar;
            return this;
        }

        public File a(String str) throws IOException {
            return c().a(new d(str), this.f10640a);
        }

        public List<File> a() throws IOException {
            return c().a(this.f10640a);
        }
    }

    /* synthetic */ f(b bVar, a aVar) {
        this(bVar);
    }

    private File c(Context context, String str) {
        if (TextUtils.isEmpty(this.o0)) {
            this.o0 = b(context).getAbsolutePath();
        }
        return new File(this.o0 + "/" + str);
    }

    public static b d(Context context) {
        return new b(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        g gVar = this.s0;
        if (gVar == null) {
            return false;
        }
        int i = message.what;
        if (i == 0) {
            gVar.a((File) message.obj);
        } else if (i == 1) {
            gVar.onStart();
        } else if (i == 2) {
            gVar.a((Throwable) message.obj);
        }
        return false;
    }

    private f(b bVar) {
        this.o0 = bVar.f10641b;
        this.r0 = bVar.e;
        this.u0 = bVar.h;
        this.s0 = bVar.f;
        this.q0 = bVar.f10643d;
        this.t0 = bVar.g;
        this.v0 = new Handler(Looper.getMainLooper(), this);
    }

    private File b(Context context, String str) {
        if (TextUtils.isEmpty(this.o0)) {
            this.o0 = b(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.o0);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    private static File a(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable(w0, 6)) {
            Log.e(w0, "default disk cache dir is null");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context) {
        List<e> list = this.u0;
        if (list == null || (list.size() == 0 && this.s0 != null)) {
            this.s0.a(new NullPointerException("image file cannot be null"));
        }
        Iterator<e> it = this.u0.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new a(context, it.next()));
            it.remove();
        }
    }

    private File b(Context context) {
        return a(context, x0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File a(e eVar, Context context) throws IOException {
        return new d(eVar, b(context, top.zibin.luban.b.SINGLE.a(eVar)), this.p0).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<File> a(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<e> it = this.u0.iterator();
        while (it.hasNext()) {
            arrayList.add(a(context, it.next()));
            it.remove();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File a(Context context, e eVar) throws IOException {
        File b2 = b(context, top.zibin.luban.b.SINGLE.a(eVar));
        h hVar = this.r0;
        if (hVar != null) {
            b2 = c(context, hVar.a(eVar.t()));
        }
        c cVar = this.t0;
        if (cVar != null) {
            if (!cVar.a(eVar.t()) || !top.zibin.luban.b.SINGLE.a(this.q0, eVar.t())) {
                return new File(eVar.t());
            }
            return new d(eVar, b2, this.p0).a();
        } else if (top.zibin.luban.b.SINGLE.a(this.q0, eVar.t())) {
            return new d(eVar, b2, this.p0).a();
        } else {
            return new File(eVar.t());
        }
    }
}
