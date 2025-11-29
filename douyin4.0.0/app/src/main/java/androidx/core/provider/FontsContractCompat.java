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
import androidx.core.p032h.Preconditions;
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
    public static final String f4938a = "font_results";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: b */
    static final int f4939b = -1;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: c */
    static final int f4940c = -2;

    /* renamed from: g */
    private static final int f4944g = 10000;

    /* renamed from: d */
    static final LruCache<String, Typeface> f4941d = new LruCache<>(16);

    /* renamed from: h */
    private static final SelfDestructiveThread f4945h = new SelfDestructiveThread("fonts", 10, 10000);

    /* renamed from: e */
    static final Object f4942e = new Object();
    @GuardedBy("sLock")

    /* renamed from: f */
    static final SimpleArrayMap<String, ArrayList<SelfDestructiveThread.AbstractC0563a<C0558d>>> f4943f = new SimpleArrayMap<>();

    /* renamed from: i */
    private static final Comparator<byte[]> f4946i = new Comparator<byte[]>() { // from class: androidx.core.provider.FontsContractCompat.5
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
        public static final int f4969a = 0;

        /* renamed from: b */
        public static final int f4970b = -1;

        /* renamed from: c */
        public static final int f4971c = -2;

        /* renamed from: d */
        public static final int f4972d = -3;

        /* renamed from: e */
        public static final int f4973e = -4;

        /* renamed from: f */
        public static final int f4974f = 1;

        /* renamed from: g */
        public static final int f4975g = 2;

        /* renamed from: h */
        public static final int f4976h = 3;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* loaded from: classes.dex */
        public @interface FontRequestFailReason {
        }

        /* renamed from: a */
        public void m39234a(int i) {
        }

        /* renamed from: a */
        public void m39233a(Typeface typeface) {
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$a */
    /* loaded from: classes.dex */
    public static final class C0555a implements BaseColumns {

        /* renamed from: a */
        public static final String f4977a = "file_id";

        /* renamed from: b */
        public static final String f4978b = "font_ttc_index";

        /* renamed from: c */
        public static final String f4979c = "font_variation_settings";

        /* renamed from: d */
        public static final String f4980d = "font_weight";

        /* renamed from: e */
        public static final String f4981e = "font_italic";

        /* renamed from: f */
        public static final String f4982f = "result_code";

        /* renamed from: g */
        public static final int f4983g = 0;

        /* renamed from: h */
        public static final int f4984h = 1;

        /* renamed from: i */
        public static final int f4985i = 2;

        /* renamed from: j */
        public static final int f4986j = 3;
    }

    private FontsContractCompat() {
    }

    @NonNull
    /* renamed from: a */
    static C0558d m39248a(Context context, FontRequest aVar, int i) {
        try {
            C0556b a = m39250a(context, (CancellationSignal) null, aVar);
            int i2 = -3;
            if (a.m39232a() == 0) {
                Typeface a2 = TypefaceCompat.m39409a(context, null, a.m39231b(), i);
                if (a2 != null) {
                    i2 = 0;
                }
                return new C0558d(a2, i2);
            }
            if (a.m39232a() == 1) {
                i2 = -2;
            }
            return new C0558d(null, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0558d(null, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.provider.FontsContractCompat$d */
    /* loaded from: classes.dex */
    public static final class C0558d {

        /* renamed from: a */
        final Typeface f4997a;

        /* renamed from: b */
        final int f4998b;

        C0558d(@Nullable Typeface typeface, int i) {
            this.f4997a = typeface;
            this.f4998b = i;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static void m39251a() {
        f4941d.m42243a();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Typeface m39247a(final Context context, final FontRequest aVar, @Nullable final ResourcesCompat.AbstractC0520a aVar2, @Nullable final Handler handler, boolean z, int i, final int i2) {
        final String str = aVar.m39220f() + "-" + i2;
        Typeface a = f4941d.m42241a((LruCache<String, Typeface>) str);
        if (a != null) {
            if (aVar2 != null) {
                aVar2.mo17544a(a);
            }
            return a;
        } else if (!z || i != -1) {
            Callable<C0558d> callable = new Callable<C0558d>() { // from class: androidx.core.provider.FontsContractCompat.1
                /* renamed from: a */
                public C0558d call() throws Exception {
                    C0558d a2 = FontsContractCompat.m39248a(context, aVar, i2);
                    if (a2.f4997a != null) {
                        FontsContractCompat.f4941d.m42240a(str, a2.f4997a);
                    }
                    return a2;
                }
            };
            if (z) {
                try {
                    return ((C0558d) f4945h.m39217a(callable, i)).f4997a;
                } catch (InterruptedException unused) {
                    return null;
                }
            } else {
                SelfDestructiveThread.AbstractC0563a<C0558d> aVar3 = aVar2 == null ? null : new SelfDestructiveThread.AbstractC0563a<C0558d>() { // from class: androidx.core.provider.FontsContractCompat.2
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo39212a(C0558d dVar) {
                        if (dVar == null) {
                            ResourcesCompat.AbstractC0520a.this.m39598a(1, handler);
                        } else if (dVar.f4998b == 0) {
                            ResourcesCompat.AbstractC0520a.this.m39597a(dVar.f4997a, handler);
                        } else {
                            ResourcesCompat.AbstractC0520a.this.m39598a(dVar.f4998b, handler);
                        }
                    }
                };
                synchronized (f4942e) {
                    ArrayList<SelfDestructiveThread.AbstractC0563a<C0558d>> arrayList = f4943f.get(str);
                    if (arrayList != null) {
                        if (aVar3 != null) {
                            arrayList.add(aVar3);
                        }
                        return null;
                    }
                    if (aVar3 != null) {
                        ArrayList<SelfDestructiveThread.AbstractC0563a<C0558d>> arrayList2 = new ArrayList<>();
                        arrayList2.add(aVar3);
                        f4943f.put(str, arrayList2);
                    }
                    f4945h.m39216a(callable, new SelfDestructiveThread.AbstractC0563a<C0558d>() { // from class: androidx.core.provider.FontsContractCompat.3
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo39212a(C0558d dVar) {
                            synchronized (FontsContractCompat.f4942e) {
                                ArrayList<SelfDestructiveThread.AbstractC0563a<C0558d>> arrayList3 = FontsContractCompat.f4943f.get(str);
                                if (arrayList3 != null) {
                                    FontsContractCompat.f4943f.remove(str);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        arrayList3.get(i3).mo39212a(dVar);
                                    }
                                }
                            }
                        }
                    });
                    return null;
                }
            }
        } else {
            C0558d a2 = m39248a(context, aVar, i2);
            if (aVar2 != null) {
                if (a2.f4998b == 0) {
                    aVar2.m39597a(a2.f4997a, handler);
                } else {
                    aVar2.m39598a(a2.f4998b, handler);
                }
            }
            return a2.f4997a;
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$c */
    /* loaded from: classes.dex */
    public static class C0557c {

        /* renamed from: a */
        private final Uri f4992a;

        /* renamed from: b */
        private final int f4993b;

        /* renamed from: c */
        private final int f4994c;

        /* renamed from: d */
        private final boolean f4995d;

        /* renamed from: e */
        private final int f4996e;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0557c(@NonNull Uri uri, @IntRange(from = 0) int i, @IntRange(from = 1, m43838to = 1000) int i2, boolean z, int i3) {
            this.f4992a = (Uri) Preconditions.m39339a(uri);
            this.f4993b = i;
            this.f4994c = i2;
            this.f4995d = z;
            this.f4996e = i3;
        }

        @NonNull
        /* renamed from: a */
        public Uri m39230a() {
            return this.f4992a;
        }

        @IntRange(from = 0)
        /* renamed from: b */
        public int m39229b() {
            return this.f4993b;
        }

        @IntRange(from = 1, m43838to = DownloadService.f17619e)
        /* renamed from: c */
        public int m39228c() {
            return this.f4994c;
        }

        /* renamed from: d */
        public boolean m39227d() {
            return this.f4995d;
        }

        /* renamed from: e */
        public int m39226e() {
            return this.f4996e;
        }
    }

    /* renamed from: androidx.core.provider.FontsContractCompat$b */
    /* loaded from: classes.dex */
    public static class C0556b {

        /* renamed from: a */
        public static final int f4987a = 0;

        /* renamed from: b */
        public static final int f4988b = 1;

        /* renamed from: c */
        public static final int f4989c = 2;

        /* renamed from: d */
        private final int f4990d;

        /* renamed from: e */
        private final C0557c[] f4991e;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public C0556b(int i, @Nullable C0557c[] cVarArr) {
            this.f4990d = i;
            this.f4991e = cVarArr;
        }

        /* renamed from: a */
        public int m39232a() {
            return this.f4990d;
        }

        /* renamed from: b */
        public C0557c[] m39231b() {
            return this.f4991e;
        }
    }

    /* renamed from: a */
    public static void m39246a(@NonNull Context context, @NonNull FontRequest aVar, @NonNull FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        m39239b(context.getApplicationContext(), aVar, fontRequestCallback, handler);
    }

    /* renamed from: b */
    private static void m39239b(@NonNull final Context context, @NonNull final FontRequest aVar, @NonNull final FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        final Handler handler2 = new Handler();
        handler.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C0556b a = FontsContractCompat.m39250a(context, (CancellationSignal) null, aVar);
                    if (a.m39232a() != 0) {
                        switch (a.m39232a()) {
                            case 1:
                                handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        fontRequestCallback.m39234a(-2);
                                    }
                                });
                                return;
                            case 2:
                                handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        fontRequestCallback.m39234a(-3);
                                    }
                                });
                                return;
                            default:
                                handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.4
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        fontRequestCallback.m39234a(-3);
                                    }
                                });
                                return;
                        }
                    } else {
                        C0557c[] b = a.m39231b();
                        if (b == null || b.length == 0) {
                            handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.5
                                @Override // java.lang.Runnable
                                public void run() {
                                    fontRequestCallback.m39234a(1);
                                }
                            });
                            return;
                        }
                        for (C0557c cVar : b) {
                            if (cVar.m39226e() != 0) {
                                final int e = cVar.m39226e();
                                if (e < 0) {
                                    handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.6
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            fontRequestCallback.m39234a(-3);
                                        }
                                    });
                                    return;
                                } else {
                                    handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.7
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            fontRequestCallback.m39234a(e);
                                        }
                                    });
                                    return;
                                }
                            }
                        }
                        final Typeface a2 = FontsContractCompat.m39249a(context, (CancellationSignal) null, b);
                        if (a2 == null) {
                            handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    fontRequestCallback.m39234a(-3);
                                }
                            });
                        } else {
                            handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.9
                                @Override // java.lang.Runnable
                                public void run() {
                                    fontRequestCallback.m39233a(a2);
                                }
                            });
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    handler2.post(new Runnable() { // from class: androidx.core.provider.FontsContractCompat.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            fontRequestCallback.m39234a(-1);
                        }
                    });
                }
            }
        });
    }

    @Nullable
    /* renamed from: a */
    public static Typeface m39249a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull C0557c[] cVarArr) {
        return TypefaceCompat.m39409a(context, cancellationSignal, cVarArr, 0);
    }

    @RequiresApi(19)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static Map<Uri, ByteBuffer> m39244a(Context context, C0557c[] cVarArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (C0557c cVar : cVarArr) {
            if (cVar.m39226e() == 0) {
                Uri a = cVar.m39230a();
                if (!hashMap.containsKey(a)) {
                    hashMap.put(a, TypefaceCompatUtil.m39363a(context, cancellationSignal, a));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    @NonNull
    /* renamed from: a */
    public static C0556b m39250a(@NonNull Context context, @Nullable CancellationSignal cancellationSignal, @NonNull FontRequest aVar) throws PackageManager.NameNotFoundException {
        ProviderInfo a = m39243a(context.getPackageManager(), aVar, context.getResources());
        if (a == null) {
            return new C0556b(1, null);
        }
        return new C0556b(0, m39245a(context, aVar, a.authority, cancellationSignal));
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    /* renamed from: a */
    public static ProviderInfo m39243a(@NonNull PackageManager packageManager, @NonNull FontRequest aVar, @Nullable Resources resources) throws PackageManager.NameNotFoundException {
        String a = aVar.m39225a();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(a, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + a);
        } else if (resolveContentProvider.packageName.equals(aVar.m39224b())) {
            List<byte[]> a2 = m39240a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(a2, f4946i);
            List<List<byte[]>> a3 = m39242a(aVar, resources);
            for (int i = 0; i < a3.size(); i++) {
                ArrayList arrayList = new ArrayList(a3.get(i));
                Collections.sort(arrayList, f4946i);
                if (m39241a(a2, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        } else {
            throw new PackageManager.NameNotFoundException("Found content provider " + a + ", but package was not " + aVar.m39224b());
        }
    }

    /* renamed from: a */
    private static List<List<byte[]>> m39242a(FontRequest aVar, Resources resources) {
        if (aVar.m39222d() != null) {
            return aVar.m39222d();
        }
        return FontResourcesParserCompat.m39659a(resources, aVar.m39221e());
    }

    /* renamed from: a */
    private static boolean m39241a(List<byte[]> list, List<byte[]> list2) {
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
    private static List<byte[]> m39240a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    static C0557c[] m39245a(Context context, FontRequest aVar, String str, CancellationSignal cancellationSignal) {
        Uri uri;
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme(FirebaseAnalytics.C4375b.f24926N).authority(str).build();
        Uri build2 = new Uri.Builder().scheme(FirebaseAnalytics.C4375b.f24926N).authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            if (Build.VERSION.SDK_INT > 16) {
                cursor = context.getContentResolver().query(build, new String[]{FileDownloadModel.f27541c, C0555a.f4977a, C0555a.f4978b, C0555a.f4979c, C0555a.f4980d, C0555a.f4981e, C0555a.f4982f}, "query = ?", new String[]{aVar.m39223c()}, null, cancellationSignal);
            } else {
                cursor = context.getContentResolver().query(build, new String[]{FileDownloadModel.f27541c, C0555a.f4977a, C0555a.f4978b, C0555a.f4979c, C0555a.f4980d, C0555a.f4981e, C0555a.f4982f}, "query = ?", new String[]{aVar.m39223c()}, null);
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(C0555a.f4982f);
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex(FileDownloadModel.f27541c);
                int columnIndex3 = cursor.getColumnIndex(C0555a.f4977a);
                int columnIndex4 = cursor.getColumnIndex(C0555a.f4978b);
                int columnIndex5 = cursor.getColumnIndex(C0555a.f4980d);
                int columnIndex6 = cursor.getColumnIndex(C0555a.f4981e);
                while (cursor.moveToNext()) {
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    int i2 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        uri = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                    } else {
                        uri = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    }
                    arrayList2.add(new C0557c(uri, i2, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (C0557c[]) arrayList.toArray(new C0557c[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
