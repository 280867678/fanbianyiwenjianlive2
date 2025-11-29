package p481l.p482a.p483a;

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

/* renamed from: l.a.a.e */
/* loaded from: classes2.dex */
public class C8142e implements Handler.Callback {

    /* renamed from: a */
    private String f31527a;

    /* renamed from: b */
    private boolean f31528b;

    /* renamed from: c */
    private int f31529c;

    /* renamed from: d */
    private AbstractC8147g f31530d;

    /* renamed from: e */
    private AbstractC8146f f31531e;

    /* renamed from: f */
    private AbstractC8139b f31532f;

    /* renamed from: g */
    private List<AbstractC8141d> f31533g;

    /* renamed from: h */
    private Handler f31534h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l.a.a.e$a */
    /* loaded from: classes2.dex */
    public class RunnableC8143a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f31535a;

        /* renamed from: b */
        final /* synthetic */ AbstractC8141d f31536b;

        RunnableC8143a(Context context, AbstractC8141d abstractC8141d) {
            this.f31535a = context;
            this.f31536b = abstractC8141d;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C8142e.this.f31534h.sendMessage(C8142e.this.f31534h.obtainMessage(1));
                C8142e.this.f31534h.sendMessage(C8142e.this.f31534h.obtainMessage(0, C8142e.this.m233d(this.f31535a, this.f31536b)));
            } catch (IOException e) {
                C8142e.this.f31534h.sendMessage(C8142e.this.f31534h.obtainMessage(2, e));
            }
        }
    }

    /* renamed from: l.a.a.e$b */
    /* loaded from: classes2.dex */
    public static class C8144b {

        /* renamed from: a */
        private Context f31538a;

        /* renamed from: b */
        private String f31539b;

        /* renamed from: c */
        private boolean f31540c;

        /* renamed from: e */
        private AbstractC8147g f31542e;

        /* renamed from: f */
        private AbstractC8146f f31543f;

        /* renamed from: g */
        private AbstractC8139b f31544g;

        /* renamed from: d */
        private int f31541d = 100;

        /* renamed from: h */
        private List<AbstractC8141d> f31545h = new ArrayList();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: l.a.a.e$b$a */
        /* loaded from: classes2.dex */
        public class C8145a implements AbstractC8141d {

            /* renamed from: a */
            final /* synthetic */ String f31546a;

            C8145a(String str) {
                this.f31546a = str;
            }

            @Override // p481l.p482a.p483a.AbstractC8141d
            /* renamed from: a */
            public InputStream mo214a() {
                return new FileInputStream(this.f31546a);
            }

            @Override // p481l.p482a.p483a.AbstractC8141d
            /* renamed from: b */
            public String mo213b() {
                return this.f31546a;
            }
        }

        C8144b(Context context) {
            this.f31538a = context;
        }

        /* renamed from: g */
        private C8142e m220g() {
            return new C8142e(this, null);
        }

        /* renamed from: h */
        public C8144b m219h(int i) {
            this.f31541d = i;
            return this;
        }

        /* renamed from: i */
        public void m218i() {
            m220g().m228i(this.f31538a);
        }

        /* renamed from: j */
        public C8144b m217j(String str) {
            this.f31545h.add(new C8145a(str));
            return this;
        }

        /* renamed from: k */
        public C8144b m216k(AbstractC8146f abstractC8146f) {
            this.f31543f = abstractC8146f;
            return this;
        }

        /* renamed from: l */
        public C8144b m215l(boolean z) {
            this.f31540c = z;
            return this;
        }
    }

    private C8142e(C8144b c8144b) {
        this.f31527a = c8144b.f31539b;
        this.f31530d = c8144b.f31542e;
        this.f31533g = c8144b.f31545h;
        this.f31531e = c8144b.f31543f;
        this.f31529c = c8144b.f31541d;
        this.f31532f = c8144b.f31544g;
        this.f31534h = new Handler(Looper.getMainLooper(), this);
    }

    /* synthetic */ C8142e(C8144b c8144b, RunnableC8143a runnableC8143a) {
        this(c8144b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public File m233d(Context context, AbstractC8141d abstractC8141d) {
        C8140c c8140c;
        EnumC8138a enumC8138a = EnumC8138a.SINGLE;
        File m230g = m230g(context, enumC8138a.extSuffix(abstractC8141d));
        AbstractC8147g abstractC8147g = this.f31530d;
        if (abstractC8147g != null) {
            m230g = m229h(context, abstractC8147g.m209a(abstractC8141d.mo213b()));
        }
        AbstractC8139b abstractC8139b = this.f31532f;
        if (abstractC8139b != null) {
            if (!abstractC8139b.m240a(abstractC8141d.mo213b()) || !enumC8138a.needCompress(this.f31529c, abstractC8141d.mo213b())) {
                return new File(abstractC8141d.mo213b());
            }
            c8140c = new C8140c(abstractC8141d, m230g, this.f31528b);
        } else if (!enumC8138a.needCompress(this.f31529c, abstractC8141d.mo213b())) {
            return new File(abstractC8141d.mo213b());
        } else {
            c8140c = new C8140c(abstractC8141d, m230g, this.f31528b);
        }
        return c8140c.m239a();
    }

    /* renamed from: e */
    private File m232e(Context context) {
        return m231f(context, "luban_disk_cache");
    }

    /* renamed from: f */
    private static File m231f(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            if (Log.isLoggable("Luban", 6)) {
                Log.e("Luban", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(externalCacheDir, str);
        if (!file.mkdirs() && (!file.exists() || !file.isDirectory())) {
            return null;
        }
        return file;
    }

    /* renamed from: g */
    private File m230g(Context context, String str) {
        if (TextUtils.isEmpty(this.f31527a)) {
            this.f31527a = m232e(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f31527a);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    /* renamed from: h */
    private File m229h(Context context, String str) {
        if (TextUtils.isEmpty(this.f31527a)) {
            this.f31527a = m232e(context).getAbsolutePath();
        }
        return new File(this.f31527a + "/" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m228i(Context context) {
        List<AbstractC8141d> list = this.f31533g;
        if (list == null || (list.size() == 0 && this.f31531e != null)) {
            this.f31531e.mo212a(new NullPointerException("image file cannot be null"));
        }
        Iterator<AbstractC8141d> it = this.f31533g.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new RunnableC8143a(context, it.next()));
            it.remove();
        }
    }

    /* renamed from: j */
    public static C8144b m227j(Context context) {
        return new C8144b(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AbstractC8146f abstractC8146f = this.f31531e;
        if (abstractC8146f == null) {
            return false;
        }
        int i = message.what;
        if (i == 0) {
            abstractC8146f.mo210c((File) message.obj);
        } else if (i == 1) {
            abstractC8146f.mo211b();
        } else if (i == 2) {
            abstractC8146f.mo212a((Throwable) message.obj);
        }
        return false;
    }
}
