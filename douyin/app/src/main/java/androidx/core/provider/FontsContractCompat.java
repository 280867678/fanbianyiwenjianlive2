package androidx.core.provider;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.f;
import androidx.core.graphics.j;
import androidx.core.graphics.q;
import androidx.core.provider.b;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.model.FileDownloadModel;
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

/* loaded from: classes.dex */
public class FontsContractCompat {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a  reason: collision with root package name */
    public static final String f1009a = "font_results";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: b  reason: collision with root package name */
    static final int f1010b = -1;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: c  reason: collision with root package name */
    static final int f1011c = -2;
    private static final int e = 10000;

    /* renamed from: d  reason: collision with root package name */
    static final b.b.g<String, Typeface> f1012d = new b.b.g<>(16);
    private static final androidx.core.provider.b f = new androidx.core.provider.b("fonts", 10, 10000);
    static final Object g = new Object();
    @GuardedBy("sLock")
    static final b.b.i<String, ArrayList<b.d<i>>> h = new b.b.i<>();
    private static final Comparator<byte[]> i = new e();

    /* loaded from: classes.dex */
    public static class FontRequestCallback {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a  reason: collision with root package name */
        public static final int f1013a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f1014b = -1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f1015c = -2;

        /* renamed from: d  reason: collision with root package name */
        public static final int f1016d = -3;
        public static final int e = -4;
        public static final int f = 1;
        public static final int g = 2;
        public static final int h = 3;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* loaded from: classes.dex */
        public @interface FontRequestFailReason {
        }

        public void a(int i) {
        }

        public void a(Typeface typeface) {
        }
    }

    /* loaded from: classes.dex */
    class a implements Callable<i> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f1017a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.a f1018b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f1019c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f1020d;

        a(Context context, androidx.core.provider.a aVar, int i, String str) {
            this.f1017a = context;
            this.f1018b = aVar;
            this.f1019c = i;
            this.f1020d = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public i call() throws Exception {
            i a2 = FontsContractCompat.a(this.f1017a, this.f1018b, this.f1019c);
            Typeface typeface = a2.f1036a;
            if (typeface != null) {
                FontsContractCompat.f1012d.a(this.f1020d, typeface);
            }
            return a2;
        }
    }

    /* loaded from: classes.dex */
    class b implements b.d<i> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f.a f1021a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Handler f1022b;

        b(f.a aVar, Handler handler) {
            this.f1021a = aVar;
            this.f1022b = handler;
        }

        public void a(i iVar) {
            if (iVar == null) {
                this.f1021a.a(1, this.f1022b);
                return;
            }
            int i = iVar.f1037b;
            if (i == 0) {
                this.f1021a.a(iVar.f1036a, this.f1022b);
            } else {
                this.f1021a.a(i, this.f1022b);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements b.d<i> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f1023a;

        c(String str) {
            this.f1023a = str;
        }

        public void a(i iVar) {
            synchronized (FontsContractCompat.g) {
                ArrayList<b.d<i>> arrayList = FontsContractCompat.h.get(this.f1023a);
                if (arrayList != null) {
                    FontsContractCompat.h.remove(this.f1023a);
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList.get(i).a(iVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {
        final /* synthetic */ Context o0;
        final /* synthetic */ androidx.core.provider.a p0;
        final /* synthetic */ Handler q0;
        final /* synthetic */ FontRequestCallback r0;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(-1);
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(-2);
            }
        }

        /* loaded from: classes.dex */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(-3);
            }
        }

        /* renamed from: androidx.core.provider.FontsContractCompat$d$d  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0026d implements Runnable {
            RunnableC0026d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(-3);
            }
        }

        /* loaded from: classes.dex */
        class e implements Runnable {
            e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(1);
            }
        }

        /* loaded from: classes.dex */
        class f implements Runnable {
            f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(-3);
            }
        }

        /* loaded from: classes.dex */
        class g implements Runnable {
            final /* synthetic */ int o0;

            g(int i) {
                this.o0 = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(this.o0);
            }
        }

        /* loaded from: classes.dex */
        class h implements Runnable {
            h() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(-3);
            }
        }

        /* loaded from: classes.dex */
        class i implements Runnable {
            final /* synthetic */ Typeface o0;

            i(Typeface typeface) {
                this.o0 = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.r0.a(this.o0);
            }
        }

        d(Context context, androidx.core.provider.a aVar, Handler handler, FontRequestCallback fontRequestCallback) {
            this.o0 = context;
            this.p0 = aVar;
            this.q0 = handler;
            this.r0 = fontRequestCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g a2 = FontsContractCompat.a(this.o0, (CancellationSignal) null, this.p0);
                if (a2.b() != 0) {
                    int b2 = a2.b();
                    if (b2 == 1) {
                        this.q0.post(new b());
                    } else if (b2 != 2) {
                        this.q0.post(new RunnableC0026d());
                    } else {
                        this.q0.post(new c());
                    }
                } else {
                    h[] a3 = a2.a();
                    if (a3 == null || a3.length == 0) {
                        this.q0.post(new e());
                        return;
                    }
                    for (h hVar : a3) {
                        if (hVar.a() != 0) {
                            int a4 = hVar.a();
                            if (a4 < 0) {
                                this.q0.post(new f());
                                return;
                            } else {
                                this.q0.post(new g(a4));
                                return;
                            }
                        }
                    }
                    Typeface a5 = FontsContractCompat.a(this.o0, (CancellationSignal) null, a3);
                    if (a5 == null) {
                        this.q0.post(new h());
                    } else {
                        this.q0.post(new i(a5));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.q0.post(new a());
            }
        }
    }

    /* loaded from: classes.dex */
    class e implements Comparator<byte[]> {
        e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            int i;
            int i2;
            if (bArr.length != bArr2.length) {
                i = bArr.length;
                i2 = bArr2.length;
            } else {
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    if (bArr[i3] != bArr2[i3]) {
                        i = bArr[i3];
                        i2 = bArr2[i3];
                    }
                }
                return 0;
            }
            return i - i2;
        }
    }

    /* loaded from: classes.dex */
    public static final class f implements BaseColumns {

        /* renamed from: a  reason: collision with root package name */
        public static final String f1024a = "file_id";

        /* renamed from: b  reason: collision with root package name */
        public static final String f1025b = "font_ttc_index";

        /* renamed from: c  reason: collision with root package name */
        public static final String f1026c = "font_variation_settings";

        /* renamed from: d  reason: collision with root package name */
        public static final String f1027d = "font_weight";
        public static final String e = "font_italic";
        public static final String f = "result_code";
        public static final int g = 0;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
    }

    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: c  reason: collision with root package name */
        public static final int f1028c = 0;

        /* renamed from: d  reason: collision with root package name */
        public static final int f1029d = 1;
        public static final int e = 2;

        /* renamed from: a  reason: collision with root package name */
        private final int f1030a;

        /* renamed from: b  reason: collision with root package name */
        private final h[] f1031b;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public g(int i, @Nullable h[] hVarArr) {
            this.f1030a = i;
            this.f1031b = hVarArr;
        }

        public h[] a() {
            return this.f1031b;
        }

        public int b() {
            return this.f1030a;
        }
    }

    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f1032a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1033b;

        /* renamed from: c  reason: collision with root package name */
        private final int f1034c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f1035d;
        private final int e;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public h(@NonNull Uri uri, @IntRange(from = 0) int i, @IntRange(from = 1, to = 1000) int i2, boolean z, int i3) {
            this.f1032a = (Uri) androidx.core.i.i.a(uri);
            this.f1033b = i;
            this.f1034c = i2;
            this.f1035d = z;
            this.e = i3;
        }

        public int a() {
            return this.e;
        }

        @IntRange(from = 0)
        public int b() {
            return this.f1033b;
        }

        @NonNull
        public Uri c() {
            return this.f1032a;
        }

        @IntRange(from = 1, to = DownloadService.D0)
        public int d() {
            return this.f1034c;
        }

        public boolean e() {
            return this.f1035d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        final Typeface f1036a;

        /* renamed from: b  reason: collision with root package name */
        final int f1037b;

        i(@Nullable Typeface typeface, int i) {
            this.f1036a = typeface;
            this.f1037b = i;
        }
    }

    private FontsContractCompat() {
    }

    @NonNull
    static i a(Context context, androidx.core.provider.a aVar, int i2) {
        try {
            g a2 = a(context, (CancellationSignal) null, aVar);
            int i3 = -3;
            if (a2.b() == 0) {
                Typeface a3 = j.a(context, null, a2.a(), i2);
                if (a3 != null) {
                    i3 = 0;
                }
                return new i(a3, i3);
            }
            if (a2.b() == 1) {
                i3 = -2;
            }
            return new i(null, i3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new i(null, -1);
        }
    }

    private static void b(@NonNull Context context, @NonNull androidx.core.provider.a aVar, @NonNull FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        handler.post(new d(context, aVar, new Handler(), fontRequestCallback));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void a() {
        f1012d.b();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface a(Context context, androidx.core.provider.a aVar, @Nullable f.a aVar2, @Nullable Handler handler, boolean z, int i2, int i3) {
        String str = aVar.c() + "-" + i3;
        Typeface b2 = f1012d.b((b.b.g<String, Typeface>) str);
        if (b2 != null) {
            if (aVar2 != null) {
                aVar2.a(b2);
            }
            return b2;
        } else if (!z || i2 != -1) {
            a aVar3 = new a(context, aVar, i3, str);
            if (z) {
                try {
                    return ((i) f.a(aVar3, i2)).f1036a;
                } catch (InterruptedException unused) {
                    return null;
                }
            } else {
                b bVar = aVar2 == null ? null : new b(aVar2, handler);
                synchronized (g) {
                    ArrayList<b.d<i>> arrayList = h.get(str);
                    if (arrayList != null) {
                        if (bVar != null) {
                            arrayList.add(bVar);
                        }
                        return null;
                    }
                    if (bVar != null) {
                        ArrayList<b.d<i>> arrayList2 = new ArrayList<>();
                        arrayList2.add(bVar);
                        h.put(str, arrayList2);
                    }
                    f.a(aVar3, new c(str));
                    return null;
                }
            }
        } else {
            i a2 = a(context, aVar, i3);
            if (aVar2 != null) {
                int i4 = a2.f1037b;
                if (i4 == 0) {
                    aVar2.a(a2.f1036a, handler);
                } else {
                    aVar2.a(i4, handler);
                }
            }
            return a2.f1036a;
        }
    }

    public static void a(@NonNull Context context, @NonNull androidx.core.provider.a aVar, @NonNull FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        b(context.getApplicationContext(), aVar, fontRequestCallback, handler);
    }

    @Nullable
    public static Typeface a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull h[] hVarArr) {
        return j.a(context, cancellationSignal, hVarArr, 0);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Map<Uri, ByteBuffer> a(Context context, h[] hVarArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (h hVar : hVarArr) {
            if (hVar.a() == 0) {
                Uri c2 = hVar.c();
                if (!hashMap.containsKey(c2)) {
                    hashMap.put(c2, q.a(context, cancellationSignal, c2));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    @NonNull
    public static g a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull androidx.core.provider.a aVar) throws PackageManager.NameNotFoundException {
        ProviderInfo a2 = a(context.getPackageManager(), aVar, context.getResources());
        if (a2 == null) {
            return new g(1, null);
        }
        return new g(0, a(context, aVar, a2.authority, cancellationSignal));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    public static ProviderInfo a(@NonNull PackageManager packageManager, @NonNull androidx.core.provider.a aVar, @Nullable Resources resources) throws PackageManager.NameNotFoundException {
        String d2 = aVar.d();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(d2, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + d2);
        } else if (resolveContentProvider.packageName.equals(aVar.e())) {
            List<byte[]> a2 = a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(a2, i);
            List<List<byte[]>> a3 = a(aVar, resources);
            for (int i2 = 0; i2 < a3.size(); i2++) {
                ArrayList arrayList = new ArrayList(a3.get(i2));
                Collections.sort(arrayList, i);
                if (a(a2, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        } else {
            throw new PackageManager.NameNotFoundException("Found content provider " + d2 + ", but package was not " + aVar.e());
        }
    }

    private static List<List<byte[]>> a(androidx.core.provider.a aVar, Resources resources) {
        if (aVar.a() != null) {
            return aVar.a();
        }
        return FontResourcesParserCompat.a(resources, aVar.b());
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

    @NonNull
    @VisibleForTesting
    static h[] a(Context context, androidx.core.provider.a aVar, String str, CancellationSignal cancellationSignal) {
        Uri uri;
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme(FirebaseAnalytics.b.N).authority(str).build();
        Uri build2 = new Uri.Builder().scheme(FirebaseAnalytics.b.N).authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            if (Build.VERSION.SDK_INT > 16) {
                cursor = context.getContentResolver().query(build, new String[]{FileDownloadModel.C0, f.f1024a, f.f1025b, f.f1026c, f.f1027d, f.e, f.f}, "query = ?", new String[]{aVar.f()}, null, cancellationSignal);
            } else {
                cursor = context.getContentResolver().query(build, new String[]{FileDownloadModel.C0, f.f1024a, f.f1025b, f.f1026c, f.f1027d, f.e, f.f}, "query = ?", new String[]{aVar.f()}, null);
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(f.f);
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex(FileDownloadModel.C0);
                int columnIndex3 = cursor.getColumnIndex(f.f1024a);
                int columnIndex4 = cursor.getColumnIndex(f.f1025b);
                int columnIndex5 = cursor.getColumnIndex(f.f1027d);
                int columnIndex6 = cursor.getColumnIndex(f.e);
                while (cursor.moveToNext()) {
                    int i2 = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    int i3 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        uri = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                    } else {
                        uri = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    }
                    arrayList2.add(new h(uri, i3, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i2));
                }
                arrayList = arrayList2;
            }
            return (h[]) arrayList.toArray(new h[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
