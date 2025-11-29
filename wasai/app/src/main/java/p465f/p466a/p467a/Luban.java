package p465f.p466a.p467a;

import android.content.Context;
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

/* renamed from: f.a.a.e */
/* loaded from: classes2.dex */
public class Luban implements Handler.Callback {

    /* renamed from: a */
    private String f26288a;

    /* renamed from: b */
    private boolean f26289b;

    /* renamed from: c */
    private int f26290c;

    /* renamed from: d */
    private OnRenameListener f26291d;

    /* renamed from: e */
    private OnCompressListener f26292e;

    /* renamed from: f */
    private CompressionPredicate f26293f;

    /* renamed from: g */
    private List<InputStreamProvider> f26294g;

    /* renamed from: h */
    private Handler f26295h;

    private Luban(C6841a aVar) {
        this.f26288a = aVar.f26300b;
        this.f26291d = aVar.f26302d;
        this.f26294g = aVar.f26305g;
        this.f26292e = aVar.f26303e;
        this.f26290c = aVar.f26301c;
        this.f26293f = aVar.f26304f;
        this.f26295h = new Handler(Looper.getMainLooper(), this);
    }

    /* renamed from: a */
    public static C6841a m147a(Context context) {
        return new C6841a(context);
    }

    /* renamed from: a */
    private File m145a(Context context, String str) {
        if (TextUtils.isEmpty(this.f26288a)) {
            this.f26288a = m141b(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26288a);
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
    private File m140b(Context context, String str) {
        if (TextUtils.isEmpty(this.f26288a)) {
            this.f26288a = m141b(context).getAbsolutePath();
        }
        return new File(this.f26288a + "/" + str);
    }

    /* renamed from: b */
    private File m141b(Context context) {
        return m138c(context, "luban_disk_cache");
    }

    /* renamed from: c */
    private static File m138c(Context context, String str) {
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
    /* renamed from: c */
    public void m139c(final Context context) {
        List<InputStreamProvider> list = this.f26294g;
        if (list == null || (list.size() == 0 && this.f26292e != null)) {
            this.f26292e.mo121a(new NullPointerException("image file cannot be null"));
        }
        Iterator<InputStreamProvider> it2 = this.f26294g.iterator();
        while (it2.hasNext()) {
            final InputStreamProvider next = it2.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: f.a.a.e.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Luban.this.f26295h.sendMessage(Luban.this.f26295h.obtainMessage(1));
                        Luban.this.f26295h.sendMessage(Luban.this.f26295h.obtainMessage(0, Luban.this.m146a(context, next)));
                    } catch (IOException e) {
                        Luban.this.f26295h.sendMessage(Luban.this.f26295h.obtainMessage(2, e));
                    }
                }
            });
            it2.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m146a(Context context, InputStreamProvider dVar) throws IOException {
        File a = m145a(context, EnumC6838a.SINGLE.m158a(dVar));
        OnRenameListener gVar = this.f26291d;
        if (gVar != null) {
            a = m140b(context, gVar.m119a(dVar.mo123b()));
        }
        CompressionPredicate bVar = this.f26293f;
        if (bVar != null) {
            if (!bVar.mo151a(dVar.mo123b()) || !EnumC6838a.SINGLE.m159a(this.f26290c, dVar.mo123b())) {
                return new File(dVar.mo123b());
            }
            return new C6839c(dVar, a, this.f26289b).m150a();
        } else if (EnumC6838a.SINGLE.m159a(this.f26290c, dVar.mo123b())) {
            return new C6839c(dVar, a, this.f26289b).m150a();
        } else {
            return new File(dVar.mo123b());
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f26292e == null) {
            return false;
        }
        switch (message.what) {
            case 0:
                this.f26292e.mo120a_((File) message.obj);
                break;
            case 1:
                this.f26292e.mo122a();
                break;
            case 2:
                this.f26292e.mo121a((Throwable) message.obj);
                break;
        }
        return false;
    }

    /* compiled from: Luban.java */
    /* renamed from: f.a.a.e$a */
    /* loaded from: classes2.dex */
    public static class C6841a {

        /* renamed from: a */
        private Context f26299a;

        /* renamed from: b */
        private String f26300b;

        /* renamed from: d */
        private OnRenameListener f26302d;

        /* renamed from: e */
        private OnCompressListener f26303e;

        /* renamed from: f */
        private CompressionPredicate f26304f;

        /* renamed from: c */
        private int f26301c = 100;

        /* renamed from: g */
        private List<InputStreamProvider> f26305g = new ArrayList();

        C6841a(Context context) {
            this.f26299a = context;
        }

        /* renamed from: b */
        private Luban m131b() {
            return new Luban(this);
        }

        /* renamed from: a */
        public C6841a m132a(final String str) {
            this.f26305g.add(new InputStreamProvider() { // from class: f.a.a.e.a.1
                @Override // p465f.p466a.p467a.InputStreamProvider
                /* renamed from: a */
                public InputStream mo124a() throws IOException {
                    return new FileInputStream(str);
                }

                @Override // p465f.p466a.p467a.InputStreamProvider
                /* renamed from: b */
                public String mo123b() {
                    return str;
                }
            });
            return this;
        }

        /* renamed from: a */
        public C6841a m133a(OnCompressListener fVar) {
            this.f26303e = fVar;
            return this;
        }

        /* renamed from: b */
        public C6841a m129b(String str) {
            this.f26300b = str;
            return this;
        }

        /* renamed from: a */
        public C6841a m136a(int i) {
            this.f26301c = i;
            return this;
        }

        /* renamed from: a */
        public C6841a m135a(CompressionPredicate bVar) {
            this.f26304f = bVar;
            return this;
        }

        /* renamed from: a */
        public void m137a() {
            m131b().m139c(this.f26299a);
        }
    }
}
