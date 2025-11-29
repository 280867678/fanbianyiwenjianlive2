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
    static final boolean f1534a = false;

    /* renamed from: b */
    static final String f1535b = "c";

    /* renamed from: c */
    static final String f1536c = "historical-records";

    /* renamed from: d */
    static final String f1537d = "historical-record";

    /* renamed from: e */
    static final String f1538e = "activity";

    /* renamed from: f */
    static final String f1539f = "time";

    /* renamed from: g */
    static final String f1540g = "weight";

    /* renamed from: h */
    public static final String f1541h = "activity_choser_model_history.xml";

    /* renamed from: i */
    public static final int f1542i = 50;

    /* renamed from: m */
    private static final int f1543m = 5;

    /* renamed from: n */
    private static final float f1544n = 1.0f;

    /* renamed from: o */
    private static final String f1545o = ".xml";

    /* renamed from: p */
    private static final int f1546p = -1;

    /* renamed from: q */
    private static final Object f1547q = new Object();

    /* renamed from: r */
    private static final Map<String, ActivityChooserModel> f1548r = new HashMap();

    /* renamed from: B */
    private AbstractC0248f f1550B;

    /* renamed from: j */
    final Context f1551j;

    /* renamed from: k */
    final String f1552k;

    /* renamed from: v */
    private Intent f1557v;

    /* renamed from: s */
    private final Object f1554s = new Object();

    /* renamed from: t */
    private final List<C0244b> f1555t = new ArrayList();

    /* renamed from: u */
    private final List<C0247e> f1556u = new ArrayList();

    /* renamed from: w */
    private AbstractC0245c f1558w = new C0246d();

    /* renamed from: x */
    private int f1559x = 50;

    /* renamed from: l */
    boolean f1553l = true;

    /* renamed from: y */
    private boolean f1560y = false;

    /* renamed from: z */
    private boolean f1561z = true;

    /* renamed from: A */
    private boolean f1549A = false;

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0243a {
        void setActivityChooserModel(ActivityChooserModel cVar);
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC0245c {
        /* renamed from: a */
        void mo37713a(Intent intent, List<C0244b> list, List<C0247e> list2);
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$f */
    /* loaded from: classes.dex */
    public interface AbstractC0248f {
        /* renamed from: a */
        boolean mo37420a(ActivityChooserModel cVar, Intent intent);
    }

    /* renamed from: a */
    public static ActivityChooserModel m37734a(Context context, String str) {
        ActivityChooserModel cVar;
        synchronized (f1547q) {
            cVar = f1548r.get(str);
            if (cVar == null) {
                cVar = new ActivityChooserModel(context, str);
                f1548r.put(str, cVar);
            }
        }
        return cVar;
    }

    private ActivityChooserModel(Context context, String str) {
        this.f1551j = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(f1545o)) {
            this.f1552k = str;
            return;
        }
        this.f1552k = str + f1545o;
    }

    /* renamed from: a */
    public void m37733a(Intent intent) {
        synchronized (this.f1554s) {
            if (this.f1557v != intent) {
                this.f1557v = intent;
                this.f1549A = true;
                m37720g();
            }
        }
    }

    /* renamed from: a */
    public Intent m37736a() {
        Intent intent;
        synchronized (this.f1554s) {
            intent = this.f1557v;
        }
        return intent;
    }

    /* renamed from: b */
    public int m37728b() {
        int size;
        synchronized (this.f1554s) {
            m37720g();
            size = this.f1555t.size();
        }
        return size;
    }

    /* renamed from: a */
    public ResolveInfo m37735a(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.f1554s) {
            m37720g();
            resolveInfo = this.f1555t.get(i).f1562a;
        }
        return resolveInfo;
    }

    /* renamed from: a */
    public int m37732a(ResolveInfo resolveInfo) {
        synchronized (this.f1554s) {
            m37720g();
            List<C0244b> list = this.f1555t;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).f1562a == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* renamed from: b */
    public Intent m37727b(int i) {
        synchronized (this.f1554s) {
            if (this.f1557v == null) {
                return null;
            }
            m37720g();
            C0244b bVar = this.f1555t.get(i);
            ComponentName componentName = new ComponentName(bVar.f1562a.activityInfo.packageName, bVar.f1562a.activityInfo.name);
            Intent intent = new Intent(this.f1557v);
            intent.setComponent(componentName);
            if (this.f1550B != null) {
                if (this.f1550B.mo37420a(this, new Intent(intent))) {
                    return null;
                }
            }
            m37730a(new C0247e(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    /* renamed from: a */
    public void m37729a(AbstractC0248f fVar) {
        synchronized (this.f1554s) {
            this.f1550B = fVar;
        }
    }

    /* renamed from: c */
    public ResolveInfo m37726c() {
        synchronized (this.f1554s) {
            m37720g();
            if (this.f1555t.isEmpty()) {
                return null;
            }
            return this.f1555t.get(0).f1562a;
        }
    }

    /* renamed from: c */
    public void m37725c(int i) {
        synchronized (this.f1554s) {
            m37720g();
            C0244b bVar = this.f1555t.get(i);
            C0244b bVar2 = this.f1555t.get(0);
            m37730a(new C0247e(new ComponentName(bVar.f1562a.activityInfo.packageName, bVar.f1562a.activityInfo.name), System.currentTimeMillis(), bVar2 != null ? (bVar2.f1563b - bVar.f1563b) + 5.0f : 1.0f));
        }
    }

    /* renamed from: f */
    private void m37721f() {
        if (!this.f1560y) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        } else if (this.f1561z) {
            this.f1561z = false;
            if (!TextUtils.isEmpty(this.f1552k)) {
                new AsyncTaskC0249g().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f1556u), this.f1552k);
            }
        }
    }

    /* renamed from: a */
    public void m37731a(AbstractC0245c cVar) {
        synchronized (this.f1554s) {
            if (this.f1558w != cVar) {
                this.f1558w = cVar;
                if (m37719h()) {
                    notifyChanged();
                }
            }
        }
    }

    /* renamed from: d */
    public void m37723d(int i) {
        synchronized (this.f1554s) {
            if (this.f1559x != i) {
                this.f1559x = i;
                m37716k();
                if (m37719h()) {
                    notifyChanged();
                }
            }
        }
    }

    /* renamed from: d */
    public int m37724d() {
        int i;
        synchronized (this.f1554s) {
            i = this.f1559x;
        }
        return i;
    }

    /* renamed from: e */
    public int m37722e() {
        int size;
        synchronized (this.f1554s) {
            m37720g();
            size = this.f1556u.size();
        }
        return size;
    }

    /* renamed from: g */
    private void m37720g() {
        boolean i = m37718i() | m37717j();
        m37716k();
        if (i) {
            m37719h();
            notifyChanged();
        }
    }

    /* renamed from: h */
    private boolean m37719h() {
        if (this.f1558w == null || this.f1557v == null || this.f1555t.isEmpty() || this.f1556u.isEmpty()) {
            return false;
        }
        this.f1558w.mo37713a(this.f1557v, this.f1555t, Collections.unmodifiableList(this.f1556u));
        return true;
    }

    /* renamed from: i */
    private boolean m37718i() {
        if (!this.f1549A || this.f1557v == null) {
            return false;
        }
        this.f1549A = false;
        this.f1555t.clear();
        List<ResolveInfo> queryIntentActivities = this.f1551j.getPackageManager().queryIntentActivities(this.f1557v, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.f1555t.add(new C0244b(queryIntentActivities.get(i)));
        }
        return true;
    }

    /* renamed from: j */
    private boolean m37717j() {
        if (!this.f1553l || !this.f1561z || TextUtils.isEmpty(this.f1552k)) {
            return false;
        }
        this.f1553l = false;
        this.f1560y = true;
        m37715l();
        return true;
    }

    /* renamed from: a */
    private boolean m37730a(C0247e eVar) {
        boolean add = this.f1556u.add(eVar);
        if (add) {
            this.f1561z = true;
            m37716k();
            m37721f();
            m37719h();
            notifyChanged();
        }
        return add;
    }

    /* renamed from: k */
    private void m37716k() {
        int size = this.f1556u.size() - this.f1559x;
        if (size > 0) {
            this.f1561z = true;
            for (int i = 0; i < size; i++) {
                this.f1556u.remove(0);
            }
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$e */
    /* loaded from: classes.dex */
    public static final class C0247e {

        /* renamed from: a */
        public final ComponentName f1566a;

        /* renamed from: b */
        public final long f1567b;

        /* renamed from: c */
        public final float f1568c;

        public C0247e(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public C0247e(ComponentName componentName, long j, float f) {
            this.f1566a = componentName;
            this.f1567b = j;
            this.f1568c = f;
        }

        public int hashCode() {
            ComponentName componentName = this.f1566a;
            int hashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.f1567b;
            return ((((hashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.f1568c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0247e eVar = (C0247e) obj;
            ComponentName componentName = this.f1566a;
            if (componentName == null) {
                if (eVar.f1566a != null) {
                    return false;
                }
            } else if (!componentName.equals(eVar.f1566a)) {
                return false;
            }
            return this.f1567b == eVar.f1567b && Float.floatToIntBits(this.f1568c) == Float.floatToIntBits(eVar.f1568c);
        }

        public String toString() {
            return "[; activity:" + this.f1566a + "; time:" + this.f1567b + "; weight:" + new BigDecimal(this.f1568c) + "]";
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$b */
    /* loaded from: classes.dex */
    public static final class C0244b implements Comparable<C0244b> {

        /* renamed from: a */
        public final ResolveInfo f1562a;

        /* renamed from: b */
        public float f1563b;

        public C0244b(ResolveInfo resolveInfo) {
            this.f1562a = resolveInfo;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f1563b) + 31;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && Float.floatToIntBits(this.f1563b) == Float.floatToIntBits(((C0244b) obj).f1563b);
        }

        /* renamed from: a */
        public int compareTo(C0244b bVar) {
            return Float.floatToIntBits(bVar.f1563b) - Float.floatToIntBits(this.f1563b);
        }

        public String toString() {
            return "[resolveInfo:" + this.f1562a.toString() + "; weight:" + new BigDecimal(this.f1563b) + "]";
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: androidx.appcompat.widget.c$d */
    /* loaded from: classes.dex */
    private static final class C0246d implements AbstractC0245c {

        /* renamed from: a */
        private static final float f1564a = 0.95f;

        /* renamed from: b */
        private final Map<ComponentName, C0244b> f1565b = new HashMap();

        C0246d() {
        }

        @Override // androidx.appcompat.widget.ActivityChooserModel.AbstractC0245c
        /* renamed from: a */
        public void mo37713a(Intent intent, List<C0244b> list, List<C0247e> list2) {
            Map<ComponentName, C0244b> map = this.f1565b;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C0244b bVar = list.get(i);
                bVar.f1563b = 0.0f;
                map.put(new ComponentName(bVar.f1562a.activityInfo.packageName, bVar.f1562a.activityInfo.name), bVar);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                C0247e eVar = list2.get(size2);
                C0244b bVar2 = map.get(eVar.f1566a);
                if (bVar2 != null) {
                    bVar2.f1563b += eVar.f1568c * f;
                    f *= f1564a;
                }
            }
            Collections.sort(list);
        }
    }

    /* renamed from: l */
    private void m37715l() {
        FileInputStream fileInputStream;
        XmlPullParser newPullParser;
        try {
            try {
                fileInputStream = this.f1551j.openFileInput(this.f1552k);
                try {
                    try {
                        newPullParser = Xml.newPullParser();
                        newPullParser.setInput(fileInputStream, "UTF-8");
                        for (int i = 0; i != 1 && i != 2; i = newPullParser.next()) {
                        }
                    } catch (XmlPullParserException e) {
                        String str = f1535b;
                        Log.e(str, "Error reading historical recrod file: " + this.f1552k, e);
                        if (fileInputStream == null) {
                            return;
                        }
                    }
                } catch (IOException e2) {
                    String str2 = f1535b;
                    Log.e(str2, "Error reading historical recrod file: " + this.f1552k, e2);
                    if (fileInputStream == null) {
                        return;
                    }
                }
                if (f1536c.equals(newPullParser.getName())) {
                    List<C0247e> list = this.f1556u;
                    list.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            if (fileInputStream == null) {
                                return;
                            }
                        } else if (!(next == 3 || next == 4)) {
                            if (f1537d.equals(newPullParser.getName())) {
                                list.add(new C0247e(newPullParser.getAttributeValue(null, f1538e), Long.parseLong(newPullParser.getAttributeValue(null, f1539f)), Float.parseFloat(newPullParser.getAttributeValue(null, f1540g))));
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
    public final class AsyncTaskC0249g extends AsyncTask<Object, Void, Void> {
        AsyncTaskC0249g() {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserModel.AsyncTaskC0249g.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }
}
