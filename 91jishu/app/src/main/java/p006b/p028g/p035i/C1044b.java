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
import com.umeng.analytics.pro.C6485aq;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import p006b.p020d.C0932e;
import p006b.p020d.C0939g;
import p006b.p028g.p029d.C1022d;
import p006b.p028g.p029d.C1032k;
import p006b.p028g.p035i.C1052c;
import p006b.p028g.p037k.C1081h;

/* renamed from: b.g.i.b */
/* loaded from: classes.dex */
public class C1044b {

    /* renamed from: a */
    static final C0932e<String, Typeface> f5551a = new C0932e<>(16);

    /* renamed from: b */
    private static final C1052c f5552b = new C1052c("fonts", 10, 10000);

    /* renamed from: c */
    static final Object f5553c = new Object();

    /* renamed from: d */
    static final C0939g<String, ArrayList<C1052c.AbstractC1057d<C1051g>>> f5554d = new C0939g<>();

    /* renamed from: e */
    private static final Comparator<byte[]> f5555e = new C1048d();

    /* renamed from: b.g.i.b$a */
    /* loaded from: classes.dex */
    public class CallableC1045a implements Callable<C1051g> {

        /* renamed from: a */
        final /* synthetic */ Context f5556a;

        /* renamed from: b */
        final /* synthetic */ C1043a f5557b;

        /* renamed from: c */
        final /* synthetic */ int f5558c;

        /* renamed from: d */
        final /* synthetic */ String f5559d;

        CallableC1045a(Context context, C1043a c1043a, int i, String str) {
            this.f5556a = context;
            this.f5557b = c1043a;
            this.f5558c = i;
            this.f5559d = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public C1051g call() {
            C1051g m21924f = C1044b.m21924f(this.f5556a, this.f5557b, this.f5558c);
            Typeface typeface = m21924f.f5570a;
            if (typeface != null) {
                C1044b.f5551a.m22560d(this.f5559d, typeface);
            }
            return m21924f;
        }
    }

    /* renamed from: b.g.i.b$b */
    /* loaded from: classes.dex */
    public class C1046b implements C1052c.AbstractC1057d<C1051g> {

        /* renamed from: a */
        final /* synthetic */ C0477f.AbstractC0478a f5560a;

        /* renamed from: b */
        final /* synthetic */ Handler f5561b;

        C1046b(C0477f.AbstractC0478a abstractC0478a, Handler handler) {
            this.f5560a = abstractC0478a;
            this.f5561b = handler;
        }

        @Override // p006b.p028g.p035i.C1052c.AbstractC1057d
        /* renamed from: b */
        public void mo21904a(C1051g c1051g) {
            int i;
            C0477f.AbstractC0478a abstractC0478a;
            if (c1051g == null) {
                abstractC0478a = this.f5560a;
                i = 1;
            } else {
                i = c1051g.f5571b;
                if (i == 0) {
                    this.f5560a.m24586b(c1051g.f5570a, this.f5561b);
                    return;
                }
                abstractC0478a = this.f5560a;
            }
            abstractC0478a.m24587a(i, this.f5561b);
        }
    }

    /* renamed from: b.g.i.b$c */
    /* loaded from: classes.dex */
    public class C1047c implements C1052c.AbstractC1057d<C1051g> {

        /* renamed from: a */
        final /* synthetic */ String f5562a;

        C1047c(String str) {
            this.f5562a = str;
        }

        @Override // p006b.p028g.p035i.C1052c.AbstractC1057d
        /* renamed from: b */
        public void mo21904a(C1051g c1051g) {
            synchronized (C1044b.f5553c) {
                C0939g<String, ArrayList<C1052c.AbstractC1057d<C1051g>>> c0939g = C1044b.f5554d;
                ArrayList<C1052c.AbstractC1057d<C1051g>> arrayList = c0939g.get(this.f5562a);
                if (arrayList == null) {
                    return;
                }
                c0939g.remove(this.f5562a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).mo21904a(c1051g);
                }
            }
        }
    }

    /* renamed from: b.g.i.b$d */
    /* loaded from: classes.dex */
    class C1048d implements Comparator<byte[]> {
        C1048d() {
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
    public static class C1049e {

        /* renamed from: a */
        private final int f5563a;

        /* renamed from: b */
        private final C1050f[] f5564b;

        public C1049e(int i, C1050f[] c1050fArr) {
            this.f5563a = i;
            this.f5564b = c1050fArr;
        }

        /* renamed from: a */
        public C1050f[] m21916a() {
            return this.f5564b;
        }

        /* renamed from: b */
        public int m21915b() {
            return this.f5563a;
        }
    }

    /* renamed from: b.g.i.b$f */
    /* loaded from: classes.dex */
    public static class C1050f {

        /* renamed from: a */
        private final Uri f5565a;

        /* renamed from: b */
        private final int f5566b;

        /* renamed from: c */
        private final int f5567c;

        /* renamed from: d */
        private final boolean f5568d;

        /* renamed from: e */
        private final int f5569e;

        public C1050f(Uri uri, int i, int i2, boolean z, int i3) {
            this.f5565a = (Uri) C1081h.m21851c(uri);
            this.f5566b = i;
            this.f5567c = i2;
            this.f5568d = z;
            this.f5569e = i3;
        }

        /* renamed from: a */
        public int m21914a() {
            return this.f5569e;
        }

        /* renamed from: b */
        public int m21913b() {
            return this.f5566b;
        }

        /* renamed from: c */
        public Uri m21912c() {
            return this.f5565a;
        }

        /* renamed from: d */
        public int m21911d() {
            return this.f5567c;
        }

        /* renamed from: e */
        public boolean m21910e() {
            return this.f5568d;
        }
    }

    /* renamed from: b.g.i.b$g */
    /* loaded from: classes.dex */
    public static final class C1051g {

        /* renamed from: a */
        final Typeface f5570a;

        /* renamed from: b */
        final int f5571b;

        C1051g(Typeface typeface, int i) {
            this.f5570a = typeface;
            this.f5571b = i;
        }
    }

    /* renamed from: a */
    private static List<byte[]> m21929a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* renamed from: b */
    private static boolean m21928b(List<byte[]> list, List<byte[]> list2) {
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
    public static C1049e m21927c(Context context, CancellationSignal cancellationSignal, C1043a c1043a) {
        ProviderInfo m21922h = m21922h(context.getPackageManager(), c1043a, context.getResources());
        return m21922h == null ? new C1049e(1, null) : new C1049e(0, m21925e(context, c1043a, m21922h.authority, cancellationSignal));
    }

    /* renamed from: d */
    private static List<List<byte[]>> m21926d(C1043a c1043a, Resources resources) {
        return c1043a.m21935a() != null ? c1043a.m21935a() : C0469c.m24616c(resources, c1043a.m21934b());
    }

    /* renamed from: e */
    static C1050f[] m21925e(Context context, C1043a c1043a, String str, CancellationSignal cancellationSignal) {
        ArrayList arrayList = new ArrayList();
        Uri build = new Uri.Builder().scheme("content").authority(str).build();
        Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
        Cursor cursor = null;
        try {
            cursor = Build.VERSION.SDK_INT > 16 ? context.getContentResolver().query(build, new String[]{C6485aq.f26284d, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c1043a.m21930f()}, null, cancellationSignal) : context.getContentResolver().query(build, new String[]{C6485aq.f26284d, "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c1043a.m21930f()}, null);
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("result_code");
                ArrayList arrayList2 = new ArrayList();
                int columnIndex2 = cursor.getColumnIndex(C6485aq.f26284d);
                int columnIndex3 = cursor.getColumnIndex("file_id");
                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursor.getColumnIndex("font_weight");
                int columnIndex6 = cursor.getColumnIndex("font_italic");
                while (cursor.moveToNext()) {
                    int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                    arrayList2.add(new C1050f(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                }
                arrayList = arrayList2;
            }
            return (C1050f[]) arrayList.toArray(new C1050f[0]);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* renamed from: f */
    static C1051g m21924f(Context context, C1043a c1043a, int i) {
        try {
            C1049e m21927c = m21927c(context, null, c1043a);
            int i2 = -3;
            if (m21927c.m21915b() != 0) {
                if (m21927c.m21915b() == 1) {
                    i2 = -2;
                }
                return new C1051g(null, i2);
            }
            Typeface m22002b = C1022d.m22002b(context, null, m21927c.m21916a(), i);
            if (m22002b != null) {
                i2 = 0;
            }
            return new C1051g(m22002b, i2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C1051g(null, -1);
        }
    }

    /* renamed from: g */
    public static Typeface m21923g(Context context, C1043a c1043a, C0477f.AbstractC0478a abstractC0478a, Handler handler, boolean z, int i, int i2) {
        String str = c1043a.m21933c() + "-" + i2;
        Typeface m22561c = f5551a.m22561c(str);
        if (m22561c != null) {
            if (abstractC0478a != null) {
                abstractC0478a.mo16625d(m22561c);
            }
            return m22561c;
        } else if (z && i == -1) {
            C1051g m21924f = m21924f(context, c1043a, i2);
            if (abstractC0478a != null) {
                int i3 = m21924f.f5571b;
                if (i3 == 0) {
                    abstractC0478a.m24586b(m21924f.f5570a, handler);
                } else {
                    abstractC0478a.m24587a(i3, handler);
                }
            }
            return m21924f.f5570a;
        } else {
            CallableC1045a callableC1045a = new CallableC1045a(context, c1043a, i2, str);
            if (z) {
                try {
                    return ((C1051g) f5552b.m21905e(callableC1045a, i)).f5570a;
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            C1046b c1046b = abstractC0478a == null ? null : new C1046b(abstractC0478a, handler);
            synchronized (f5553c) {
                C0939g<String, ArrayList<C1052c.AbstractC1057d<C1051g>>> c0939g = f5554d;
                ArrayList<C1052c.AbstractC1057d<C1051g>> arrayList = c0939g.get(str);
                if (arrayList != null) {
                    if (c1046b != null) {
                        arrayList.add(c1046b);
                    }
                    return null;
                }
                if (c1046b != null) {
                    ArrayList<C1052c.AbstractC1057d<C1051g>> arrayList2 = new ArrayList<>();
                    arrayList2.add(c1046b);
                    c0939g.put(str, arrayList2);
                }
                f5552b.m21906d(callableC1045a, new C1047c(str));
                return null;
            }
        }
    }

    /* renamed from: h */
    public static ProviderInfo m21922h(PackageManager packageManager, C1043a c1043a, Resources resources) {
        String m21932d = c1043a.m21932d();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(m21932d, 0);
        if (resolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: " + m21932d);
        } else if (!resolveContentProvider.packageName.equals(c1043a.m21931e())) {
            throw new PackageManager.NameNotFoundException("Found content provider " + m21932d + ", but package was not " + c1043a.m21931e());
        } else {
            List<byte[]> m21929a = m21929a(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(m21929a, f5555e);
            List<List<byte[]>> m21926d = m21926d(c1043a, resources);
            for (int i = 0; i < m21926d.size(); i++) {
                ArrayList arrayList = new ArrayList(m21926d.get(i));
                Collections.sort(arrayList, f5555e);
                if (m21928b(m21929a, arrayList)) {
                    return resolveContentProvider;
                }
            }
            return null;
        }
    }

    /* renamed from: i */
    public static Map<Uri, ByteBuffer> m21921i(Context context, C1050f[] c1050fArr, CancellationSignal cancellationSignal) {
        HashMap hashMap = new HashMap();
        for (C1050f c1050f : c1050fArr) {
            if (c1050f.m21914a() == 0) {
                Uri m21912c = c1050f.m21912c();
                if (!hashMap.containsKey(m21912c)) {
                    hashMap.put(m21912c, C1032k.m21952f(context, cancellationSignal, m21912c));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }
}
