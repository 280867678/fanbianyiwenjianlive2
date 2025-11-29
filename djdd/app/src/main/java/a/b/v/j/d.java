package a.b.v.j;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.o0;
import a.b.a.t;
import a.b.a.w0;
import a.b.a.x;
import a.b.v.d.m;
import a.b.v.j.f;
import a.b.v.l.k;
import a.b.v.l.q;
import a.b.v.l.r;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import android.support.v4.content.m.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: FontsContractCompat.java */
/* loaded from: classes.dex */
public class d {
    @o0({o0.a.LIBRARY_GROUP})
    public static final String PARCEL_FONT_RESULTS = "font_results";

    /* renamed from: a  reason: collision with root package name */
    private static final String f434a = "FontsContractCompat";
    @o0({o0.a.LIBRARY_GROUP})

    /* renamed from: b  reason: collision with root package name */
    static final int f435b = -1;
    @o0({o0.a.LIBRARY_GROUP})

    /* renamed from: c  reason: collision with root package name */
    static final int f436c = -2;

    /* renamed from: e  reason: collision with root package name */
    private static final int f438e = 10000;

    /* renamed from: d  reason: collision with root package name */
    static final k<String, Typeface> f437d = new k<>(16);

    /* renamed from: f  reason: collision with root package name */
    private static final a.b.v.j.f f439f = new a.b.v.j.f("fonts", 10, 10000);

    /* renamed from: g  reason: collision with root package name */
    static final Object f440g = new Object();
    @t("sLock")

    /* renamed from: h  reason: collision with root package name */
    static final r<String, ArrayList<f.d<j>>> f441h = new r<>();

    /* renamed from: i  reason: collision with root package name */
    private static final Comparator<byte[]> f442i = new e();

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    static class a implements Callable<j> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f443a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.b.v.j.c f444b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f445c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f446d;

        a(Context context, a.b.v.j.c cVar, int i2, String str) {
            this.f443a = context;
            this.f444b = cVar;
            this.f445c = i2;
            this.f446d = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public j call() throws Exception {
            j a2 = d.a(this.f443a, this.f444b, this.f445c);
            Typeface typeface = a2.f472a;
            if (typeface != null) {
                d.f437d.a(this.f446d, typeface);
            }
            return a2;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    static class b implements f.d<j> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g.a f447a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Handler f448b;

        b(g.a aVar, Handler handler) {
            this.f447a = aVar;
            this.f448b = handler;
        }

        public void a(j jVar) {
            if (jVar == null) {
                this.f447a.a(1, this.f448b);
                return;
            }
            int i2 = jVar.f473b;
            if (i2 == 0) {
                this.f447a.a(jVar.f472a, this.f448b);
            } else {
                this.f447a.a(i2, this.f448b);
            }
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    static class c implements f.d<j> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f449a;

        c(String str) {
            this.f449a = str;
        }

        public void a(j jVar) {
            synchronized (d.f440g) {
                ArrayList<f.d<j>> arrayList = d.f441h.get(this.f449a);
                if (arrayList != null) {
                    d.f441h.remove(this.f449a);
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        arrayList.get(i2).a(jVar);
                    }
                }
            }
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: a.b.v.j.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class RunnableC0027d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f450a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.b.v.j.c f451b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Handler f452c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i f453d;

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$a */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(-1);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$b */
        /* loaded from: classes.dex */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(-2);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$c */
        /* loaded from: classes.dex */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(-3);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$d  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0028d implements Runnable {
            RunnableC0028d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(-3);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$e */
        /* loaded from: classes.dex */
        class e implements Runnable {
            e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(1);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$f */
        /* loaded from: classes.dex */
        class f implements Runnable {
            f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(-3);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$g */
        /* loaded from: classes.dex */
        class g implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f460a;

            g(int i2) {
                this.f460a = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(this.f460a);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$h */
        /* loaded from: classes.dex */
        class h implements Runnable {
            h() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(-3);
            }
        }

        /* compiled from: FontsContractCompat.java */
        /* renamed from: a.b.v.j.d$d$i */
        /* loaded from: classes.dex */
        class i implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Typeface f463a;

            i(Typeface typeface) {
                this.f463a = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0027d.this.f453d.a(this.f463a);
            }
        }

        RunnableC0027d(Context context, a.b.v.j.c cVar, Handler handler, i iVar) {
            this.f450a = context;
            this.f451b = cVar;
            this.f452c = handler;
            this.f453d = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g a2 = d.a(this.f450a, (CancellationSignal) null, this.f451b);
                if (a2.b() != 0) {
                    int b2 = a2.b();
                    if (b2 == 1) {
                        this.f452c.post(new b());
                    } else if (b2 != 2) {
                        this.f452c.post(new RunnableC0028d());
                    } else {
                        this.f452c.post(new c());
                    }
                } else {
                    h[] a3 = a2.a();
                    if (a3 == null || a3.length == 0) {
                        this.f452c.post(new e());
                        return;
                    }
                    for (h hVar : a3) {
                        if (hVar.a() != 0) {
                            int a4 = hVar.a();
                            if (a4 < 0) {
                                this.f452c.post(new f());
                                return;
                            } else {
                                this.f452c.post(new g(a4));
                                return;
                            }
                        }
                    }
                    Typeface a5 = d.a(this.f450a, (CancellationSignal) null, a3);
                    if (a5 == null) {
                        this.f452c.post(new h());
                    } else {
                        this.f452c.post(new i(a5));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.f452c.post(new a());
            }
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    static class e implements Comparator<byte[]> {
        e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            int i2;
            int i3;
            if (bArr.length != bArr2.length) {
                i2 = bArr.length;
                i3 = bArr2.length;
            } else {
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    if (bArr[i4] != bArr2[i4]) {
                        i2 = bArr[i4];
                        i3 = bArr2[i4];
                    }
                }
                return 0;
            }
            return i2 - i3;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    public static final class f implements BaseColumns {
        public static final String FILE_ID = "file_id";
        public static final String ITALIC = "font_italic";
        public static final String RESULT_CODE = "result_code";
        public static final int RESULT_CODE_FONT_NOT_FOUND = 1;
        public static final int RESULT_CODE_FONT_UNAVAILABLE = 2;
        public static final int RESULT_CODE_MALFORMED_QUERY = 3;
        public static final int RESULT_CODE_OK = 0;
        public static final String TTC_INDEX = "font_ttc_index";
        public static final String VARIATION_SETTINGS = "font_variation_settings";
        public static final String WEIGHT = "font_weight";
    }

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    public static class g {
        public static final int STATUS_OK = 0;
        public static final int STATUS_UNEXPECTED_DATA_PROVIDED = 2;
        public static final int STATUS_WRONG_CERTIFICATES = 1;

        /* renamed from: a  reason: collision with root package name */
        private final int f465a;

        /* renamed from: b  reason: collision with root package name */
        private final h[] f466b;

        @o0({o0.a.LIBRARY_GROUP})
        public g(int i2, @h0 h[] hVarArr) {
            this.f465a = i2;
            this.f466b = hVarArr;
        }

        public h[] a() {
            return this.f466b;
        }

        public int b() {
            return this.f465a;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f467a;

        /* renamed from: b  reason: collision with root package name */
        private final int f468b;

        /* renamed from: c  reason: collision with root package name */
        private final int f469c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f470d;

        /* renamed from: e  reason: collision with root package name */
        private final int f471e;

        @o0({o0.a.LIBRARY_GROUP})
        public h(@g0 Uri uri, @x(from = 0) int i2, @x(from = 1, to = 1000) int i3, boolean z, int i4) {
            this.f467a = (Uri) q.a(uri);
            this.f468b = i2;
            this.f469c = i3;
            this.f470d = z;
            this.f471e = i4;
        }

        public int a() {
            return this.f471e;
        }

        @x(from = 0)
        public int b() {
            return this.f468b;
        }

        @g0
        public Uri c() {
            return this.f467a;
        }

        @x(from = 1, to = com.duoduo.util.t.T_MS_SECOND)
        public int d() {
            return this.f469c;
        }

        public boolean e() {
            return this.f470d;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    public static class i {
        public static final int FAIL_REASON_FONT_LOAD_ERROR = -3;
        public static final int FAIL_REASON_FONT_NOT_FOUND = 1;
        public static final int FAIL_REASON_FONT_UNAVAILABLE = 2;
        public static final int FAIL_REASON_MALFORMED_QUERY = 3;
        public static final int FAIL_REASON_PROVIDER_NOT_FOUND = -1;
        public static final int FAIL_REASON_SECURITY_VIOLATION = -4;
        public static final int FAIL_REASON_WRONG_CERTIFICATES = -2;
        @o0({o0.a.LIBRARY_GROUP})
        public static final int RESULT_OK = 0;

        /* compiled from: FontsContractCompat.java */
        @o0({o0.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface a {
        }

        public void a(int i2) {
        }

        public void a(Typeface typeface) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FontsContractCompat.java */
    /* loaded from: classes.dex */
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        final Typeface f472a;

        /* renamed from: b  reason: collision with root package name */
        final int f473b;

        j(@h0 Typeface typeface, int i2) {
            this.f472a = typeface;
            this.f473b = i2;
        }
    }

    private d() {
    }

    @g0
    static j a(Context context, a.b.v.j.c cVar, int i2) {
        try {
            g a2 = a(context, (CancellationSignal) null, cVar);
            int i3 = -3;
            if (a2.b() == 0) {
                Typeface a3 = a.b.v.d.g.a(context, null, a2.a(), i2);
                if (a3 != null) {
                    i3 = 0;
                }
                return new j(a3, i3);
            }
            if (a2.b() == 1) {
                i3 = -2;
            }
            return new j(null, i3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new j(null, -1);
        }
    }

    @o0({o0.a.LIBRARY_GROUP})
    public static void a() {
        f437d.b();
    }

    @o0({o0.a.LIBRARY_GROUP})
    public static Typeface a(Context context, a.b.v.j.c cVar, @h0 g.a aVar, @h0 Handler handler, boolean z, int i2, int i3) {
        String str = cVar.c() + "-" + i3;
        Typeface b2 = f437d.b((k<String, Typeface>) str);
        if (b2 != null) {
            if (aVar != null) {
                aVar.a(b2);
            }
            return b2;
        } else if (!z || i2 != -1) {
            a aVar2 = new a(context, cVar, i3, str);
            if (z) {
                try {
                    return ((j) f439f.a(aVar2, i2)).f472a;
                } catch (InterruptedException unused) {
                    return null;
                }
            } else {
                b bVar = aVar == null ? null : new b(aVar, handler);
                synchronized (f440g) {
                    if (f441h.containsKey(str)) {
                        if (bVar != null) {
                            f441h.get(str).add(bVar);
                        }
                        return null;
                    }
                    if (bVar != null) {
                        ArrayList<f.d<j>> arrayList = new ArrayList<>();
                        arrayList.add(bVar);
                        f441h.put(str, arrayList);
                    }
                    f439f.a(aVar2, new c(str));
                    return null;
                }
            }
        } else {
            j a2 = a(context, cVar, i3);
            if (aVar != null) {
                int i4 = a2.f473b;
                if (i4 == 0) {
                    aVar.a(a2.f472a, handler);
                } else {
                    aVar.a(i4, handler);
                }
            }
            return a2.f472a;
        }
    }

    public static void a(@g0 Context context, @g0 a.b.v.j.c cVar, @g0 i iVar, @g0 Handler handler) {
        handler.post(new RunnableC0027d(context, cVar, new Handler(), iVar));
    }

    @h0
    public static Typeface a(@g0 Context context, @h0 CancellationSignal cancellationSignal, @g0 h[] hVarArr) {
        return a.b.v.d.g.a(context, cancellationSignal, hVarArr, 0);
    }

    @l0(19)
    @o0({o0.a.LIBRARY_GROUP})
    public static Map<Uri, ByteBuffer> a(Context context, h[] hVarArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (h hVar : hVarArr) {
            if (hVar.a() == 0) {
                Uri c2 = hVar.c();
                if (!hashMap.containsKey(c2)) {
                    hashMap.put(c2, m.a(context, cancellationSignal, c2));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    @g0
    public static g a(@g0 Context context, @h0 CancellationSignal cancellationSignal, @g0 a.b.v.j.c cVar) throws PackageManager.NameNotFoundException {
        ProviderInfo a2 = a(context.getPackageManager(), cVar, context.getResources());
        if (a2 == null) {
            return new g(1, null);
        }
        return new g(0, a(context, cVar, a2.authority, cancellationSignal));
    }

    @h0
    @o0({o0.a.LIBRARY_GROUP})
    @w0
    public static ProviderInfo a(@g0 PackageManager packageManager, @g0 a.b.v.j.c cVar, @h0 Resources resources) throws PackageManager.NameNotFoundException {
        String d2 = cVar.d();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(d2, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + d2);
        } else if (resolveContentProvider.packageName.equals(cVar.e())) {
            List<byte[]> a2 = a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(a2, f442i);
            List<List<byte[]>> a3 = a(cVar, resources);
            for (int i2 = 0; i2 < a3.size(); i2++) {
                ArrayList arrayList = new ArrayList(a3.get(i2));
                Collections.sort(arrayList, f442i);
                if (a(a2, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        } else {
            throw new PackageManager.NameNotFoundException("Found content provider " + d2 + ", but package was not " + cVar.e());
        }
    }

    private static List<List<byte[]>> a(a.b.v.j.c cVar, Resources resources) {
        if (cVar.a() != null) {
            return cVar.a();
        }
        return android.support.v4.content.m.d.a(resources, cVar.b());
    }

    private static boolean a(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!Arrays.equals(list.get(i2), list2.get(i2))) {
                return false;
            }
        }
        return true;
    }

    private static List<byte[]> a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x012b  */
    @a.b.a.g0
    @a.b.a.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static a.b.v.j.d.h[] a(android.content.Context r19, a.b.v.j.c r20, java.lang.String r21, android.os.CancellationSignal r22) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.v.j.d.a(android.content.Context, a.b.v.j.c, java.lang.String, android.os.CancellationSignal):a.b.v.j.d$h[]");
    }
}
