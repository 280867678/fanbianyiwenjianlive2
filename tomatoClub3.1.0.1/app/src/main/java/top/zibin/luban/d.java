package top.zibin.luban;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.net.HttpUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Luban.java */
/* loaded from: classes2.dex */
public class d implements Handler.Callback {
    private String a;
    private boolean b;
    private int c;
    private f d;
    private e e;
    private top.zibin.luban.a f;
    private List<c> g;
    private Handler h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Luban.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ c b;

        a(Context context, c cVar) {
            this.a = context;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.h.sendMessage(d.this.h.obtainMessage(1));
                d.this.h.sendMessage(d.this.h.obtainMessage(0, d.this.a(this.a, this.b)));
            } catch (IOException e) {
                d.this.h.sendMessage(d.this.h.obtainMessage(2, e));
            }
        }
    }

    /* compiled from: Luban.java */
    /* loaded from: classes2.dex */
    public static class b {
        private Context a;
        private String b;
        private f d;
        private e e;
        private top.zibin.luban.a f;
        private int c = 100;
        private List<c> g = new ArrayList();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Luban.java */
        /* loaded from: classes2.dex */
        public class a implements c {
            final /* synthetic */ File a;

            a(b bVar, File file) {
                this.a = file;
            }

            @Override // top.zibin.luban.c
            public InputStream a() throws IOException {
                return new FileInputStream(this.a);
            }

            @Override // top.zibin.luban.c
            public String b() {
                return this.a.getAbsolutePath();
            }
        }

        b(Context context) {
            this.a = context;
        }

        private d b() {
            return new d(this, null);
        }

        public b a(File file) {
            this.g.add(new a(this, file));
            return this;
        }

        public b a(e eVar) {
            this.e = eVar;
            return this;
        }

        public b a(String str) {
            this.b = str;
            return this;
        }

        public b a(int i) {
            this.c = i;
            return this;
        }

        public void a() {
            b().b(this.a);
        }
    }

    /* synthetic */ d(b bVar, a aVar) {
        this(bVar);
    }

    private File b(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = a(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(HttpUtils.PATHS_SEPARATOR);
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    public static b c(Context context) {
        return new b(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        e eVar = this.e;
        if (eVar == null) {
            return false;
        }
        int i = message.what;
        if (i == 0) {
            eVar.onSuccess((File) message.obj);
        } else if (i == 1) {
            eVar.onStart();
        } else if (i == 2) {
            eVar.onError((Throwable) message.obj);
        }
        return false;
    }

    private d(b bVar) {
        this.a = bVar.b;
        this.d = bVar.d;
        this.g = bVar.g;
        this.e = bVar.e;
        this.c = bVar.c;
        this.f = bVar.f;
        this.h = new Handler(Looper.getMainLooper(), this);
    }

    private File c(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = a(context).getAbsolutePath();
        }
        return new File(this.a + HttpUtils.PATHS_SEPARATOR + str);
    }

    private File a(Context context) {
        return a(context, "luban_disk_cache");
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
        if (Log.isLoggable("Luban", 6)) {
            Log.e("Luban", "default disk cache dir is null");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        List<c> list = this.g;
        if (list == null || (list.size() == 0 && this.e != null)) {
            this.e.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<c> it2 = this.g.iterator();
        while (it2.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new a(context, it2.next()));
            it2.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File a(Context context, c cVar) throws IOException {
        File b2 = b(context, Checker.SINGLE.extSuffix(cVar));
        f fVar = this.d;
        if (fVar != null) {
            b2 = c(context, fVar.a(cVar.b()));
        }
        top.zibin.luban.a aVar = this.f;
        if (aVar != null) {
            if (!aVar.a(cVar.b()) || !Checker.SINGLE.needCompress(this.c, cVar.b())) {
                return new File(cVar.b());
            }
            return new top.zibin.luban.b(cVar, b2, this.b).a();
        } else if (Checker.SINGLE.needCompress(this.c, cVar.b())) {
            return new top.zibin.luban.b(cVar, b2, this.b).a();
        } else {
            return new File(cVar.b());
        }
    }
}
