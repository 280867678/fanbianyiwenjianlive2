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
import com.lody.virtual.client.ipc.ServiceManagerNative;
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

/* loaded from: classes.dex */
public class ActivityChooserModel extends DataSetObservable {

    /* renamed from: a */
    public static final String f893a = "ActivityChooserModel";

    /* renamed from: b */
    public static final Object f894b = new Object();

    /* renamed from: c */
    public static final Map<String, ActivityChooserModel> f895c = new HashMap();

    /* renamed from: g */
    public final Context f899g;

    /* renamed from: h */
    public final String f900h;

    /* renamed from: i */
    public Intent f901i;

    /* renamed from: p */
    public OnChooseActivityListener f908p;

    /* renamed from: d */
    public final Object f896d = new Object();

    /* renamed from: e */
    public final List<ActivityResolveInfo> f897e = new ArrayList();

    /* renamed from: f */
    public final List<HistoricalRecord> f898f = new ArrayList();

    /* renamed from: j */
    public ActivitySorter f902j = new DefaultSorter();

    /* renamed from: k */
    public int f903k = 50;

    /* renamed from: l */
    public boolean f904l = true;

    /* renamed from: m */
    public boolean f905m = false;

    /* renamed from: n */
    public boolean f906n = true;

    /* renamed from: o */
    public boolean f907o = false;

    /* loaded from: classes.dex */
    public interface ActivityChooserModelClient {
    }

    /* loaded from: classes.dex */
    public static final class ActivityResolveInfo implements Comparable<ActivityResolveInfo> {

        /* renamed from: a */
        public final ResolveInfo f909a;

        /* renamed from: b */
        public float f910b;

        public ActivityResolveInfo(ResolveInfo resolveInfo) {
            this.f909a = resolveInfo;
        }

        /* renamed from: a */
        public int compareTo(ActivityResolveInfo activityResolveInfo) {
            return Float.floatToIntBits(activityResolveInfo.f910b) - Float.floatToIntBits(this.f910b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && ActivityResolveInfo.class == obj.getClass() && Float.floatToIntBits(this.f910b) == Float.floatToIntBits(((ActivityResolveInfo) obj).f910b);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f910b) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.f909a.toString() + "; weight:" + new BigDecimal(this.f910b) + "]";
        }
    }

    /* loaded from: classes.dex */
    public interface ActivitySorter {
        /* renamed from: a */
        void mo42101a(Intent intent, List<ActivityResolveInfo> list, List<HistoricalRecord> list2);
    }

    /* loaded from: classes.dex */
    private static final class DefaultSorter implements ActivitySorter {

        /* renamed from: a */
        public final Map<ComponentName, ActivityResolveInfo> f911a = new HashMap();

        @Override // androidx.appcompat.widget.ActivityChooserModel.ActivitySorter
        /* renamed from: a */
        public void mo42101a(Intent intent, List<ActivityResolveInfo> list, List<HistoricalRecord> list2) {
            Map<ComponentName, ActivityResolveInfo> map = this.f911a;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ActivityResolveInfo activityResolveInfo = list.get(i);
                activityResolveInfo.f910b = 0.0f;
                map.put(new ComponentName(activityResolveInfo.f909a.activityInfo.packageName, activityResolveInfo.f909a.activityInfo.name), activityResolveInfo);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                HistoricalRecord historicalRecord = list2.get(size2);
                ActivityResolveInfo activityResolveInfo2 = map.get(historicalRecord.f912a);
                if (activityResolveInfo2 != null) {
                    activityResolveInfo2.f910b += historicalRecord.f914c * f;
                    f *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    /* loaded from: classes.dex */
    public static final class HistoricalRecord {

        /* renamed from: a */
        public final ComponentName f912a;

        /* renamed from: b */
        public final long f913b;

        /* renamed from: c */
        public final float f914c;

        public HistoricalRecord(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || HistoricalRecord.class != obj.getClass()) {
                return false;
            }
            HistoricalRecord historicalRecord = (HistoricalRecord) obj;
            ComponentName componentName = this.f912a;
            if (componentName == null) {
                if (historicalRecord.f912a != null) {
                    return false;
                }
            } else if (!componentName.equals(historicalRecord.f912a)) {
                return false;
            }
            return this.f913b == historicalRecord.f913b && Float.floatToIntBits(this.f914c) == Float.floatToIntBits(historicalRecord.f914c);
        }

        public int hashCode() {
            ComponentName componentName = this.f912a;
            int hashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.f913b;
            return ((((hashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.f914c);
        }

        public String toString() {
            return "[; activity:" + this.f912a + "; time:" + this.f913b + "; weight:" + new BigDecimal(this.f914c) + "]";
        }

        public HistoricalRecord(ComponentName componentName, long j, float f) {
            this.f912a = componentName;
            this.f913b = j;
            this.f914c = f;
        }
    }

    /* loaded from: classes.dex */
    public interface OnChooseActivityListener {
        /* renamed from: a */
        boolean mo41731a(ActivityChooserModel activityChooserModel, Intent intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class PersistHistoryAsyncTask extends AsyncTask<Object, Void, Void> {
        public PersistHistoryAsyncTask() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x006d, code lost:
            if (r15 != null) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x006f, code lost:
            r15.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0092, code lost:
            if (r15 == null) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b2, code lost:
            if (r15 == null) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00d2, code lost:
            if (r15 == null) goto L25;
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserModel.PersistHistoryAsyncTask.doInBackground(java.lang.Object[]):java.lang.Void");
        }
    }

    public ActivityChooserModel(Context context, String str) {
        this.f899g = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(".xml")) {
            this.f900h = str;
            return;
        }
        this.f900h = str + ".xml";
    }

    /* renamed from: a */
    public static ActivityChooserModel m42116a(Context context, String str) {
        ActivityChooserModel activityChooserModel;
        synchronized (f894b) {
            activityChooserModel = f895c.get(str);
            if (activityChooserModel == null) {
                activityChooserModel = new ActivityChooserModel(context, str);
                f895c.put(str, activityChooserModel);
            }
        }
        return activityChooserModel;
    }

    /* renamed from: b */
    public int m42113b() {
        int size;
        synchronized (this.f896d) {
            m42118a();
            size = this.f897e.size();
        }
        return size;
    }

    /* renamed from: c */
    public ResolveInfo m42111c() {
        synchronized (this.f896d) {
            m42118a();
            if (this.f897e.isEmpty()) {
                return null;
            }
            return this.f897e.get(0).f909a;
        }
    }

    /* renamed from: d */
    public int m42109d() {
        int size;
        synchronized (this.f896d) {
            m42118a();
            size = this.f898f.size();
        }
        return size;
    }

    /* renamed from: e */
    public final boolean m42108e() {
        if (!this.f907o || this.f901i == null) {
            return false;
        }
        this.f907o = false;
        this.f897e.clear();
        List<ResolveInfo> queryIntentActivities = this.f899g.getPackageManager().queryIntentActivities(this.f901i, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.f897e.add(new ActivityResolveInfo(queryIntentActivities.get(i)));
        }
        return true;
    }

    /* renamed from: f */
    public final void m42107f() {
        if (!this.f905m) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        } else if (this.f906n) {
            this.f906n = false;
            if (!TextUtils.isEmpty(this.f900h)) {
                new PersistHistoryAsyncTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f898f), this.f900h);
            }
        }
    }

    /* renamed from: g */
    public final void m42106g() {
        int size = this.f898f.size() - this.f903k;
        if (size > 0) {
            this.f906n = true;
            for (int i = 0; i < size; i++) {
                this.f898f.remove(0);
            }
        }
    }

    /* renamed from: h */
    public final boolean m42105h() {
        if (!this.f904l || !this.f906n || TextUtils.isEmpty(this.f900h)) {
            return false;
        }
        this.f904l = false;
        this.f905m = true;
        m42104i();
        return true;
    }

    /* renamed from: i */
    public final void m42104i() {
        FileInputStream fileInputStream;
        XmlPullParser newPullParser;
        try {
            try {
                fileInputStream = this.f899g.openFileInput(this.f900h);
                try {
                    try {
                        newPullParser = Xml.newPullParser();
                        newPullParser.setInput(fileInputStream, "UTF-8");
                        for (int i = 0; i != 1 && i != 2; i = newPullParser.next()) {
                        }
                    } catch (IOException e) {
                        String str = f893a;
                        Log.e(str, "Error reading historical recrod file: " + this.f900h, e);
                        if (fileInputStream == null) {
                            return;
                        }
                    }
                } catch (XmlPullParserException e2) {
                    String str2 = f893a;
                    Log.e(str2, "Error reading historical recrod file: " + this.f900h, e2);
                    if (fileInputStream == null) {
                        return;
                    }
                }
                if ("historical-records".equals(newPullParser.getName())) {
                    List<HistoricalRecord> list = this.f898f;
                    list.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            if (fileInputStream == null) {
                                return;
                            }
                        } else if (!(next == 3 || next == 4)) {
                            if ("historical-record".equals(newPullParser.getName())) {
                                list.add(new HistoricalRecord(newPullParser.getAttributeValue(null, ServiceManagerNative.ACTIVITY), Long.parseLong(newPullParser.getAttributeValue(null, "time")), Float.parseFloat(newPullParser.getAttributeValue(null, "weight"))));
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

    /* renamed from: j */
    public final boolean m42103j() {
        if (this.f902j == null || this.f901i == null || this.f897e.isEmpty() || this.f898f.isEmpty()) {
            return false;
        }
        this.f902j.mo42101a(this.f901i, this.f897e, Collections.unmodifiableList(this.f898f));
        return true;
    }

    /* renamed from: b */
    public ResolveInfo m42112b(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.f896d) {
            m42118a();
            resolveInfo = this.f897e.get(i).f909a;
        }
        return resolveInfo;
    }

    /* renamed from: c */
    public void m42110c(int i) {
        synchronized (this.f896d) {
            m42118a();
            ActivityResolveInfo activityResolveInfo = this.f897e.get(i);
            ActivityResolveInfo activityResolveInfo2 = this.f897e.get(0);
            m42114a(new HistoricalRecord(new ComponentName(activityResolveInfo.f909a.activityInfo.packageName, activityResolveInfo.f909a.activityInfo.name), System.currentTimeMillis(), activityResolveInfo2 != null ? (activityResolveInfo2.f910b - activityResolveInfo.f910b) + 5.0f : 1.0f));
        }
    }

    /* renamed from: a */
    public int m42115a(ResolveInfo resolveInfo) {
        synchronized (this.f896d) {
            m42118a();
            List<ActivityResolveInfo> list = this.f897e;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).f909a == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* renamed from: a */
    public Intent m42117a(int i) {
        synchronized (this.f896d) {
            if (this.f901i == null) {
                return null;
            }
            m42118a();
            ActivityResolveInfo activityResolveInfo = this.f897e.get(i);
            ComponentName componentName = new ComponentName(activityResolveInfo.f909a.activityInfo.packageName, activityResolveInfo.f909a.activityInfo.name);
            Intent intent = new Intent(this.f901i);
            intent.setComponent(componentName);
            if (this.f908p != null) {
                if (this.f908p.mo41731a(this, new Intent(intent))) {
                    return null;
                }
            }
            m42114a(new HistoricalRecord(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    /* renamed from: a */
    public final void m42118a() {
        boolean e = m42108e() | m42105h();
        m42106g();
        if (e) {
            m42103j();
            notifyChanged();
        }
    }

    /* renamed from: a */
    public final boolean m42114a(HistoricalRecord historicalRecord) {
        boolean add = this.f898f.add(historicalRecord);
        if (add) {
            this.f906n = true;
            m42106g();
            m42107f();
            m42103j();
            notifyChanged();
        }
        return add;
    }
}
