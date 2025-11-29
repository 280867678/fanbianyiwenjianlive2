package android.support.p036v7.widget;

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
/* renamed from: android.support.v7.widget.d */
/* loaded from: classes.dex */
public class ActivityChooserModel extends DataSetObservable {

    /* renamed from: a */
    static final String f4223a = "d";

    /* renamed from: e */
    private static final Object f4224e = new Object();

    /* renamed from: f */
    private static final Map<String, ActivityChooserModel> f4225f = new HashMap();

    /* renamed from: b */
    final Context f4226b;

    /* renamed from: c */
    final String f4227c;

    /* renamed from: d */
    boolean f4228d;

    /* renamed from: g */
    private final Object f4229g;

    /* renamed from: h */
    private final List<C0784a> f4230h;

    /* renamed from: i */
    private final List<C0786c> f4231i;

    /* renamed from: j */
    private Intent f4232j;

    /* renamed from: k */
    private AbstractC0785b f4233k;

    /* renamed from: l */
    private int f4234l;

    /* renamed from: m */
    private boolean f4235m;

    /* renamed from: n */
    private boolean f4236n;

    /* renamed from: o */
    private boolean f4237o;

    /* renamed from: p */
    private AbstractC0787d f4238p;

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: android.support.v7.widget.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC0785b {
        /* renamed from: a */
        void m21837a(Intent intent, List<C0784a> list, List<C0786c> list2);
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: android.support.v7.widget.d$d */
    /* loaded from: classes.dex */
    public interface AbstractC0787d {
        /* renamed from: a */
        boolean m21836a(ActivityChooserModel dVar, Intent intent);
    }

    /* renamed from: a */
    public int m21852a() {
        int size;
        synchronized (this.f4229g) {
            m21844d();
            size = this.f4230h.size();
        }
        return size;
    }

    /* renamed from: a */
    public ResolveInfo m21851a(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.f4229g) {
            m21844d();
            resolveInfo = this.f4230h.get(i).f4239a;
        }
        return resolveInfo;
    }

    /* renamed from: a */
    public int m21850a(ResolveInfo resolveInfo) {
        synchronized (this.f4229g) {
            m21844d();
            List<C0784a> list = this.f4230h;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).f4239a == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* renamed from: b */
    public Intent m21847b(int i) {
        synchronized (this.f4229g) {
            if (this.f4232j == null) {
                return null;
            }
            m21844d();
            C0784a aVar = this.f4230h.get(i);
            ComponentName componentName = new ComponentName(aVar.f4239a.activityInfo.packageName, aVar.f4239a.activityInfo.name);
            Intent intent = new Intent(this.f4232j);
            intent.setComponent(componentName);
            if (this.f4238p != null) {
                if (this.f4238p.m21836a(this, new Intent(intent))) {
                    return null;
                }
            }
            m21849a(new C0786c(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    /* renamed from: b */
    public ResolveInfo m21848b() {
        synchronized (this.f4229g) {
            m21844d();
            if (this.f4230h.isEmpty()) {
                return null;
            }
            return this.f4230h.get(0).f4239a;
        }
    }

    /* renamed from: c */
    public void m21845c(int i) {
        synchronized (this.f4229g) {
            m21844d();
            C0784a aVar = this.f4230h.get(i);
            C0784a aVar2 = this.f4230h.get(0);
            m21849a(new C0786c(new ComponentName(aVar.f4239a.activityInfo.packageName, aVar.f4239a.activityInfo.name), System.currentTimeMillis(), aVar2 != null ? (aVar2.f4240b - aVar.f4240b) + 5.0f : 1.0f));
        }
    }

    /* renamed from: c */
    private void m21846c() {
        if (!this.f4235m) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        } else if (this.f4236n) {
            this.f4236n = false;
            if (!TextUtils.isEmpty(this.f4227c)) {
                new AsyncTaskC0788e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f4231i), this.f4227c);
            }
        }
    }

    /* renamed from: d */
    private void m21844d() {
        boolean f = m21842f() | m21841g();
        m21840h();
        if (f) {
            m21843e();
            notifyChanged();
        }
    }

    /* renamed from: e */
    private boolean m21843e() {
        if (this.f4233k == null || this.f4232j == null || this.f4230h.isEmpty() || this.f4231i.isEmpty()) {
            return false;
        }
        this.f4233k.m21837a(this.f4232j, this.f4230h, Collections.unmodifiableList(this.f4231i));
        return true;
    }

    /* renamed from: f */
    private boolean m21842f() {
        if (!this.f4237o || this.f4232j == null) {
            return false;
        }
        this.f4237o = false;
        this.f4230h.clear();
        List<ResolveInfo> queryIntentActivities = this.f4226b.getPackageManager().queryIntentActivities(this.f4232j, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.f4230h.add(new C0784a(queryIntentActivities.get(i)));
        }
        return true;
    }

    /* renamed from: g */
    private boolean m21841g() {
        if (!this.f4228d || !this.f4236n || TextUtils.isEmpty(this.f4227c)) {
            return false;
        }
        this.f4228d = false;
        this.f4235m = true;
        m21839i();
        return true;
    }

    /* renamed from: a */
    private boolean m21849a(C0786c cVar) {
        boolean add = this.f4231i.add(cVar);
        if (add) {
            this.f4236n = true;
            m21840h();
            m21846c();
            m21843e();
            notifyChanged();
        }
        return add;
    }

    /* renamed from: h */
    private void m21840h() {
        int size = this.f4231i.size() - this.f4234l;
        if (size > 0) {
            this.f4236n = true;
            for (int i = 0; i < size; i++) {
                this.f4231i.remove(0);
            }
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: android.support.v7.widget.d$c */
    /* loaded from: classes.dex */
    public static final class C0786c {

        /* renamed from: a */
        public final ComponentName f4241a;

        /* renamed from: b */
        public final long f4242b;

        /* renamed from: c */
        public final float f4243c;

        public C0786c(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public C0786c(ComponentName componentName, long j, float f) {
            this.f4241a = componentName;
            this.f4242b = j;
            this.f4243c = f;
        }

        public int hashCode() {
            ComponentName componentName = this.f4241a;
            int hashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.f4242b;
            return ((((hashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.f4243c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0786c cVar = (C0786c) obj;
            ComponentName componentName = this.f4241a;
            if (componentName == null) {
                if (cVar.f4241a != null) {
                    return false;
                }
            } else if (!componentName.equals(cVar.f4241a)) {
                return false;
            }
            return this.f4242b == cVar.f4242b && Float.floatToIntBits(this.f4243c) == Float.floatToIntBits(cVar.f4243c);
        }

        public String toString() {
            return "[; activity:" + this.f4241a + "; time:" + this.f4242b + "; weight:" + new BigDecimal(this.f4243c) + "]";
        }
    }

    /* compiled from: ActivityChooserModel.java */
    /* renamed from: android.support.v7.widget.d$a */
    /* loaded from: classes.dex */
    public static final class C0784a implements Comparable<C0784a> {

        /* renamed from: a */
        public final ResolveInfo f4239a;

        /* renamed from: b */
        public float f4240b;

        public C0784a(ResolveInfo resolveInfo) {
            this.f4239a = resolveInfo;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f4240b) + 31;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && Float.floatToIntBits(this.f4240b) == Float.floatToIntBits(((C0784a) obj).f4240b);
        }

        /* renamed from: a */
        public int compareTo(C0784a aVar) {
            return Float.floatToIntBits(aVar.f4240b) - Float.floatToIntBits(this.f4240b);
        }

        public String toString() {
            return "[resolveInfo:" + this.f4239a.toString() + "; weight:" + new BigDecimal(this.f4240b) + "]";
        }
    }

    /* renamed from: i */
    private void m21839i() {
        FileInputStream fileInputStream;
        XmlPullParser newPullParser;
        try {
            try {
                fileInputStream = this.f4226b.openFileInput(this.f4227c);
                try {
                    try {
                        newPullParser = Xml.newPullParser();
                        newPullParser.setInput(fileInputStream, "UTF-8");
                        for (int i = 0; i != 1 && i != 2; i = newPullParser.next()) {
                        }
                    } catch (XmlPullParserException e) {
                        String str = f4223a;
                        Log.e(str, "Error reading historical recrod file: " + this.f4227c, e);
                        if (fileInputStream == null) {
                            return;
                        }
                    }
                } catch (IOException e2) {
                    String str2 = f4223a;
                    Log.e(str2, "Error reading historical recrod file: " + this.f4227c, e2);
                    if (fileInputStream == null) {
                        return;
                    }
                }
                if ("historical-records".equals(newPullParser.getName())) {
                    List<C0786c> list = this.f4231i;
                    list.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            if (fileInputStream == null) {
                                return;
                            }
                        } else if (!(next == 3 || next == 4)) {
                            if ("historical-record".equals(newPullParser.getName())) {
                                list.add(new C0786c(newPullParser.getAttributeValue(null, "activity"), Long.parseLong(newPullParser.getAttributeValue(null, "time")), Float.parseFloat(newPullParser.getAttributeValue(null, "weight"))));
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
    /* renamed from: android.support.v7.widget.d$e */
    /* loaded from: classes.dex */
    public final class AsyncTaskC0788e extends AsyncTask<Object, Void, Void> {
        AsyncTaskC0788e() {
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
            throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.ActivityChooserModel.AsyncTaskC0788e.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }
}
