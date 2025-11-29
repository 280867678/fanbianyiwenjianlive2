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
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.p029h.Preconditions;
import androidx.core.provider.SelfDestructiveThread;
import androidx.p013b.LruCache;
import androidx.p013b.SimpleArrayMap;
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

    /* renamed from: a */
    public static final String f3558a = "font_results";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: b */
    static final int f3559b = -1;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: c */
    static final int f3560c = -2;

    /* renamed from: g */
    private static final int f3564g = 10000;

    /* renamed from: d */
    static final LruCache<String, Typeface> f3561d = new LruCache<>(16);

    /* renamed from: h */
    private static final SelfDestructiveThread f3565h = new SelfDestructiveThread("fonts", 10, 10000);

    /* renamed from: e */
    static final Object f3562e = new Object();
    @GuardedBy("sLock")

    /* renamed from: f */
    static final SimpleArrayMap<String, ArrayList<SelfDestructiveThread.AbstractC0443a<C0438d>>> f3563f = new SimpleArrayMap<>();

    /* renamed from: i */
    private static final Comparator<byte[]> f3566i = new Comparator<byte[]>() { // from class: androidx.core.provider.FontsContractCompat.5
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            if (bArr.length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            for (int i = 0; i < bArr.length; i++) {
                if (bArr[i] != bArr2[i]) {
                    return bArr[i] - bArr2[i];
                }
            }
            return 0;
        }
    };

    /* loaded from: classes.dex */
    public static class FontRequestCallback {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: a */
        public static final int f3589a = 0;

        /* renamed from: b */
        public static final int f3590b = -1;

        /* renamed from: c */
        public static final int f3591c = -2;

        /* renamed from: d */
        public static final int f3592d = -3;

        /* renamed from: e */
        public static final int f3593e = -4;

        /* renamed from: f */
        public static final int f3594f = 1;

        /* renamed from: g */
        public static final int f3595g = 2;

        /* renamed from: h */
        public static final int f3596h = 3;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* loaded from: classes.dex */
        public @interface FontRequestFailReason {
        }

        /* renamed from: a */
        public void m35466a(int i) {
        }

        /* renamed from: a */
        public void m35465a(Typeface typeface) {
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$a */
    /* loaded from: classes.dex */
    public static final class C0435a implements BaseColumns {

        /* renamed from: a */
        public static final String f3597a = "file_id";

        /* renamed from: b */
        public static final String f3598b = "font_ttc_index";

        /* renamed from: c */
        public static final String f3599c = "font_variation_settings";

        /* renamed from: d */
        public static final String f3600d = "font_weight";

        /* renamed from: e */
        public static final String f3601e = "font_italic";

        /* renamed from: f */
        public static final String f3602f = "result_code";

        /* renamed from: g */
        public static final int f3603g = 0;

        /* renamed from: h */
        public static final int f3604h = 1;

        /* renamed from: i */
        public static final int f3605i = 2;

        /* renamed from: j */
        public static final int f3606j = 3;
    }

    private FontsContractCompat() {
    }

    @NonNull
    /* renamed from: a */
    static C0438d m35480a(Context context, FontRequest aVar, int i) {
        try {
            C0436b a = m35482a(context, (CancellationSignal) null, aVar);
            int i2 = -3;
            if (a.m35464a() == 0) {
                Typeface a2 = TypefaceCompat.m35634a(context, null, a.m35463b(), i);
                if (a2 != null) {
                    i2 = 0;
                }
                return new C0438d(a2, i2);
            }
            if (a.m35464a() == 1) {
                i2 = -2;
            }
            return new C0438d(null, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0438d(null, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.provider.FontsContractCompat$d */
    /* loaded from: classes.dex */
    public static final class C0438d {

        /* renamed from: a */
        final Typeface f3617a;

        /* renamed from: b */
        final int f3618b;

        C0438d(@Nullable Typeface typeface, int i) {
            this.f3617a = typeface;
            this.f3618b = i;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static void m35483a() {
        f3561d.m37321a();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m35479a(final Context context, final FontRequest aVar, @Nullable final ResourcesCompat.AbstractC0404a aVar2, @Nullable final Handler handler, boolean z, int i, final int i2) {
        final String str = aVar.m35452f() + "-" + i2;
        Typeface a = f3561d.m37319a((LruCache<String, Typeface>) str);
        if (a != null) {
            if (aVar2 != null) {
                aVar2.mo14959a(a);
            }
            return a;
        } else if (!z || i != -1) {
            Callable<C0438d> callable = new Callable<C0438d>() { // from class: androidx.core.provider.FontsContractCompat.1
                /* renamed from: a */
                public C0438d call() throws Exception {
                    C0438d a2 = FontsContractCompat.m35480a(context, aVar, i2);
                    if (a2.f3617a != null) {
                        FontsContractCompat.f3561d.m37318a(str, a2.f3617a);
                    }
                    return a2;
                }
            };
            if (z) {
                try {
                    return ((C0438d) f3565h.m35449a(callable, i)).f3617a;
                } catch (InterruptedException unused) {
                    return null;
                }
            } else {
                SelfDestructiveThread.AbstractC0443a<C0438d> aVar3 = aVar2 == null ? null : new SelfDestructiveThread.AbstractC0443a<C0438d>() { // from class: androidx.core.provider.FontsContractCompat.2
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo35444a(C0438d dVar) {
                        if (dVar == null) {
                            ResourcesCompat.AbstractC0404a.this.m35805a(1, handler);
                        } else if (dVar.f3618b == 0) {
                            ResourcesCompat.AbstractC0404a.this.m35804a(dVar.f3617a, handler);
                        } else {
                            ResourcesCompat.AbstractC0404a.this.m35805a(dVar.f3618b, handler);
                        }
                    }
                };
                synchronized (f3562e) {
                    ArrayList<SelfDestructiveThread.AbstractC0443a<C0438d>> arrayList = f3563f.get(str);
                    if (arrayList != null) {
                        if (aVar3 != null) {
                            arrayList.add(aVar3);
                        }
                        return null;
                    }
                    if (aVar3 != null) {
                        ArrayList<SelfDestructiveThread.AbstractC0443a<C0438d>> arrayList2 = new ArrayList<>();
                        arrayList2.add(aVar3);
                        f3563f.put(str, arrayList2);
                    }
                    f3565h.m35448a(callable, new SelfDestructiveThread.AbstractC0443a<C0438d>() { // from class: androidx.core.provider.FontsContractCompat.3
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo35444a(C0438d dVar) {
                            synchronized (FontsContractCompat.f3562e) {
                                ArrayList<SelfDestructiveThread.AbstractC0443a<C0438d>> arrayList3 = FontsContractCompat.f3563f.get(str);
                                if (arrayList3 != null) {
                                    FontsContractCompat.f3563f.remove(str);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        arrayList3.get(i3).mo35444a(dVar);
                                    }
                                }
                            }
                        }
                    });
                    return null;
                }
            }
        } else {
            C0438d a2 = m35480a(context, aVar, i2);
            if (aVar2 != null) {
                if (a2.f3618b == 0) {
                    aVar2.m35804a(a2.f3617a, handler);
                } else {
                    aVar2.m35805a(a2.f3618b, handler);
                }
            }
            return a2.f3617a;
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$c */
    /* loaded from: classes.dex */
    public static class C0437c {

        /* renamed from: a */
        private final Uri f3612a;

        /* renamed from: b */
        private final int f3613b;

        /* renamed from: c */
        private final int f3614c;

        /* renamed from: d */
        private final boolean f3615d;

        /* renamed from: e */
        private final int f3616e;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0437c(@NonNull Uri uri, @IntRange(from = 0) int i, @IntRange(from = 1, m38905to = 1000) int i2, boolean z, int i3) {
            this.f3612a = (Uri) Preconditions.m35564a(uri);
            this.f3613b = i;
            this.f3614c = i2;
            this.f3615d = z;
            this.f3616e = i3;
        }

        @NonNull
        /* renamed from: a */
        public Uri m35462a() {
            return this.f3612a;
        }

        @IntRange(from = 0)
        /* renamed from: b */
        public int m35461b() {
            return this.f3613b;
        }

        @IntRange(from = 1, m38905to = DownloadService.f15593e)
        /* renamed from: c */
        public int m35460c() {
            return this.f3614c;
        }

        /* renamed from: d */
        public boolean m35459d() {
            return this.f3615d;
        }

        /* renamed from: e */
        public int m35458e() {
            return this.f3616e;
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$b */
    /* loaded from: classes.dex */
    public static class C0436b {

        /* renamed from: a */
        public static final int f3607a = 0;

        /* renamed from: b */
        public static final int f3608b = 1;

        /* renamed from: c */
        public static final int f3609c = 2;

        /* renamed from: d */
        private final int f3610d;

        /* renamed from: e */
        private final C0437c[] f3611e;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0436b(int i, @Nullable C0437c[] cVarArr) {
            this.f3610d = i;
            this.f3611e = cVarArr;
        }

        /* renamed from: a */
        public int m35464a() {
            return this.f3610d;
        }

        /* renamed from: b */
        public C0437c[] m35463b() {
            return this.f3611e;
        }
    }

    /* renamed from: a */
    public static void m35478a(@NonNull Context context, @NonNull FontRequest aVar, @NonNull FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        m35471b(context.getApplicationContext(), aVar, fontRequestCallback, handler);
    }

    /* renamed from: b */
    private static void m35471b(@NonNull final Context context, @NonNull final FontRequest aVar, @NonNull final FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        final Handler handler2 = new Handler();
        handler.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C0436b a = FontsContractCompat.m35482a(context, (CancellationSignal) null, aVar);
                    if (a.m35464a() != 0) {
                        switch (a.m35464a()) {
                            case 1:
                                handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        fontRequestCallback.m35466a(-2);
                                    }
                                });
                                return;
                            case 2:
                                handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        fontRequestCallback.m35466a(-3);
                                    }
                                });
                                return;
                            default:
                                handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.4
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        fontRequestCallback.m35466a(-3);
                                    }
                                });
                                return;
                        }
                    } else {
                        C0437c[] b = a.m35463b();
                        if (b == null || b.length == 0) {
                            handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.5
                                @Override // java.lang.Runnable
                                public void run() {
                                    fontRequestCallback.m35466a(1);
                                }
                            });
                            return;
                        }
                        for (C0437c cVar : b) {
                            if (cVar.m35458e() != 0) {
                                final int e = cVar.m35458e();
                                if (e < 0) {
                                    handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.6
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            fontRequestCallback.m35466a(-3);
                                        }
                                    });
                                    return;
                                } else {
                                    handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.7
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            fontRequestCallback.m35466a(e);
                                        }
                                    });
                                    return;
                                }
                            }
                        }
                        final Typeface a2 = FontsContractCompat.m35481a(context, (CancellationSignal) null, b);
                        if (a2 == null) {
                            handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    fontRequestCallback.m35466a(-3);
                                }
                            });
                        } else {
                            handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.9
                                @Override // java.lang.Runnable
                                public void run() {
                                    fontRequestCallback.m35465a(a2);
                                }
                            });
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            fontRequestCallback.m35466a(-1);
                        }
                    });
                }
            }
        });
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m35481a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull C0437c[] cVarArr) {
        return TypefaceCompat.m35634a(context, cancellationSignal, cVarArr, 0);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Map<Uri, ByteBuffer> m35476a(Context context, C0437c[] cVarArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (C0437c cVar : cVarArr) {
            if (cVar.m35458e() == 0) {
                Uri a = cVar.m35462a();
                if (!hashMap.containsKey(a)) {
                    hashMap.put(a, TypefaceCompatUtil.m35588a(context, cancellationSignal, a));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    @NonNull
    /* renamed from: a */
    public static C0436b m35482a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontRequest aVar) throws PackageManager.NameNotFoundException {
        ProviderInfo a = m35475a(context.getPackageManager(), aVar, context.getResources());
        if (a == null) {
            return new C0436b(1, null);
        }
        return new C0436b(0, m35477a(context, aVar, a.authority, cancellationSignal));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    /* renamed from: a */
    public static ProviderInfo m35475a(@NonNull PackageManager packageManager, @NonNull FontRequest aVar, @Nullable Resources resources) throws PackageManager.NameNotFoundException {
        String a = aVar.m35457a();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(a, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + a);
        } else if (resolveContentProvider.packageName.equals(aVar.m35456b())) {
            List<byte[]> a2 = m35472a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(a2, f3566i);
            List<List<byte[]>> a3 = m35474a(aVar, resources);
            for (int i = 0; i < a3.size(); i++) {
                ArrayList arrayList = new ArrayList(a3.get(i));
                Collections.sort(arrayList, f3566i);
                if (m35473a(a2, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        } else {
            throw new PackageManager.NameNotFoundException("Found content provider " + a + ", but package was not " + aVar.m35456b());
        }
    }

    /* renamed from: a */
    private static List<List<byte[]>> m35474a(FontRequest aVar, Resources resources) {
        if (aVar.m35454d() != null) {
            return aVar.m35454d();
        }
        return FontResourcesParserCompat.m35866a(resources, aVar.m35453e());
    }

    /* renamed from: a */
    private static boolean m35473a(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static List<byte[]> m35472a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    static C0437c[] m35477a(Context context, FontRequest aVar, String str, CancellationSignal cancellationSignal) {
        Uri uri;
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme(FirebaseAnalytics.C4012b.f22900N).authority(str).build();
        Uri build2 = new Uri.Builder().scheme(FirebaseAnalytics.C4012b.f22900N).authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            if (Build.VERSION.SDK_INT > 16) {
                cursor = context.getContentResolver().query(build, new String[]{FileDownloadModel.f25357c, C0435a.f3597a, C0435a.f3598b, C0435a.f3599c, C0435a.f3600d, C0435a.f3601e, C0435a.f3602f}, "query = ?", new String[]{aVar.m35455c()}, null, cancellationSignal);
            } else {
                cursor = context.getContentResolver().query(build, new String[]{FileDownloadModel.f25357c, C0435a.f3597a, C0435a.f3598b, C0435a.f3599c, C0435a.f3600d, C0435a.f3601e, C0435a.f3602f}, "query = ?", new String[]{aVar.m35455c()}, null);
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(C0435a.f3602f);
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex(FileDownloadModel.f25357c);
                int columnIndex3 = cursor.getColumnIndex(C0435a.f3597a);
                int columnIndex4 = cursor.getColumnIndex(C0435a.f3598b);
                int columnIndex5 = cursor.getColumnIndex(C0435a.f3600d);
                int columnIndex6 = cursor.getColumnIndex(C0435a.f3601e);
                while (cursor.moveToNext()) {
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    int i2 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        uri = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                    } else {
                        uri = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    }
                    arrayList2.add(new C0437c(uri, i2, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (C0437c[]) arrayList.toArray(new C0437c[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
