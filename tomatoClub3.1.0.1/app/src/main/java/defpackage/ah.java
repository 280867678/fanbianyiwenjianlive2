package defpackage;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import cn.jiguang.net.HttpUtils;
import com.luck.picture.lib.entity.LocalMedia;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Luban.java */
/* renamed from: ah  reason: default package */
/* loaded from: classes.dex */
public class ah implements Handler.Callback {
    private String a;
    private List<String> b;
    private List<LocalMedia> c;
    private int d;
    private bh e;
    private int f;
    private Handler g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Luban.java */
    /* renamed from: ah$a */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;

        a(String str, Context context) {
            this.a = str;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ah.c(ah.this);
                boolean z = true;
                ah.this.g.sendMessage(ah.this.g.obtainMessage(1));
                File a = yg.a(ah.this.d, this.a) ? new zg(this.a, ah.this.b(this.b, yg.a(this.a))).a() : new File(this.a);
                if (ah.this.c == null || ah.this.c.size() <= 0) {
                    ah.this.g.sendMessage(ah.this.g.obtainMessage(2, new IOException()));
                    return;
                }
                LocalMedia localMedia = (LocalMedia) ah.this.c.get(ah.this.f);
                boolean f = com.luck.picture.lib.config.a.f(a.getAbsolutePath());
                localMedia.a(!f);
                localMedia.a(f ? "" : a.getAbsolutePath());
                if (ah.this.f != ah.this.c.size() - 1) {
                    z = false;
                }
                if (z) {
                    ah.this.g.sendMessage(ah.this.g.obtainMessage(3, ah.this.c));
                }
            } catch (IOException e) {
                ah.this.g.sendMessage(ah.this.g.obtainMessage(2, e));
            }
        }
    }

    /* compiled from: Luban.java */
    /* renamed from: ah$b */
    /* loaded from: classes.dex */
    public static class b {
        private Context a;
        private String b;
        private List<LocalMedia> d;
        private bh f;
        private int e = 100;
        private List<String> c = new ArrayList();

        b(Context context) {
            this.a = context;
        }

        private ah c() {
            return new ah(this, null);
        }

        public b a(List<LocalMedia> list) {
            if (list == null) {
                list = new ArrayList<>();
            }
            this.d = list;
            for (LocalMedia localMedia : list) {
                this.c.add(localMedia.n() ? localMedia.b() : localMedia.h());
            }
            return this;
        }

        public void b() {
            c().c(this.a);
        }

        public b a(bh bhVar) {
            this.f = bhVar;
            return this;
        }

        public b a(String str) {
            this.b = str;
            return this;
        }

        public b a(int i) {
            this.e = i;
            return this;
        }

        public List<File> a() throws IOException {
            return c().a(this.a);
        }
    }

    /* synthetic */ ah(b bVar, a aVar) {
        this(bVar);
    }

    static /* synthetic */ int c(ah ahVar) {
        int i = ahVar.f;
        ahVar.f = i + 1;
        return i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        bh bhVar = this.e;
        if (bhVar == null) {
            return false;
        }
        int i = message.what;
        if (i == 1) {
            bhVar.onStart();
        } else if (i == 2) {
            bhVar.onError((Throwable) message.obj);
        } else if (i == 3) {
            bhVar.a((List) message.obj);
        }
        return false;
    }

    private ah(b bVar) {
        this.f = -1;
        this.b = bVar.c;
        this.c = bVar.d;
        Context unused = bVar.a;
        this.a = bVar.b;
        this.e = bVar.f;
        this.d = bVar.e;
        this.g = new Handler(Looper.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UiThread
    public void c(Context context) {
        List<String> list = this.b;
        if (list == null || (list.size() == 0 && this.e != null)) {
            this.e.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<String> it2 = this.b.iterator();
        this.f = -1;
        while (it2.hasNext()) {
            String next = it2.next();
            if (yg.b(next)) {
                AsyncTask.SERIAL_EXECUTOR.execute(new a(next, context));
            } else {
                bh bhVar = this.e;
                bhVar.onError(new IllegalArgumentException("can not read the path : " + next));
            }
            it2.remove();
        }
    }

    public static b d(Context context) {
        return new b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File b(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = b(context).getAbsolutePath();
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

    @Nullable
    private File a(Context context, String str) {
        File file = new File(new File(lh.a(context)), str);
        if (file.mkdirs()) {
            return file;
        }
        if (!file.exists() || !file.isDirectory()) {
            return null;
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public List<File> a(Context context) throws IOException {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = this.b.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (yg.b(next)) {
                arrayList.add(yg.a(this.d, next) ? new zg(next, b(context, yg.a(next))).a() : new File(next));
            }
            it2.remove();
        }
        return arrayList;
    }

    @Nullable
    private File b(Context context) {
        return a(context, "luban_disk_cache");
    }
}
