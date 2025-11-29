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
import androidx.core.content.p005d.C0469c;
import androidx.core.content.p005d.C0477f;
import com.umeng.analytics.pro.C6827aq;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import p006b.p020d.C0940e;
import p006b.p020d.C0947g;
import p006b.p028g.p029d.C1030d;
import p006b.p028g.p029d.C1040k;
import p006b.p028g.p035i.C1060c;
import p006b.p028g.p037k.C1089h;

/* renamed from: b.g.i.b */
/* loaded from: classes.dex */
public class C1052b {

    /* renamed from: a */
    static final C0940e<String, Typeface> f5536a = new C0940e<>(16);

    /* renamed from: b */
    private static final C1060c f5537b = new C1060c("fonts", 10, 10000);

    /* renamed from: c */
    static final Object f5538c = new Object();

    /* renamed from: d */
    static final C0947g<String, ArrayList<C1060c.AbstractC1065d<C1059g>>> f5539d = new C0947g<>();

    /* renamed from: e */
    private static final Comparator<byte[]> f5540e = new C1056d();

    /* renamed from: b.g.i.b$a */
    /* loaded from: classes.dex */
    public class CallableC1053a implements Callable<C1059g> {

        /* renamed from: a */
        final /* synthetic */ Context f5541a;

        /* renamed from: b */
        final /* synthetic */ C1051a f5542b;

        /* renamed from: c */
        final /* synthetic */ int f5543c;

        /* renamed from: d */
        final /* synthetic */ String f5544d;

        CallableC1053a(Context context, C1051a c1051a, int i, String str) {
            this.f5541a = context;
            this.f5542b = c1051a;
            this.f5543c = i;
            this.f5544d = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public C1059g call() {
            C1059g m22969f = C1052b.m22969f(this.f5541a, this.f5542b, this.f5543c);
            Typeface typeface = m22969f.f5555a;
            if (typeface != null) {
                C1052b.f5536a.m23605d(this.f5544d, typeface);
            }
            return m22969f;
        }
    }

    /* renamed from: b.g.i.b$b */
    /* loaded from: classes.dex */
    public class C1054b implements C1060c.AbstractC1065d<C1059g> {

        /* renamed from: a */
        final /* synthetic */ C0477f.AbstractC0478a f5545a;

        /* renamed from: b */
        final /* synthetic */ Handler f5546b;

        C1054b(C0477f.AbstractC0478a abstractC0478a, Handler handler) {
            this.f5545a = abstractC0478a;
            this.f5546b = handler;
        }

        @Override // p006b.p028g.p035i.C1060c.AbstractC1065d
        /* renamed from: b */
        public void mo22949a(C1059g c1059g) {
            int i;
            C0477f.AbstractC0478a abstractC0478a;
            if (c1059g == null) {
                abstractC0478a = this.f5545a;
                i = 1;
            } else {
                i = c1059g.f5556b;
                if (i == 0) {
                    this.f5545a.m25621b(c1059g.f5555a, this.f5546b);
                    return;
                }
                abstractC0478a = this.f5545a;
            }
            abstractC0478a.m25622a(i, this.f5546b);
        }
    }

    /* renamed from: b.g.i.b$c */
    /* loaded from: classes.dex */
    public class C1055c implements C1060c.AbstractC1065d<C1059g> {

        /* renamed from: a */
        final /* synthetic */ String f5547a;

        C1055c(String str) {
            this.f5547a = str;
        }

        @Override // p006b.p028g.p035i.C1060c.AbstractC1065d
        /* renamed from: b */
        public void mo22949a(C1059g c1059g) {
            synchronized (C1052b.f5538c) {
                C0947g<String, ArrayList<C1060c.AbstractC1065d<C1059g>>> c0947g = C1052b.f5539d;
                ArrayList<C1060c.AbstractC1065d<C1059g>> arrayList = c0947g.get(this.f5547a);
                if (arrayList == null) {
                    return;
                }
                c0947g.remove(this.f5547a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).mo22949a(c1059g);
                }
            }
        }
    }

    /* renamed from: b.g.i.b$d */
    /* loaded from: classes.dex */
    class C1056d implements Comparator<byte[]> {
        C1056d() {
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
    public static class C1057e {

        /* renamed from: a */
        private final int f5548a;

        /* renamed from: b */
        private final C1058f[] f5549b;

        public C1057e(int i, C1058f[] c1058fArr) {
            this.f5548a = i;
            this.f5549b = c1058fArr;
        }

        /* renamed from: a */
        public C1058f[] m22961a() {
            return this.f5549b;
        }

        /* renamed from: b */
        public int m22960b() {
            return this.f5548a;
        }
    }

    /* renamed from: b.g.i.b$f */
    /* loaded from: classes.dex */
    public static class C1058f {

        /* renamed from: a */
        private final Uri f5550a;

        /* renamed from: b */
        private final int f5551b;

        /* renamed from: c */
        private final int f5552c;

        /* renamed from: d */
        private final boolean f5553d;

        /* renamed from: e */
        private final int f5554e;

        public C1058f(Uri uri, int i, int i2, boolean z, int i3) {
            this.f5550a = (Uri) C1089h.m22896c(uri);
            this.f5551b = i;
            this.f5552c = i2;
            this.f5553d = z;
            this.f5554e = i3;
        }

        /* renamed from: a */
        public int m22959a() {
            return this.f5554e;
        }

        /* renamed from: b */
        public int m22958b() {
            return this.f5551b;
        }

        /* renamed from: c */
        public Uri m22957c() {
            return this.f5550a;
        }

        /* renamed from: d */
        public int m22956d() {
            return this.f5552c;
        }

        /* renamed from: e */
        public boolean m22955e() {
            return this.f5553d;
        }
    }

    /* renamed from: b.g.i.b$g */
    /* loaded from: classes.dex */
    public static final class C1059g {

        /* renamed from: a */
        final Typeface f5555a;

        /* renamed from: b */
        final int f5556b;

        C1059g(Typeface typeface, int i) {
            this.f5555a = typeface;
            this.f5556b = i;
        }
    }

    /* renamed from: a */
    private static List<byte[]> m22974a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* renamed from: b */
    private static boolean m22973b(List<byte[]> list, List<byte[]> list2) {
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
    public static C1057e m22972c(Context context, CancellationSignal cancellationSignal, C1051a c1051a) {
        ProviderInfo m22967h = m22967h(context.getPackageManager(), c1051a, context.getResources());
        return m22967h == null ? new C1057e(1, null) : new C1057e(0, m22970e(context, c1051a, m22967h.authority, cancellationSignal));
    }

    /* renamed from: d */
    private static List<List<byte[]>> m22971d(C1051a c1051a, Resources resources) {
        return c1051a.m22980a() != null ? c1051a.m22980a() : C0469c.m25651c(resources, c1051a.m22979b());
    }

    /* renamed from: e */
    static C1058f[] m22970e(Context context, C1051a c1051a, String str, CancellationSignal cancellationSignal) {
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            cursor = Build.VERSION.SDK_INT > 16 ? context.getContentResolver().query(build, new String[]{C6827aq.f27042d, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c1051a.m22975f()}, null, cancellationSignal) : context.getContentResolver().query(build, new String[]{C6827aq.f27042d, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c1051a.m22975f()}, null);
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex(C6827aq.f27042d);
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    arrayList2.add(new C1058f(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (C1058f[]) arrayList.toArray(new C1058f[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: f */
    static C1059g m22969f(Context context, C1051a c1051a, int i) {
        try {
            C1057e m22972c = m22972c(context, null, c1051a);
            int i2 = -3;
            if (m22972c.m22960b() != 0) {
                if (m22972c.m22960b() == 1) {
                    i2 = -2;
                }
                return new C1059g(null, i2);
            }
            Typeface m23047b = C1030d.m23047b(context, null, m22972c.m22961a(), i);
            if (m23047b != null) {
                i2 = 0;
            }
            return new C1059g(m23047b, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C1059g(null, -1);
        }
    }

    /* renamed from: g */
    public static Typeface m22968g(Context context, C1051a c1051a, C0477f.AbstractC0478a abstractC0478a, Handler handler, boolean z, int i, int i2) {
        String str = c1051a.m22978c() + "-" + i2;
        Typeface m23606c = f5536a.m23606c(str);
        if (m23606c != null) {
            if (abstractC0478a != null) {
                abstractC0478a.mo17632d(m23606c);
            }
            return m23606c;
        } else if (z && i == -1) {
            C1059g m22969f = m22969f(context, c1051a, i2);
            if (abstractC0478a != null) {
                int i3 = m22969f.f5556b;
                if (i3 == 0) {
                    abstractC0478a.m25621b(m22969f.f5555a, handler);
                } else {
                    abstractC0478a.m25622a(i3, handler);
                }
            }
            return m22969f.f5555a;
        } else {
            CallableC1053a callableC1053a = new CallableC1053a(context, c1051a, i2, str);
            if (z) {
                try {
                    return ((C1059g) f5537b.m22950e(callableC1053a, i)).f5555a;
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            C1054b c1054b = abstractC0478a == null ? null : new C1054b(abstractC0478a, handler);
            synchronized (f5538c) {
                C0947g<String, ArrayList<C1060c.AbstractC1065d<C1059g>>> c0947g = f5539d;
                ArrayList<C1060c.AbstractC1065d<C1059g>> arrayList = c0947g.get(str);
                if (arrayList != null) {
                    if (c1054b != null) {
                        arrayList.add(c1054b);
                    }
                    return null;
                }
                if (c1054b != null) {
                    ArrayList<C1060c.AbstractC1065d<C1059g>> arrayList2 = new ArrayList<>();
                    arrayList2.add(c1054b);
                    c0947g.put(str, arrayList2);
                }
                f5537b.m22951d(callableC1053a, new C1055c(str));
                return null;
            }
        }
    }

    /* renamed from: h */
    public static ProviderInfo m22967h(PackageManager packageManager, C1051a c1051a, Resources resources) {
        String m22977d = c1051a.m22977d();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(m22977d, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + m22977d);
        } else if (!resolveContentProvider.packageName.equals(c1051a.m22976e())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + m22977d + ", but package was not " + c1051a.m22976e());
        } else {
            List<byte[]> m22974a = m22974a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(m22974a, f5540e);
            List<List<byte[]>> m22971d = m22971d(c1051a, resources);
            for (int i = 0; i < m22971d.size(); i++) {
                ArrayList arrayList = new ArrayList(m22971d.get(i));
                Collections.sort(arrayList, f5540e);
                if (m22973b(m22974a, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        }
    }

    /* renamed from: i */
    public static Map<Uri, ByteBuffer> m22966i(Context context, C1058f[] c1058fArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (C1058f c1058f : c1058fArr) {
            if (c1058f.m22959a() == 0) {
                Uri m22957c = c1058f.m22957c();
                if (!hashMap.containsKey(m22957c)) {
                    hashMap.put(m22957c, C1040k.m22997f(context, cancellationSignal, m22957c));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }
}
