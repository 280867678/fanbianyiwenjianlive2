package p006b.p028g.p035i;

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
import androidx.core.content.p005d.C0458c;
import androidx.core.content.p005d.C0466f;
import com.umeng.analytics.pro.C6458aq;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import p006b.p020d.C0914e;
import p006b.p020d.C0921g;
import p006b.p028g.p029d.C1004d;
import p006b.p028g.p029d.C1014k;
import p006b.p028g.p035i.C1034c;
import p006b.p028g.p037k.C1063h;

/* renamed from: b.g.i.b */
/* loaded from: classes.dex */
public class C1026b {

    /* renamed from: a */
    static final C0914e<String, Typeface> f5545a = new C0914e<>(16);

    /* renamed from: b */
    private static final C1034c f5546b = new C1034c("fonts", 10, 10000);

    /* renamed from: c */
    static final Object f5547c = new Object();

    /* renamed from: d */
    static final C0921g<String, ArrayList<C1034c.AbstractC1039d<C1033g>>> f5548d = new C0921g<>();

    /* renamed from: e */
    private static final Comparator<byte[]> f5549e = new C1030d();

    /* renamed from: b.g.i.b$a */
    /* loaded from: classes.dex */
    public class CallableC1027a implements Callable<C1033g> {

        /* renamed from: a */
        final /* synthetic */ Context f5550a;

        /* renamed from: b */
        final /* synthetic */ C1025a f5551b;

        /* renamed from: c */
        final /* synthetic */ int f5552c;

        /* renamed from: d */
        final /* synthetic */ String f5553d;

        CallableC1027a(Context context, C1025a c1025a, int i, String str) {
            this.f5550a = context;
            this.f5551b = c1025a;
            this.f5552c = i;
            this.f5553d = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public C1033g call() {
            C1033g m5879f = C1026b.m5879f(this.f5550a, this.f5551b, this.f5552c);
            Typeface typeface = m5879f.f5564a;
            if (typeface != null) {
                C1026b.f5545a.mo5306d(this.f5553d, typeface);
            }
            return m5879f;
        }
    }

    /* renamed from: b.g.i.b$b */
    /* loaded from: classes.dex */
    public class C1028b implements C1034c.AbstractC1039d<C1033g> {

        /* renamed from: a */
        final /* synthetic */ C0466f.AbstractC0467a f5554a;

        /* renamed from: b */
        final /* synthetic */ Handler f5555b;

        C1028b(C0466f.AbstractC0467a abstractC0467a, Handler handler) {
            this.f5554a = abstractC0467a;
            this.f5555b = handler;
        }

        @Override // p006b.p028g.p035i.C1034c.AbstractC1039d
        /* renamed from: b */
        public void mo5850a(C1033g c1033g) {
            int i;
            C0466f.AbstractC0467a abstractC0467a;
            if (c1033g == null) {
                abstractC0467a = this.f5554a;
                i = 1;
            } else {
                i = c1033g.f5565b;
                if (i == 0) {
                    this.f5554a.mo2697b(c1033g.f5564a, this.f5555b);
                    return;
                }
                abstractC0467a = this.f5554a;
            }
            abstractC0467a.mo2696a(i, this.f5555b);
        }
    }

    /* renamed from: b.g.i.b$c */
    /* loaded from: classes.dex */
    public class C1029c implements C1034c.AbstractC1039d<C1033g> {

        /* renamed from: a */
        final /* synthetic */ String f5556a;

        C1029c(String str) {
            this.f5556a = str;
        }

        @Override // p006b.p028g.p035i.C1034c.AbstractC1039d
        /* renamed from: b */
        public void mo5850a(C1033g c1033g) {
            synchronized (C1026b.f5547c) {
                C0921g<String, ArrayList<C1034c.AbstractC1039d<C1033g>>> c0921g = C1026b.f5548d;
                ArrayList<C1034c.AbstractC1039d<C1033g>> arrayList = c0921g.get(this.f5556a);
                if (arrayList == null) {
                    return;
                }
                c0921g.remove(this.f5556a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).mo5850a(c1033g);
                }
            }
        }
    }

    /* renamed from: b.g.i.b$d */
    /* loaded from: classes.dex */
    class C1030d implements Comparator<byte[]> {
        C1030d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(byte[] bArr, byte[] bArr2) {
            int i;
            int i2;
            if (bArr.length == bArr2.length) {
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    if (bArr[i3] != bArr2[i3]) {
                        i = bArr[i3];
                        i2 = bArr2[i3];
                    }
                }
                return 0;
            }
            i = bArr.length;
            i2 = bArr2.length;
            return i - i2;
        }
    }

    /* renamed from: b.g.i.b$e */
    /* loaded from: classes.dex */
    public static class C1031e {

        /* renamed from: a */
        private final int f5557a;

        /* renamed from: b */
        private final C1032f[] f5558b;

        public C1031e(int i, C1032f[] c1032fArr) {
            this.f5557a = i;
            this.f5558b = c1032fArr;
        }

        /* renamed from: a */
        public C1032f[] mo5855a() {
            return this.f5558b;
        }

        /* renamed from: b */
        public int mo5856b() {
            return this.f5557a;
        }
    }

    /* renamed from: b.g.i.b$f */
    /* loaded from: classes.dex */
    public static class C1032f {

        /* renamed from: a */
        private final Uri f5559a;

        /* renamed from: b */
        private final int f5560b;

        /* renamed from: c */
        private final int f5561c;

        /* renamed from: d */
        private final boolean f5562d;

        /* renamed from: e */
        private final int f5563e;

        public C1032f(Uri uri, int i, int i2, boolean z, int i3) {
            this.f5559a = (Uri) C1063h.m5965c(uri);
            this.f5560b = i;
            this.f5561c = i2;
            this.f5562d = z;
            this.f5563e = i3;
        }

        /* renamed from: a */
        public int mo5857a() {
            return this.f5563e;
        }

        /* renamed from: b */
        public int mo5858b() {
            return this.f5560b;
        }

        /* renamed from: c */
        public Uri mo5859c() {
            return this.f5559a;
        }

        /* renamed from: d */
        public int mo5860d() {
            return this.f5561c;
        }

        /* renamed from: e */
        public boolean mo5861e() {
            return this.f5562d;
        }
    }

    /* renamed from: b.g.i.b$g */
    /* loaded from: classes.dex */
    public static final class C1033g {

        /* renamed from: a */
        final Typeface f5564a;

        /* renamed from: b */
        final int f5565b;

        C1033g(Typeface typeface, int i) {
            this.f5564a = typeface;
            this.f5565b = i;
        }
    }

    /* renamed from: a */
    private static List<byte[]> m5874a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* renamed from: b */
    private static boolean m5875b(List<byte[]> list, List<byte[]> list2) {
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

    /* renamed from: c */
    public static C1031e m5876c(Context context, CancellationSignal cancellationSignal, C1025a c1025a) {
        ProviderInfo m5881h = m5881h(context.getPackageManager(), c1025a, context.getResources());
        return m5881h == null ? new C1031e(1, null) : new C1031e(0, m5878e(context, c1025a, m5881h.authority, cancellationSignal));
    }

    /* renamed from: d */
    private static List<List<byte[]>> m5877d(C1025a c1025a, Resources resources) {
        return c1025a.mo5841a() != null ? c1025a.mo5841a() : C0458c.m2497c(resources, c1025a.mo5842b());
    }

    /* renamed from: e */
    static C1032f[] m5878e(Context context, C1025a c1025a, String str, CancellationSignal cancellationSignal) {
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            cursor = Build.VERSION.SDK_INT > 16 ? context.getContentResolver().query(build, new String[]{C6458aq.f24123d, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c1025a.mo5846f()}, null, cancellationSignal) : context.getContentResolver().query(build, new String[]{C6458aq.f24123d, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c1025a.mo5846f()}, null);
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex(C6458aq.f24123d);
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    arrayList2.add(new C1032f(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (C1032f[]) arrayList.toArray(new C1032f[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: f */
    static C1033g m5879f(Context context, C1025a c1025a, int i) {
        try {
            C1031e m5876c = m5876c(context, null, c1025a);
            int i2 = -3;
            if (m5876c.mo5856b() != 0) {
                if (m5876c.mo5856b() == 1) {
                    i2 = -2;
                }
                return new C1033g(null, i2);
            }
            Typeface m5783b = C1004d.m5783b(context, null, m5876c.mo5855a(), i);
            if (m5783b != null) {
                i2 = 0;
            }
            return new C1033g(m5783b, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C1033g(null, -1);
        }
    }

    /* renamed from: g */
    public static Typeface m5880g(Context context, C1025a c1025a, C0466f.AbstractC0467a abstractC0467a, Handler handler, boolean z, int i, int i2) {
        String str = c1025a.mo5843c() + "-" + i2;
        Typeface mo5305c = f5545a.mo5305c(str);
        if (mo5305c != null) {
            if (abstractC0467a != null) {
                abstractC0467a.mo1814d(mo5305c);
            }
            return mo5305c;
        } else if (z && i == -1) {
            C1033g m5879f = m5879f(context, c1025a, i2);
            if (abstractC0467a != null) {
                int i3 = m5879f.f5565b;
                if (i3 == 0) {
                    abstractC0467a.mo2697b(m5879f.f5564a, handler);
                } else {
                    abstractC0467a.mo2696a(i3, handler);
                }
            }
            return m5879f.f5564a;
        } else {
            CallableC1027a callableC1027a = new CallableC1027a(context, c1025a, i2, str);
            if (z) {
                try {
                    return ((C1033g) f5546b.mo5865e(callableC1027a, i)).f5564a;
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            C1028b c1028b = abstractC0467a == null ? null : new C1028b(abstractC0467a, handler);
            synchronized (f5547c) {
                C0921g<String, ArrayList<C1034c.AbstractC1039d<C1033g>>> c0921g = f5548d;
                ArrayList<C1034c.AbstractC1039d<C1033g>> arrayList = c0921g.get(str);
                if (arrayList != null) {
                    if (c1028b != null) {
                        arrayList.add(c1028b);
                    }
                    return null;
                }
                if (c1028b != null) {
                    ArrayList<C1034c.AbstractC1039d<C1033g>> arrayList2 = new ArrayList<>();
                    arrayList2.add(c1028b);
                    c0921g.put(str, arrayList2);
                }
                f5546b.mo5864d(callableC1027a, new C1029c(str));
                return null;
            }
        }
    }

    /* renamed from: h */
    public static ProviderInfo m5881h(PackageManager packageManager, C1025a c1025a, Resources resources) {
        String mo5844d = c1025a.mo5844d();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(mo5844d, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + mo5844d);
        } else if (!resolveContentProvider.packageName.equals(c1025a.mo5845e())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + mo5844d + ", but package was not " + c1025a.mo5845e());
        } else {
            List<byte[]> m5874a = m5874a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(m5874a, f5549e);
            List<List<byte[]>> m5877d = m5877d(c1025a, resources);
            for (int i = 0; i < m5877d.size(); i++) {
                ArrayList arrayList = new ArrayList(m5877d.get(i));
                Collections.sort(arrayList, f5549e);
                if (m5875b(m5874a, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        }
    }

    /* renamed from: i */
    public static Map<Uri, ByteBuffer> m5882i(Context context, C1032f[] c1032fArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (C1032f c1032f : c1032fArr) {
            if (c1032f.mo5857a() == 0) {
                Uri mo5859c = c1032f.mo5859c();
                if (!hashMap.containsKey(mo5859c)) {
                    hashMap.put(mo5859c, C1014k.m5851f(context, cancellationSignal, mo5859c));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }
}
