package e.t.a.h.f.k.t;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.luck.picture.lib.compress.Luban;
import com.slzhibo.library.ui.view.widget.luban.Checker;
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

    /* renamed from: b  reason: collision with root package name */
    public String f13586b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13587c;

    /* renamed from: d  reason: collision with root package name */
    public int f13588d;

    /* renamed from: e  reason: collision with root package name */
    public f f13589e;

    /* renamed from: f  reason: collision with root package name */
    public e f13590f;

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.k.t.a f13591g;

    /* renamed from: h  reason: collision with root package name */
    public List<c> f13592h;

    /* renamed from: i  reason: collision with root package name */
    public Handler f13593i;

    /* compiled from: Luban.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Context f13594b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ c f13595c;

        public a(Context context, c cVar) {
            this.f13594b = context;
            this.f13595c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.f13593i.sendMessage(d.this.f13593i.obtainMessage(1));
                d.this.f13593i.sendMessage(d.this.f13593i.obtainMessage(0, d.this.a(this.f13594b, this.f13595c)));
            } catch (IOException e2) {
                d.this.f13593i.sendMessage(d.this.f13593i.obtainMessage(2, e2));
            }
        }
    }

    /* compiled from: Luban.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public Context f13597a;

        /* renamed from: b  reason: collision with root package name */
        public String f13598b;

        /* renamed from: d  reason: collision with root package name */
        public f f13600d;

        /* renamed from: e  reason: collision with root package name */
        public e f13601e;

        /* renamed from: f  reason: collision with root package name */
        public e.t.a.h.f.k.t.a f13602f;

        /* renamed from: c  reason: collision with root package name */
        public int f13599c = 100;

        /* renamed from: g  reason: collision with root package name */
        public List<c> f13603g = new ArrayList();

        /* compiled from: Luban.java */
        /* loaded from: classes2.dex */
        public class a implements c {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ File f13604a;

            public a(b bVar, File file) {
                this.f13604a = file;
            }

            @Override // e.t.a.h.f.k.t.c
            public String getPath() {
                return this.f13604a.getAbsolutePath();
            }

            @Override // e.t.a.h.f.k.t.c
            public InputStream open() throws IOException {
                return new FileInputStream(this.f13604a);
            }
        }

        public b(Context context) {
            this.f13597a = context;
        }

        public final d a() {
            return new d(this, null);
        }

        public void b() {
            a().b(this.f13597a);
        }

        public b a(File file) {
            this.f13603g.add(new a(this, file));
            return this;
        }

        public b a(e eVar) {
            this.f13601e = eVar;
            return this;
        }

        public b a(String str) {
            this.f13598b = str;
            return this;
        }

        public b a(int i2) {
            this.f13599c = i2;
            return this;
        }
    }

    public /* synthetic */ d(b bVar, a aVar) {
        this(bVar);
    }

    public static b c(Context context) {
        return new b(context);
    }

    public final File b(Context context, String str) {
        if (TextUtils.isEmpty(this.f13586b)) {
            this.f13586b = a(context).getAbsolutePath();
        }
        return new File(this.f13586b + "/" + str);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        e eVar = this.f13590f;
        if (eVar == null) {
            return false;
        }
        int i2 = message.what;
        if (i2 == 0) {
            eVar.a((File) message.obj);
        } else if (i2 == 1) {
            eVar.onStart();
        } else if (i2 == 2) {
            eVar.onError((Throwable) message.obj);
        }
        return false;
    }

    public d(b bVar) {
        this.f13586b = bVar.f13598b;
        this.f13589e = bVar.f13600d;
        this.f13592h = bVar.f13603g;
        this.f13590f = bVar.f13601e;
        this.f13588d = bVar.f13599c;
        this.f13591g = bVar.f13602f;
        this.f13593i = new Handler(Looper.getMainLooper(), this);
    }

    public static File c(Context context, String str) {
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

    public final File a(Context context, String str) {
        if (TextUtils.isEmpty(this.f13586b)) {
            this.f13586b = a(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13586b);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    public final void b(Context context) {
        List<c> list = this.f13592h;
        if (list == null || (list.size() == 0 && this.f13590f != null)) {
            this.f13590f.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<c> it = this.f13592h.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new a(context, it.next()));
            it.remove();
        }
    }

    public final File a(Context context) {
        return c(context, Luban.DEFAULT_DISK_CACHE_DIR);
    }

    public final File a(Context context, c cVar) throws IOException {
        File a2 = a(context, Checker.SINGLE.extSuffix(cVar));
        f fVar = this.f13589e;
        if (fVar != null) {
            a2 = b(context, fVar.rename(cVar.getPath()));
        }
        e.t.a.h.f.k.t.a aVar = this.f13591g;
        if (aVar != null) {
            if (!aVar.apply(cVar.getPath()) || !Checker.SINGLE.needCompress(this.f13588d, cVar.getPath())) {
                return new File(cVar.getPath());
            }
            return new e.t.a.h.f.k.t.b(cVar, a2, this.f13587c).a();
        } else if (Checker.SINGLE.needCompress(this.f13588d, cVar.getPath())) {
            return new e.t.a.h.f.k.t.b(cVar, a2, this.f13587c).a();
        } else {
            return new File(cVar.getPath());
        }
    }
}
