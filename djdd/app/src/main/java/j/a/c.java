package j.a;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.SparseArray;
import com.stub.StubApp;
import j.a.i.e;
import java.util.ArrayList;
import java.util.List;
import skin.support.app.d;

/* compiled from: SkinCompatManager.java */
/* loaded from: classes.dex */
public class c extends j.a.h.a {
    public static final int SKIN_LOADER_STRATEGY_ASSETS = 0;
    public static final int SKIN_LOADER_STRATEGY_BUILD_IN = 1;
    public static final int SKIN_LOADER_STRATEGY_NONE = -1;
    public static final int SKIN_LOADER_STRATEGY_PREFIX_BUILD_IN = 2;

    /* renamed from: k  reason: collision with root package name */
    private static volatile c f12778k;

    /* renamed from: c  reason: collision with root package name */
    private final Context f12780c;

    /* renamed from: b  reason: collision with root package name */
    private final Object f12779b = new Object();

    /* renamed from: d  reason: collision with root package name */
    private boolean f12781d = false;

    /* renamed from: e  reason: collision with root package name */
    private List<d> f12782e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List<d> f12783f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private SparseArray<AbstractC0345c> f12784g = new SparseArray<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f12785h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f12786i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f12787j = true;

    /* compiled from: SkinCompatManager.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(String str);

        void b();

        void onSuccess();
    }

    /* compiled from: SkinCompatManager.java */
    /* renamed from: j.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0345c {
        int a();

        ColorStateList a(Context context, String str, int i2);

        String a(Context context, String str);

        Drawable b(Context context, String str, int i2);

        ColorStateList c(Context context, String str, int i2);

        String d(Context context, String str, int i2);
    }

    private c(Context context) {
        this.f12780c = StubApp.getOrigApplicationContext(context.getApplicationContext());
        o();
    }

    public static c n() {
        return f12778k;
    }

    private void o() {
        this.f12784g.put(-1, new j.a.g.c());
        this.f12784g.put(0, new j.a.g.a());
        this.f12784g.put(1, new j.a.g.b());
        this.f12784g.put(2, new j.a.g.d());
    }

    public Context d() {
        return this.f12780c;
    }

    @Deprecated
    public String e() {
        return e.e().b();
    }

    public List<d> f() {
        return this.f12783f;
    }

    public List<d> g() {
        return this.f12782e;
    }

    public SparseArray<AbstractC0345c> h() {
        return this.f12784g;
    }

    public boolean i() {
        return this.f12785h;
    }

    public boolean j() {
        return this.f12786i;
    }

    public boolean k() {
        return this.f12787j;
    }

    public AsyncTask l() {
        String b2 = e.e().b();
        int c2 = e.e().c();
        if (TextUtils.isEmpty(b2) || c2 == -1) {
            return null;
        }
        return a(b2, null, c2);
    }

    public void m() {
        a("", -1);
    }

    public c b(d dVar) {
        this.f12782e.add(dVar);
        return this;
    }

    public c c(boolean z) {
        this.f12787j = z;
        return this;
    }

    public static c a(Context context) {
        if (f12778k == null) {
            synchronized (c.class) {
                if (f12778k == null) {
                    f12778k = new c(context);
                }
            }
        }
        e.a(context);
        return f12778k;
    }

    public c b(boolean z) {
        this.f12786i = z;
        return this;
    }

    @Deprecated
    public AsyncTask c(String str) {
        return a(str, (b) null);
    }

    @h0
    public Resources b(String str) {
        try {
            PackageInfo packageArchiveInfo = this.f12780c.getPackageManager().getPackageArchiveInfo(str, 0);
            packageArchiveInfo.applicationInfo.sourceDir = str;
            packageArchiveInfo.applicationInfo.publicSourceDir = str;
            Resources resourcesForApplication = this.f12780c.getPackageManager().getResourcesForApplication(packageArchiveInfo.applicationInfo);
            Resources resources = this.f12780c.getResources();
            return new Resources(resourcesForApplication.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static c a(Application application) {
        a((Context) application);
        skin.support.app.a.a(application);
        return f12778k;
    }

    public c a(AbstractC0345c cVar) {
        this.f12784g.put(cVar.a(), cVar);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinCompatManager.java */
    /* loaded from: classes.dex */
    public class a extends AsyncTask<String, Void, String> {

        /* renamed from: a  reason: collision with root package name */
        private final b f12788a;

        /* renamed from: b  reason: collision with root package name */
        private final AbstractC0345c f12789b;

        a(@h0 b bVar, @g0 AbstractC0345c cVar) {
            this.f12788a = bVar;
            this.f12789b = cVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String doInBackground(String... strArr) {
            synchronized (c.this.f12779b) {
                while (c.this.f12781d) {
                    try {
                        c.this.f12779b.wait();
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
                c.this.f12781d = true;
            }
            try {
                if (strArr.length == 1) {
                    if (TextUtils.isEmpty(this.f12789b.a(c.this.f12780c, strArr[0]))) {
                        j.a.e.a.d.e().a(this.f12789b);
                    }
                    return strArr[0];
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            j.a.e.a.d.e().d();
            return null;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            b bVar = this.f12788a;
            if (bVar != null) {
                bVar.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(String str) {
            synchronized (c.this.f12779b) {
                if (str != null) {
                    e.e().a(str).a(this.f12789b.a()).a();
                    c.this.c();
                    if (this.f12788a != null) {
                        this.f12788a.onSuccess();
                    }
                } else {
                    e.e().a("").a(-1).a();
                    if (this.f12788a != null) {
                        this.f12788a.a("皮肤资源获取失败");
                    }
                }
                c.this.f12781d = false;
                c.this.f12779b.notifyAll();
            }
        }
    }

    public c a(d dVar) {
        this.f12783f.add(dVar);
        return this;
    }

    public c a(boolean z) {
        this.f12785h = z;
        return this;
    }

    public AsyncTask a(b bVar) {
        String b2 = e.e().b();
        int c2 = e.e().c();
        if (TextUtils.isEmpty(b2) || c2 == -1) {
            return null;
        }
        return a(b2, bVar, c2);
    }

    @Deprecated
    public AsyncTask a(String str, b bVar) {
        return a(str, bVar, 0);
    }

    public AsyncTask a(String str, int i2) {
        return a(str, null, i2);
    }

    public AsyncTask a(String str, b bVar, int i2) {
        AbstractC0345c cVar = this.f12784g.get(i2);
        if (cVar == null) {
            return null;
        }
        return new a(bVar, cVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
    }

    public String a(String str) {
        return this.f12780c.getPackageManager().getPackageArchiveInfo(str, 1).packageName;
    }
}
