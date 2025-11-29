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
/* renamed from: androidx.appcompat.widget.c */
/* loaded from: classes.dex */
public class ActivityChooserModel extends DataSetObservable {

    /* renamed from: a */
    static final boolean f1528a = false;

    /* renamed from: b */
    static final String f1529b = "c";

    /* renamed from: c */
    static final String f1530c = "historical-records";

    /* renamed from: d */
    static final String f1531d = "historical-record";

    /* renamed from: e */
    static final String f1532e = "activity";

    /* renamed from: f */
    static final String f1533f = "time";

    /* renamed from: g */
    static final String f1534g = "weight";

    /* renamed from: h */
    public static final String f1535h = "activity_choser_model_history.xml";

    /* renamed from: i */
    public static final int f1536i = 50;

    /* renamed from: m */
    private static final int f1537m = 5;

    /* renamed from: n */
    private static final float f1538n = 1.0f;

    /* renamed from: o */
    private static final String f1539o = ".xml";

    /* renamed from: p */
    private static final int f1540p = -1;

    /* renamed from: q */
    private static final Object f1541q = new Object();

    /* renamed from: r */
    private static final Map<String, ActivityChooserModel> f1542r = new HashMap();

    /* renamed from: B */
    private AbstractC0252f f1544B;

    /* renamed from: j */
    final Context f1545j;

    /* renamed from: k */
    final String f1546k;

    /* renamed from: v */
    private Intent f1551v;

    /* renamed from: s */
    private final Object f1548s = new Object();

    /* renamed from: t */
    private final List<C0248b> f1549t = new ArrayList();

    /* renamed from: u */
    private final List<C0251e> f1550u = new ArrayList();

    /* renamed from: w */
    private AbstractC0249c f1552w = new C0250d();

    /* renamed from: x */
    private int f1553x = 50;

    /* renamed from: l */
    boolean f1547l = true;

    /* renamed from: y */
    private boolean f1554y = false;

    /* renamed from: z */
    private boolean f1555z = true;

    /* renamed from: A */
    private boolean f1543A = false;

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0247a {
        void setActivityChooserModel(ActivityChooserModel cVar);
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC0249c {
        /* renamed from: a */
        void mo42633a(Intent intent, List<C0248b> list, List<C0251e> list2);
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$f */
    /* loaded from: classes.dex */
    public interface AbstractC0252f {
        /* renamed from: a */
        boolean mo42342a(ActivityChooserModel cVar, Intent intent);
    }

    /* renamed from: a */
    public static ActivityChooserModel m42654a(Context context, String str) {
        ActivityChooserModel cVar;
        synchronized (f1541q) {
            cVar = f1542r.get(str);
            if (cVar == null) {
                cVar = new ActivityChooserModel(context, str);
                f1542r.put(str, cVar);
            }
        }
        return cVar;
    }

    private ActivityChooserModel(Context context, String str) {
        this.f1545j = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(f1539o)) {
            this.f1546k = str;
            return;
        }
        this.f1546k = str + f1539o;
    }

    /* renamed from: a */
    public void m42653a(Intent intent) {
        synchronized (this.f1548s) {
            if (this.f1551v != intent) {
                this.f1551v = intent;
                this.f1543A = true;
                m42640g();
            }
        }
    }

    /* renamed from: a */
    public Intent m42656a() {
        Intent intent;
        synchronized (this.f1548s) {
            intent = this.f1551v;
        }
        return intent;
    }

    /* renamed from: b */
    public int m42648b() {
        int size;
        synchronized (this.f1548s) {
            m42640g();
            size = this.f1549t.size();
        }
        return size;
    }

    /* renamed from: a */
    public ResolveInfo m42655a(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.f1548s) {
            m42640g();
            resolveInfo = this.f1549t.get(i).f1556a;
        }
        return resolveInfo;
    }

    /* renamed from: a */
    public int m42652a(ResolveInfo resolveInfo) {
        synchronized (this.f1548s) {
            m42640g();
            List<C0248b> list = this.f1549t;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).f1556a == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* renamed from: b */
    public Intent m42647b(int i) {
        synchronized (this.f1548s) {
            if (this.f1551v == null) {
                return null;
            }
            m42640g();
            C0248b bVar = this.f1549t.get(i);
            ComponentName componentName = new ComponentName(bVar.f1556a.activityInfo.packageName, bVar.f1556a.activityInfo.name);
            Intent intent = new Intent(this.f1551v);
            intent.setComponent(componentName);
            if (this.f1544B != null) {
                if (this.f1544B.mo42342a(this, new Intent(intent))) {
                    return null;
                }
            }
            m42650a(new C0251e(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    /* renamed from: a */
    public void m42649a(AbstractC0252f fVar) {
        synchronized (this.f1548s) {
            this.f1544B = fVar;
        }
    }

    /* renamed from: c */
    public ResolveInfo m42646c() {
        synchronized (this.f1548s) {
            m42640g();
            if (this.f1549t.isEmpty()) {
                return null;
            }
            return this.f1549t.get(0).f1556a;
        }
    }

    /* renamed from: c */
    public void m42645c(int i) {
        synchronized (this.f1548s) {
            m42640g();
            C0248b bVar = this.f1549t.get(i);
            C0248b bVar2 = this.f1549t.get(0);
            m42650a(new C0251e(new ComponentName(bVar.f1556a.activityInfo.packageName, bVar.f1556a.activityInfo.name), System.currentTimeMillis(), bVar2 != null ? (bVar2.f1557b - bVar.f1557b) + 5.0f : 1.0f));
        }
    }

    /* renamed from: f */
    private void m42641f() {
        if (!this.f1554y) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        } else if (this.f1555z) {
            this.f1555z = false;
            if (!TextUtils.isEmpty(this.f1546k)) {
                new AsyncTaskC0253g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f1550u), this.f1546k);
            }
        }
    }

    /* renamed from: a */
    public void m42651a(AbstractC0249c cVar) {
        synchronized (this.f1548s) {
            if (this.f1552w != cVar) {
                this.f1552w = cVar;
                if (m42639h()) {
                    notifyChanged();
                }
            }
        }
    }

    /* renamed from: d */
    public void m42643d(int i) {
        synchronized (this.f1548s) {
            if (this.f1553x != i) {
                this.f1553x = i;
                m42636k();
                if (m42639h()) {
                    notifyChanged();
                }
            }
        }
    }

    /* renamed from: d */
    public int m42644d() {
        int i;
        synchronized (this.f1548s) {
            i = this.f1553x;
        }
        return i;
    }

    /* renamed from: e */
    public int m42642e() {
        int size;
        synchronized (this.f1548s) {
            m42640g();
            size = this.f1550u.size();
        }
        return size;
    }

    /* renamed from: g */
    private void m42640g() {
        boolean i = m42638i() | m42637j();
        m42636k();
        if (i) {
            m42639h();
            notifyChanged();
        }
    }

    /* renamed from: h */
    private boolean m42639h() {
        if (this.f1552w == null || this.f1551v == null || this.f1549t.isEmpty() || this.f1550u.isEmpty()) {
            return false;
        }
        this.f1552w.mo42633a(this.f1551v, this.f1549t, Collections.unmodifiableList(this.f1550u));
        return true;
    }

    /* renamed from: i */
    private boolean m42638i() {
        if (!this.f1543A || this.f1551v == null) {
            return false;
        }
        this.f1543A = false;
        this.f1549t.clear();
        List<ResolveInfo> queryIntentActivities = this.f1545j.getPackageManager().queryIntentActivities(this.f1551v, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.f1549t.add(new C0248b(queryIntentActivities.get(i)));
        }
        return true;
    }

    /* renamed from: j */
    private boolean m42637j() {
        if (!this.f1547l || !this.f1555z || TextUtils.isEmpty(this.f1546k)) {
            return false;
        }
        this.f1547l = false;
        this.f1554y = true;
        m42635l();
        return true;
    }

    /* renamed from: a */
    private boolean m42650a(C0251e eVar) {
        boolean add = this.f1550u.add(eVar);
        if (add) {
            this.f1555z = true;
            m42636k();
            m42641f();
            m42639h();
            notifyChanged();
        }
        return add;
    }

    /* renamed from: k */
    private void m42636k() {
        int size = this.f1550u.size() - this.f1553x;
        if (size > 0) {
            this.f1555z = true;
            for (int i = 0; i < size; i++) {
                this.f1550u.remove(0);
            }
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$e */
    /* loaded from: classes.dex */
    public static final class C0251e {

        /* renamed from: a */
        public final ComponentName f1560a;

        /* renamed from: b */
        public final long f1561b;

        /* renamed from: c */
        public final float f1562c;

        public C0251e(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public C0251e(ComponentName componentName, long j, float f) {
            this.f1560a = componentName;
            this.f1561b = j;
            this.f1562c = f;
        }

        public int hashCode() {
            ComponentName componentName = this.f1560a;
            int hashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.f1561b;
            return ((((hashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.f1562c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0251e eVar = (C0251e) obj;
            ComponentName componentName = this.f1560a;
            if (componentName == null) {
                if (eVar.f1560a != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.f1560a)) {
                return false;
            }
            return this.f1561b == eVar.f1561b && Float.floatToIntBits(this.f1562c) == Float.floatToIntBits(eVar.f1562c);
        }

        public String toString() {
            return "[; activity:" + this.f1560a + "; time:" + this.f1561b + "; weight:" + new BigDecimal(this.f1562c) + "]";
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$b */
    /* loaded from: classes.dex */
    public static final class C0248b implements Comparable<C0248b> {

        /* renamed from: a */
        public final ResolveInfo f1556a;

        /* renamed from: b */
        public float f1557b;

        public C0248b(ResolveInfo resolveInfo) {
            this.f1556a = resolveInfo;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f1557b) + 31;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && Float.floatToIntBits(this.f1557b) == Float.floatToIntBits(((C0248b) obj).f1557b);
        }

        /* renamed from: a */
        public int compareTo(C0248b bVar) {
            return Float.floatToIntBits(bVar.f1557b) - Float.floatToIntBits(this.f1557b);
        }

        public String toString() {
            return "[resolveInfo:" + this.f1556a.toString() + "; weight:" + new BigDecimal(this.f1557b) + "]";
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$d */
    /* loaded from: classes.dex */
    private static final class C0250d implements AbstractC0249c {

        /* renamed from: a */
        private static final float f1558a = 0.95f;

        /* renamed from: b */
        private final Map<ComponentName, C0248b> f1559b = new HashMap();

        C0250d() {
        }

        @Override // androidx.appcompat.widget.ActivityChooserModel.AbstractC0249c
        /* renamed from: a */
        public void mo42633a(Intent intent, List<C0248b> list, List<C0251e> list2) {
            Map<ComponentName, C0248b> map = this.f1559b;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C0248b bVar = list.get(i);
                bVar.f1557b = 0.0f;
                map.put(new ComponentName(bVar.f1556a.activityInfo.packageName, bVar.f1556a.activityInfo.name), bVar);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                C0251e eVar = list2.get(size2);
                C0248b bVar2 = map.get(eVar.f1560a);
                if (bVar2 != null) {
                    bVar2.f1557b += eVar.f1562c * f;
                    f *= f1558a;
                }
            }
            Collections.sort(list);
        }
    }

    /* renamed from: l */
    private void m42635l() {
        FileInputStream fileInputStream;
        XmlPullParser newPullParser;
        try {
            try {
                fileInputStream = this.f1545j.openFileInput(this.f1546k);
                try {
                    try {
                        newPullParser = Xml.newPullParser();
                        newPullParser.setInput(fileInputStream, "UTF-8");
                        for (int i = 0; i != 1 && i != 2; i = newPullParser.next()) {
                        }
                    } catch (XmlPullParserException e) {
                        String str = f1529b;
                        Log.e(str, "Error reading historical recrod file: " + this.f1546k, e);
                        if (fileInputStream == null) {
                            return;
                        }
                    }
                } catch (IOException e2) {
                    String str2 = f1529b;
                    Log.e(str2, "Error reading historical recrod file: " + this.f1546k, e2);
                    if (fileInputStream == null) {
                        return;
                    }
                }
                if (f1530c.equals(newPullParser.getName())) {
                    List<C0251e> list = this.f1550u;
                    list.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            if (fileInputStream == null) {
                                return;
                            }
                        } else if (!(next == 3 || next == 4)) {
                            if (f1531d.equals(newPullParser.getName())) {
                                list.add(new C0251e(newPullParser.getAttributeValue(null, f1532e), Long.parseLong(newPullParser.getAttributeValue(null, f1533f)), Float.parseFloat(newPullParser.getAttributeValue(null, f1534g))));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$g */
    /* loaded from: classes.dex */
    public final class AsyncTaskC0253g extends AsyncTask<Object, Void, Void> {
        AsyncTaskC0253g() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x006f, code lost:
            if (r12 != null) goto L_0x0071;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0071, code lost:
            r12.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0096, code lost:
            if (r12 == null) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b8, code lost:
            if (r12 == null) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00da, code lost:
            if (r12 == null) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00dd, code lost:
            return null;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Void doInBackground(java.lang.Object... r12) {
            /*
                Method dump skipped, instructions count: 256
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserModel.AsyncTaskC0253g.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }
}
