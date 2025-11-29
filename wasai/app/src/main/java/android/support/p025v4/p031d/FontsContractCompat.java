package android.support.p025v4.p031d;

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
import android.support.p025v4.content.p030a.FontResourcesParserCompat;
import android.support.p025v4.content.p030a.ResourcesCompat;
import android.support.p025v4.graphics.TypefaceCompat;
import android.support.p025v4.graphics.TypefaceCompatUtil;
import android.support.p025v4.p031d.SelfDestructiveThread;
import android.support.p025v4.p033f.LruCache;
import android.support.p025v4.p033f.Preconditions;
import android.support.p025v4.p033f.SimpleArrayMap;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: android.support.v4.d.b */
/* loaded from: classes.dex */
public class FontsContractCompat {

    /* renamed from: a */
    static final LruCache<String, Typeface> f1960a = new LruCache<>(16);

    /* renamed from: d */
    private static final SelfDestructiveThread f1963d = new SelfDestructiveThread("fonts", 10, 10000);

    /* renamed from: b */
    static final Object f1961b = new Object();

    /* renamed from: c */
    static final SimpleArrayMap<String, ArrayList<SelfDestructiveThread.AbstractC0341a<C0336c>>> f1962c = new SimpleArrayMap<>();

    /* renamed from: e */
    private static final Comparator<byte[]> f1964e = new Comparator<byte[]>() { // from class: android.support.v4.d.b.4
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

    /* renamed from: a */
    static C0336c m24374a(Context context, FontRequest aVar, int i) {
        try {
            C0334a a = m24375a(context, (CancellationSignal) null, aVar);
            int i2 = -3;
            if (a.m24362a() == 0) {
                Typeface a2 = TypefaceCompat.m24213a(context, null, a.m24361b(), i);
                if (a2 != null) {
                    i2 = 0;
                }
                return new C0336c(a2, i2);
            }
            if (a.m24362a() == 1) {
                i2 = -2;
            }
            return new C0336c(null, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0336c(null, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FontsContractCompat.java */
    /* renamed from: android.support.v4.d.b$c */
    /* loaded from: classes.dex */
    public static final class C0336c {

        /* renamed from: a */
        final Typeface f1979a;

        /* renamed from: b */
        final int f1980b;

        C0336c(Typeface typeface, int i) {
            this.f1979a = typeface;
            this.f1980b = i;
        }
    }

    /* renamed from: a */
    public static Typeface m24373a(final Context context, final FontRequest aVar, final ResourcesCompat.AbstractC0316a aVar2, final Handler handler, boolean z, int i, final int i2) {
        final String str = aVar.m24376f() + "-" + i2;
        Typeface a = f1960a.m24295a((LruCache<String, Typeface>) str);
        if (a != null) {
            if (aVar2 != null) {
                aVar2.mo21691a(a);
            }
            return a;
        } else if (!z || i != -1) {
            Callable<C0336c> callable = new Callable<C0336c>() { // from class: android.support.v4.d.b.1
                /* renamed from: a */
                public C0336c call() throws Exception {
                    C0336c a2 = FontsContractCompat.m24374a(context, aVar, i2);
                    if (a2.f1979a != null) {
                        FontsContractCompat.f1960a.m24294a(str, a2.f1979a);
                    }
                    return a2;
                }
            };
            if (z) {
                try {
                    return ((C0336c) f1963d.m24353a(callable, i)).f1979a;
                } catch (InterruptedException unused) {
                    return null;
                }
            } else {
                SelfDestructiveThread.AbstractC0341a<C0336c> aVar3 = aVar2 == null ? null : new SelfDestructiveThread.AbstractC0341a<C0336c>() { // from class: android.support.v4.d.b.2
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo24350a(C0336c cVar) {
                        if (cVar == null) {
                            ResourcesCompat.AbstractC0316a.this.m24418a(1, handler);
                        } else if (cVar.f1980b == 0) {
                            ResourcesCompat.AbstractC0316a.this.m24417a(cVar.f1979a, handler);
                        } else {
                            ResourcesCompat.AbstractC0316a.this.m24418a(cVar.f1980b, handler);
                        }
                    }
                };
                synchronized (f1961b) {
                    if (f1962c.containsKey(str)) {
                        if (aVar3 != null) {
                            f1962c.get(str).add(aVar3);
                        }
                        return null;
                    }
                    if (aVar3 != null) {
                        ArrayList<SelfDestructiveThread.AbstractC0341a<C0336c>> arrayList = new ArrayList<>();
                        arrayList.add(aVar3);
                        f1962c.put(str, arrayList);
                    }
                    f1963d.m24352a(callable, new SelfDestructiveThread.AbstractC0341a<C0336c>() { // from class: android.support.v4.d.b.3
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo24350a(C0336c cVar) {
                            synchronized (FontsContractCompat.f1961b) {
                                ArrayList<SelfDestructiveThread.AbstractC0341a<C0336c>> arrayList2 = FontsContractCompat.f1962c.get(str);
                                if (arrayList2 != null) {
                                    FontsContractCompat.f1962c.remove(str);
                                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                        arrayList2.get(i3).mo24350a(cVar);
                                    }
                                }
                            }
                        }
                    });
                    return null;
                }
            }
        } else {
            C0336c a2 = m24374a(context, aVar, i2);
            if (aVar2 != null) {
                if (a2.f1980b == 0) {
                    aVar2.m24417a(a2.f1979a, handler);
                } else {
                    aVar2.m24418a(a2.f1980b, handler);
                }
            }
            return a2.f1979a;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: android.support.v4.d.b$b */
    /* loaded from: classes.dex */
    public static class C0335b {

        /* renamed from: a */
        private final Uri f1974a;

        /* renamed from: b */
        private final int f1975b;

        /* renamed from: c */
        private final int f1976c;

        /* renamed from: d */
        private final boolean f1977d;

        /* renamed from: e */
        private final int f1978e;

        public C0335b(Uri uri, int i, int i2, boolean z, int i3) {
            this.f1974a = (Uri) Preconditions.m24265a(uri);
            this.f1975b = i;
            this.f1976c = i2;
            this.f1977d = z;
            this.f1978e = i3;
        }

        /* renamed from: a */
        public Uri m24360a() {
            return this.f1974a;
        }

        /* renamed from: b */
        public int m24359b() {
            return this.f1975b;
        }

        /* renamed from: c */
        public int m24358c() {
            return this.f1976c;
        }

        /* renamed from: d */
        public boolean m24357d() {
            return this.f1977d;
        }

        /* renamed from: e */
        public int m24356e() {
            return this.f1978e;
        }
    }

    /* compiled from: FontsContractCompat.java */
    /* renamed from: android.support.v4.d.b$a */
    /* loaded from: classes.dex */
    public static class C0334a {

        /* renamed from: a */
        private final int f1972a;

        /* renamed from: b */
        private final C0335b[] f1973b;

        public C0334a(int i, C0335b[] bVarArr) {
            this.f1972a = i;
            this.f1973b = bVarArr;
        }

        /* renamed from: a */
        public int m24362a() {
            return this.f1972a;
        }

        /* renamed from: b */
        public C0335b[] m24361b() {
            return this.f1973b;
        }
    }

    /* renamed from: a */
    public static Map<Uri, ByteBuffer> m24371a(Context context, C0335b[] bVarArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (C0335b bVar : bVarArr) {
            if (bVar.m24356e() == 0) {
                Uri a = bVar.m24360a();
                if (!hashMap.containsKey(a)) {
                    hashMap.put(a, TypefaceCompatUtil.m24136a(context, cancellationSignal, a));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: a */
    public static C0334a m24375a(Context context, CancellationSignal cancellationSignal, FontRequest aVar) throws PackageManager.NameNotFoundException {
        ProviderInfo a = m24370a(context.getPackageManager(), aVar, context.getResources());
        if (a == null) {
            return new C0334a(1, null);
        }
        return new C0334a(0, m24372a(context, aVar, a.authority, cancellationSignal));
    }

    /* renamed from: a */
    public static ProviderInfo m24370a(PackageManager packageManager, FontRequest aVar, Resources resources) throws PackageManager.NameNotFoundException {
        String a = aVar.m24381a();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(a, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + a);
        } else if (resolveContentProvider.packageName.equals(aVar.m24380b())) {
            List<byte[]> a2 = m24367a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(a2, f1964e);
            List<List<byte[]>> a3 = m24369a(aVar, resources);
            for (int i = 0; i < a3.size(); i++) {
                ArrayList arrayList = new ArrayList(a3.get(i));
                Collections.sort(arrayList, f1964e);
                if (m24368a(a2, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        } else {
            throw new PackageManager.NameNotFoundException("Found content provider " + a + ", but package was not " + aVar.m24380b());
        }
    }

    /* renamed from: a */
    private static List<List<byte[]>> m24369a(FontRequest aVar, Resources resources) {
        if (aVar.m24378d() != null) {
            return aVar.m24378d();
        }
        return FontResourcesParserCompat.m24448a(resources, aVar.m24377e());
    }

    /* renamed from: a */
    private static boolean m24368a(List<byte[]> list, List<byte[]> list2) {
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
    private static List<byte[]> m24367a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* renamed from: a */
    static C0335b[] m24372a(Context context, FontRequest aVar, String str, CancellationSignal cancellationSignal) {
        Uri uri;
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            if (Build.VERSION.SDK_INT > 16) {
                cursor = context.getContentResolver().query(build, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{aVar.m24379c()}, null, cancellationSignal);
            } else {
                cursor = context.getContentResolver().query(build, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{aVar.m24379c()}, null);
            }
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex("_id");
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    int i2 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                    if (columnIndex3 == -1) {
                        uri = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                    } else {
                        uri = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                    }
                    arrayList2.add(new C0335b(uri, i2, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : TIMGroupMemberRoleType.ROLE_TYPE_OWNER, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (C0335b[]) arrayList.toArray(new C0335b[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
