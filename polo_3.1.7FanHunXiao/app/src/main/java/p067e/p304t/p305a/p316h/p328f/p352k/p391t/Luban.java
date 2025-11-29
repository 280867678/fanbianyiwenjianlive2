package p067e.p304t.p305a.p316h.p328f.p352k.p391t;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.p018ui.view.widget.luban.Checker;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: e.t.a.h.f.k.t.d */
/* loaded from: classes2.dex */
public class Luban implements Handler.Callback {

    /* renamed from: b */
    public String f19654b;

    /* renamed from: c */
    public boolean f19655c;

    /* renamed from: d */
    public int f19656d;

    /* renamed from: e */
    public OnRenameListener f19657e;

    /* renamed from: f */
    public OnCompressListener f19658f;

    /* renamed from: g */
    public CompressionPredicate f19659g;

    /* renamed from: h */
    public List<InputStreamProvider> f19660h;

    /* renamed from: i */
    public Handler f19661i;

    /* compiled from: Luban.java */
    /* renamed from: e.t.a.h.f.k.t.d$a */
    /* loaded from: classes2.dex */
    public class RunnableC5897a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Context f19662b;

        /* renamed from: c */
        public final /* synthetic */ InputStreamProvider f19663c;

        public RunnableC5897a(Context context, InputStreamProvider cVar) {
            this.f19662b = context;
            this.f19663c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Luban.this.f19661i.sendMessage(Luban.this.f19661i.obtainMessage(1));
                Luban.this.f19661i.sendMessage(Luban.this.f19661i.obtainMessage(0, Luban.this.m2118a(this.f19662b, this.f19663c)));
            } catch (IOException e) {
                Luban.this.f19661i.sendMessage(Luban.this.f19661i.obtainMessage(2, e));
            }
        }
    }

    /* compiled from: Luban.java */
    /* renamed from: e.t.a.h.f.k.t.d$b */
    /* loaded from: classes2.dex */
    public static class C5898b {

        /* renamed from: a */
        public Context f19665a;

        /* renamed from: b */
        public String f19666b;

        /* renamed from: d */
        public OnRenameListener f19668d;

        /* renamed from: e */
        public OnCompressListener f19669e;

        /* renamed from: f */
        public CompressionPredicate f19670f;

        /* renamed from: c */
        public int f19667c = 100;

        /* renamed from: g */
        public List<InputStreamProvider> f19671g = new ArrayList();

        /* compiled from: Luban.java */
        /* renamed from: e.t.a.h.f.k.t.d$b$a */
        /* loaded from: classes2.dex */
        public class C5899a implements InputStreamProvider {

            /* renamed from: a */
            public final /* synthetic */ File f19672a;

            public C5899a(C5898b bVar, File file) {
                this.f19672a = file;
            }

            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.InputStreamProvider
            public String getPath() {
                return this.f19672a.getAbsolutePath();
            }

            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p391t.InputStreamProvider
            public InputStream open() throws IOException {
                return new FileInputStream(this.f19672a);
            }
        }

        public C5898b(Context context) {
            this.f19665a = context;
        }

        /* renamed from: a */
        public final Luban m2109a() {
            return new Luban(this, null);
        }

        /* renamed from: b */
        public void m2103b() {
            m2109a().m2113b(this.f19665a);
        }

        /* renamed from: a */
        public C5898b m2105a(File file) {
            this.f19671g.add(new C5899a(this, file));
            return this;
        }

        /* renamed from: a */
        public C5898b m2106a(OnCompressListener eVar) {
            this.f19669e = eVar;
            return this;
        }

        /* renamed from: a */
        public C5898b m2104a(String str) {
            this.f19666b = str;
            return this;
        }

        /* renamed from: a */
        public C5898b m2108a(int i) {
            this.f19667c = i;
            return this;
        }
    }

    public /* synthetic */ Luban(C5898b bVar, RunnableC5897a aVar) {
        this(bVar);
    }

    /* renamed from: c */
    public static C5898b m2111c(Context context) {
        return new C5898b(context);
    }

    /* renamed from: b */
    public final File m2112b(Context context, String str) {
        if (TextUtils.isEmpty(this.f19654b)) {
            this.f19654b = m2119a(context).getAbsolutePath();
        }
        return new File(this.f19654b + "/" + str);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        OnCompressListener eVar = this.f19658f;
        if (eVar == null) {
            return false;
        }
        int i = message.what;
        if (i == 0) {
            eVar.mo2097a((File) message.obj);
        } else if (i == 1) {
            eVar.onStart();
        } else if (i == 2) {
            eVar.onError((Throwable) message.obj);
        }
        return false;
    }

    public Luban(C5898b bVar) {
        this.f19654b = bVar.f19666b;
        this.f19657e = bVar.f19668d;
        this.f19660h = bVar.f19671g;
        this.f19658f = bVar.f19669e;
        this.f19656d = bVar.f19667c;
        this.f19659g = bVar.f19670f;
        this.f19661i = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: c */
    public static File m2110c(Context context, String str) {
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

    /* renamed from: a */
    public final File m2117a(Context context, String str) {
        if (TextUtils.isEmpty(this.f19654b)) {
            this.f19654b = m2119a(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f19654b);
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
    public final void m2113b(Context context) {
        List<InputStreamProvider> list = this.f19660h;
        if (list == null || (list.size() == 0 && this.f19658f != null)) {
            this.f19658f.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<InputStreamProvider> it = this.f19660h.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new RunnableC5897a(context, it.next()));
            it.remove();
        }
    }

    /* renamed from: a */
    public final File m2119a(Context context) {
        return m2110c(context, com.luck.picture.lib.compress.Luban.DEFAULT_DISK_CACHE_DIR);
    }

    /* renamed from: a */
    public final File m2118a(Context context, InputStreamProvider cVar) throws IOException {
        File a = m2117a(context, Checker.SINGLE.extSuffix(cVar));
        OnRenameListener fVar = this.f19657e;
        if (fVar != null) {
            a = m2112b(context, fVar.rename(cVar.getPath()));
        }
        CompressionPredicate aVar = this.f19659g;
        if (aVar != null) {
            if (!aVar.apply(cVar.getPath()) || !Checker.SINGLE.needCompress(this.f19656d, cVar.getPath())) {
                return new File(cVar.getPath());
            }
            return new Engine(cVar, a, this.f19655c).m2122a();
        } else if (Checker.SINGLE.needCompress(this.f19656d, cVar.getPath())) {
            return new Engine(cVar, a, this.f19655c).m2122a();
        } else {
            return new File(cVar.getPath());
        }
    }
}
