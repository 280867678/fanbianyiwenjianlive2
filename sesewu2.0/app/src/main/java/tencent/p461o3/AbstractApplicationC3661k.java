package tencent.p461o3;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.qq.ssw.v2.nidongde.p016sg.p017db.SGRoomDatabase;
import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.UMLHelper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;
import tencent.p116d1.MultiDex;
import tencent.p127dc.C1547p;
import tencent.p130df.FGDefaultHttpDataSource;
import tencent.p211g1.RoomDatabase;
import tencent.p293il.SGDao;
import tencent.p382lh.LSJHttpDataSource;
import tencent.p412mg.KSHttpDataSource;
import tencent.p583s1.outline;
import tencent.p629tg.KuaiGouHttpDataSource;
import tencent.p703vs.C5964j;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;

/* compiled from: AbstractMovieApplication.java */
/* renamed from: tencent.o3.k */
/* loaded from: classes.dex */
public abstract class AbstractApplicationC3661k extends Application {

    /* renamed from: a */
    public static FirebaseAnalytics f15442a;

    /* renamed from: b */
    public static String[] f15443b = UMLHelper.fetchDomain();

    /* renamed from: c */
    public static AbstractApplicationC3661k f15444c;

    /* renamed from: d */
    public static AbstractC6127k.AbstractC6128a f15445d;

    /* renamed from: e */
    public static AbstractC6127k.AbstractC6128a f15446e;

    /* renamed from: f */
    public static AbstractC6127k.AbstractC6128a f15447f;

    /* renamed from: g */
    public static AbstractC6127k.AbstractC6128a f15448g;

    /* renamed from: h */
    public static AbstractC6127k.AbstractC6128a f15449h;

    /* renamed from: i */
    public static AbstractC6127k.AbstractC6128a f15450i;

    /* renamed from: j */
    public static ExoMediaSourceInterceptListener f15451j;

    /* renamed from: k */
    public static ExoMediaSourceInterceptListener f15452k;

    /* renamed from: l */
    public static ExoMediaSourceInterceptListener f15453l;

    /* renamed from: m */
    public static ExoMediaSourceInterceptListener f15454m;

    /* renamed from: n */
    public static ExoMediaSourceInterceptListener f15455n;

    /* renamed from: o */
    public static ExoMediaSourceInterceptListener f15456o;

    /* renamed from: p */
    public static ExoMediaSourceInterceptListener f15457p;

    /* renamed from: q */
    public static ExoMediaSourceInterceptListener f15458q;

    /* renamed from: r */
    public static ExoMediaSourceInterceptListener f15459r;

    /* renamed from: s */
    public static AbstractC6127k.AbstractC6128a f15460s;

    static {
        System.loadLibrary("umeng");
    }

    /* renamed from: a */
    public static AbstractC6127k.AbstractC6128a m6433a() {
        if (f15445d == null) {
            AbstractApplicationC3661k kVar = f15444c;
            f15445d = new DefaultDataSourceFactory(kVar, C6958m0.m650C(kVar, "ExoSourceManager/2.1.0 (Linux;Android 8.1.0) ExoPlayerLib/2.11.3"), (TransferListener) null);
        }
        return f15445d;
    }

    /* renamed from: b */
    public static AbstractC6127k.AbstractC6128a m6432b() {
        if (f15446e == null) {
            AbstractApplicationC3661k kVar = f15444c;
            f15446e = new DefaultDataSourceFactory(kVar, C6958m0.m650C(kVar, "lt"), (TransferListener) null);
        }
        return f15446e;
    }

    /* renamed from: c */
    public static AbstractC6127k.AbstractC6128a m6431c() {
        if (f15447f == null) {
            AbstractApplicationC3661k kVar = f15444c;
            FGDefaultHttpDataSource.C1577b bVar = new FGDefaultHttpDataSource.C1577b();
            bVar.f7901b = C6958m0.m650C(f15444c, "dd");
            f15447f = new DefaultDataSourceFactory(kVar, (TransferListener) null, bVar);
        }
        return f15447f;
    }

    /* renamed from: d */
    public static AbstractC6127k.AbstractC6128a m6430d() {
        if (f15448g == null) {
            AbstractApplicationC3661k kVar = f15444c;
            LSJHttpDataSource.C3111b bVar = new LSJHttpDataSource.C3111b();
            bVar.f13413b = C1547p.m9082a();
            f15448g = new DefaultDataSourceFactory(kVar, (TransferListener) null, bVar);
        }
        return f15448g;
    }

    /* renamed from: e */
    public static AbstractC6127k.AbstractC6128a m6429e() {
        if (f15449h == null) {
            AbstractApplicationC3661k kVar = f15444c;
            KSHttpDataSource.C3242b bVar = new KSHttpDataSource.C3242b();
            bVar.f13858b = "dd";
            f15449h = new DefaultDataSourceFactory(kVar, (TransferListener) null, bVar);
        }
        return f15449h;
    }

    /* renamed from: f */
    public static AbstractC6127k.AbstractC6128a m6428f() {
        if (f15460s == null) {
            AbstractApplicationC3661k kVar = f15444c;
            KuaiGouHttpDataSource.C5479b bVar = new KuaiGouHttpDataSource.C5479b();
            bVar.f20760b = "dd";
            f15460s = new DefaultDataSourceFactory(kVar, (TransferListener) null, bVar);
        }
        return f15460s;
    }

    /* renamed from: g */
    public static SGDao m6427g() {
        SGRoomDatabase.C0509a aVar = SGRoomDatabase.f2949k;
        final AbstractApplicationC3661k kVar = f15444c;
        C5964j.m2153e(kVar, UContent.f3484Q);
        SGRoomDatabase sGRoomDatabase = SGRoomDatabase.f2950l;
        if (sGRoomDatabase == null) {
            synchronized (aVar) {
                RoomDatabase.C2079a aVar2 = new RoomDatabase.C2079a(kVar.getApplicationContext(), SGRoomDatabase.class, "sg_database.db");
                aVar2.f9549i = new Callable() { // from class: tencent.hl.a
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Context context = kVar;
                        C5964j.m2153e(context, "$context");
                        ZipInputStream zipInputStream = new ZipInputStream(context.getAssets().open("sg/sg_xrk_830.db.zip"));
                        zipInputStream.getNextEntry();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            if (read > 0) {
                                byteArrayOutputStream.write(bArr, 0, read);
                            } else {
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                byteArrayOutputStream.close();
                                zipInputStream.closeEntry();
                                zipInputStream.close();
                                return byteArrayInputStream;
                            }
                        }
                    }
                };
                aVar2.f9546f = false;
                aVar2.f9547g = true;
                RoomDatabase a = aVar2.m8506a();
                C5964j.m2154d(a, "databaseBuilder(\n       …                 .build()");
                sGRoomDatabase = (SGRoomDatabase) a;
                SGRoomDatabase.f2950l = sGRoomDatabase;
            }
        }
        return sGRoomDatabase.mo11467f();
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        ApplicationInfo applicationInfo;
        super.attachBaseContext(context);
        Set<File> set = MultiDex.f7146a;
        Log.i("MultiDex", "Installing application");
        try {
            if (MultiDex.f7147b) {
                Log.i("MultiDex", "VM has multidex support, MultiDex support library is disabled.");
            } else {
                try {
                    applicationInfo = getApplicationInfo();
                } catch (RuntimeException e) {
                    Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e);
                    applicationInfo = null;
                }
                if (applicationInfo == null) {
                    Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
                } else {
                    MultiDex.m9300c(this, new File(applicationInfo.sourceDir), new File(applicationInfo.dataDir), "secondary-dexes", "", true);
                    Log.i("MultiDex", "install done");
                }
            }
            f15444c = this;
            f15442a = FirebaseAnalytics.getInstance(this);
        } catch (Exception e2) {
            Log.e("MultiDex", "MultiDex installation failure", e2);
            StringBuilder T = outline.m3646T("MultiDex installation failed (");
            T.append(e2.getMessage());
            T.append(").");
            throw new RuntimeException(T.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x034d, code lost:
        if ((getApplicationInfo().flags & 2) == 0) goto L92;
     */
    @Override // android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate() {
        /*
            Method dump skipped, instructions count: 905
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p461o3.AbstractApplicationC3661k.onCreate():void");
    }
}
