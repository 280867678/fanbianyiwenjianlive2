package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActivityChooserModel.java */
/* loaded from: classes.dex */
public class c extends DataSetObservable {
    static final boolean n = false;
    static final String p = "historical-records";
    static final String q = "historical-record";
    static final String r = "activity";
    static final String s = "time";
    static final String t = "weight";
    public static final String u = "activity_choser_model_history.xml";
    public static final int v = 50;
    private static final int w = 5;
    private static final float x = 1.0f;
    private static final String y = ".xml";
    private static final int z = -1;

    /* renamed from: d  reason: collision with root package name */
    final Context f214d;
    final String e;
    private Intent f;
    private f m;
    static final String o = c.class.getSimpleName();
    private static final Object A = new Object();
    private static final Map<String, c> B = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final Object f211a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final List<b> f212b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<e> f213c = new ArrayList();
    private AbstractC0005c g = new d();
    private int h = 50;
    boolean i = true;
    private boolean j = false;
    private boolean k = true;
    private boolean l = false;

    /* compiled from: ActivityChooserModel.java */
    /* loaded from: classes.dex */
    public interface a {
        void setActivityChooserModel(c cVar);
    }

    /* compiled from: ActivityChooserModel.java */
    /* loaded from: classes.dex */
    public static final class b implements Comparable<b> {
        public final ResolveInfo o0;
        public float p0;

        public b(ResolveInfo resolveInfo) {
            this.o0 = resolveInfo;
        }

        /* renamed from: a */
        public int compareTo(b bVar) {
            return Float.floatToIntBits(bVar.p0) - Float.floatToIntBits(this.p0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && b.class == obj.getClass() && Float.floatToIntBits(this.p0) == Float.floatToIntBits(((b) obj).p0);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.p0) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.o0.toString() + "; weight:" + new BigDecimal(this.p0) + "]";
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0005c {
        void a(Intent intent, List<b> list, List<e> list2);
    }

    /* compiled from: ActivityChooserModel.java */
    /* loaded from: classes.dex */
    private static final class d implements AbstractC0005c {

        /* renamed from: b  reason: collision with root package name */
        private static final float f215b = 0.95f;

        /* renamed from: a  reason: collision with root package name */
        private final Map<ComponentName, b> f216a = new HashMap();

        d() {
        }

        @Override // androidx.appcompat.widget.c.AbstractC0005c
        public void a(Intent intent, List<b> list, List<e> list2) {
            Map<ComponentName, b> map = this.f216a;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                b bVar = list.get(i);
                bVar.p0 = 0.0f;
                map.put(new ComponentName(bVar.o0.activityInfo.packageName, bVar.o0.activityInfo.name), bVar);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                e eVar = list2.get(size2);
                b bVar2 = map.get(eVar.f217a);
                if (bVar2 != null) {
                    bVar2.p0 += eVar.f219c * f;
                    f *= f215b;
                }
            }
            Collections.sort(list);
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final ComponentName f217a;

        /* renamed from: b  reason: collision with root package name */
        public final long f218b;

        /* renamed from: c  reason: collision with root package name */
        public final float f219c;

        public e(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            ComponentName componentName = this.f217a;
            if (componentName == null) {
                if (eVar.f217a != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.f217a)) {
                return false;
            }
            return this.f218b == eVar.f218b && Float.floatToIntBits(this.f219c) == Float.floatToIntBits(eVar.f219c);
        }

        public int hashCode() {
            ComponentName componentName = this.f217a;
            int hashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.f218b;
            return ((((hashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.f219c);
        }

        public String toString() {
            return "[; activity:" + this.f217a + "; time:" + this.f218b + "; weight:" + new BigDecimal(this.f219c) + "]";
        }

        public e(ComponentName componentName, long j, float f) {
            this.f217a = componentName;
            this.f218b = j;
            this.f219c = f;
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* loaded from: classes.dex */
    public interface f {
        boolean a(c cVar, Intent intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActivityChooserModel.java */
    /* loaded from: classes.dex */
    public final class g extends AsyncTask<Object, Void, Void> {
        g() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x006d, code lost:
            if (r15 != null) goto L_0x006f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x006f, code lost:
            r15.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0092, code lost:
            if (r15 == null) goto L_0x00d5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b2, code lost:
            if (r15 == null) goto L_0x00d5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00d2, code lost:
            if (r15 == null) goto L_0x00d5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00d5, code lost:
            return null;
         */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Void doInBackground(java.lang.Object... r15) {
            /*
                Method dump skipped, instructions count: 246
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c.g.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }

    private c(Context context, String str) {
        this.f214d = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(y)) {
            this.e = str;
            return;
        }
        this.e = str + y;
    }

    public static c a(Context context, String str) {
        c cVar;
        synchronized (A) {
            cVar = B.get(str);
            if (cVar == null) {
                cVar = new c(context, str);
                B.put(str, cVar);
            }
        }
        return cVar;
    }

    private void f() {
        boolean g2 = g() | j();
        i();
        if (g2) {
            l();
            notifyChanged();
        }
    }

    private boolean g() {
        if (!this.l || this.f == null) {
            return false;
        }
        this.l = false;
        this.f212b.clear();
        List<ResolveInfo> queryIntentActivities = this.f214d.getPackageManager().queryIntentActivities(this.f, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.f212b.add(new b(queryIntentActivities.get(i)));
        }
        return true;
    }

    private void h() {
        if (!this.j) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        } else if (this.k) {
            this.k = false;
            if (!TextUtils.isEmpty(this.e)) {
                new g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f213c), this.e);
            }
        }
    }

    private void i() {
        int size = this.f213c.size() - this.h;
        if (size > 0) {
            this.k = true;
            for (int i = 0; i < size; i++) {
                this.f213c.remove(0);
            }
        }
    }

    private boolean j() {
        if (!this.i || !this.k || TextUtils.isEmpty(this.e)) {
            return false;
        }
        this.i = false;
        this.j = true;
        k();
        return true;
    }

    private void k() {
        FileInputStream fileInputStream;
        XmlPullParser newPullParser;
        try {
            try {
                fileInputStream = this.f214d.openFileInput(this.e);
                try {
                    try {
                        newPullParser = Xml.newPullParser();
                        newPullParser.setInput(fileInputStream, "UTF-8");
                        for (int i = 0; i != 1 && i != 2; i = newPullParser.next()) {
                        }
                    } catch (IOException e2) {
                        String str = o;
                        Log.e(str, "Error reading historical recrod file: " + this.e, e2);
                        if (fileInputStream == null) {
                            return;
                        }
                    }
                } catch (XmlPullParserException e3) {
                    String str2 = o;
                    Log.e(str2, "Error reading historical recrod file: " + this.e, e3);
                    if (fileInputStream == null) {
                        return;
                    }
                }
                if (p.equals(newPullParser.getName())) {
                    List<e> list = this.f213c;
                    list.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            if (fileInputStream == null) {
                                return;
                            }
                        } else if (!(next == 3 || next == 4)) {
                            if (q.equals(newPullParser.getName())) {
                                list.add(new e(newPullParser.getAttributeValue(null, r), Long.parseLong(newPullParser.getAttributeValue(null, s)), Float.parseFloat(newPullParser.getAttributeValue(null, t))));
                            } else {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                        }
                    }
                } else {
                    throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                }
            } finally {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (FileNotFoundException unused2) {
        }
    }

    private boolean l() {
        if (this.g == null || this.f == null || this.f212b.isEmpty() || this.f213c.isEmpty()) {
            return false;
        }
        this.g.a(this.f, this.f212b, Collections.unmodifiableList(this.f213c));
        return true;
    }

    public ResolveInfo b(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.f211a) {
            f();
            resolveInfo = this.f212b.get(i).o0;
        }
        return resolveInfo;
    }

    public void c(int i) {
        synchronized (this.f211a) {
            f();
            b bVar = this.f212b.get(i);
            b bVar2 = this.f212b.get(0);
            a(new e(new ComponentName(bVar.o0.activityInfo.packageName, bVar.o0.activityInfo.name), System.currentTimeMillis(), bVar2 != null ? (bVar2.p0 - bVar.p0) + 5.0f : 1.0f));
        }
    }

    public void d(int i) {
        synchronized (this.f211a) {
            if (this.h != i) {
                this.h = i;
                i();
                if (l()) {
                    notifyChanged();
                }
            }
        }
    }

    public Intent e() {
        Intent intent;
        synchronized (this.f211a) {
            intent = this.f;
        }
        return intent;
    }

    public ResolveInfo b() {
        synchronized (this.f211a) {
            f();
            if (this.f212b.isEmpty()) {
                return null;
            }
            return this.f212b.get(0).o0;
        }
    }

    public void a(Intent intent) {
        synchronized (this.f211a) {
            if (this.f != intent) {
                this.f = intent;
                this.l = true;
                f();
            }
        }
    }

    public int d() {
        int size;
        synchronized (this.f211a) {
            f();
            size = this.f213c.size();
        }
        return size;
    }

    public int c() {
        int i;
        synchronized (this.f211a) {
            i = this.h;
        }
        return i;
    }

    public int a() {
        int size;
        synchronized (this.f211a) {
            f();
            size = this.f212b.size();
        }
        return size;
    }

    public int a(ResolveInfo resolveInfo) {
        synchronized (this.f211a) {
            f();
            List<b> list = this.f212b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).o0 == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    public Intent a(int i) {
        synchronized (this.f211a) {
            if (this.f == null) {
                return null;
            }
            f();
            b bVar = this.f212b.get(i);
            ComponentName componentName = new ComponentName(bVar.o0.activityInfo.packageName, bVar.o0.activityInfo.name);
            Intent intent = new Intent(this.f);
            intent.setComponent(componentName);
            if (this.m != null) {
                if (this.m.a(this, new Intent(intent))) {
                    return null;
                }
            }
            a(new e(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    public void a(f fVar) {
        synchronized (this.f211a) {
            this.m = fVar;
        }
    }

    public void a(AbstractC0005c cVar) {
        synchronized (this.f211a) {
            if (this.g != cVar) {
                this.g = cVar;
                if (l()) {
                    notifyChanged();
                }
            }
        }
    }

    private boolean a(e eVar) {
        boolean add = this.f213c.add(eVar);
        if (add) {
            this.k = true;
            i();
            h();
            l();
            notifyChanged();
        }
        return add;
    }
}
