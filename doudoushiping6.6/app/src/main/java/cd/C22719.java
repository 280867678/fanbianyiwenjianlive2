package cd;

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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̖̗̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22719 extends DataSetObservable {
    static final boolean DEBUG = false;
    static final String LOG_TAG = "̗̖̗̗̖̖";

    /* renamed from: ̗̖̗̖̗̖̙  reason: not valid java name and contains not printable characters */
    static final String f68778 = "historical-records";

    /* renamed from: ̗̖̗̖̗̙̙  reason: not valid java name and contains not printable characters */
    static final String f68779 = "historical-record";

    /* renamed from: ̗̖̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    static final String f68780 = "time";

    /* renamed from: ̗̖̗̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f68782 = -1;

    /* renamed from: ̗̙̗̗̖̙̗  reason: not valid java name and contains not printable characters */
    private static final String f68784 = ".xml";

    /* renamed from: ̗̙̗̗̖̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68785 = 5;

    /* renamed from: ̗̙̗̗̙̖̖  reason: not valid java name and contains not printable characters */
    private static final float f68786 = 1.0f;

    /* renamed from: ̗̙̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    public static final int f68787 = 50;

    /* renamed from: ̗̙̗̗̙̙̖  reason: not valid java name and contains not printable characters */
    public static final String f68788 = "activity_choser_model_history.xml";

    /* renamed from: ̗̙̗̗̙̙̗  reason: not valid java name and contains not printable characters */
    static final String f68789 = "weight";

    /* renamed from: ̗̙̗̗̙̙̙  reason: not valid java name and contains not printable characters */
    static final String f68790 = "activity";
    final Context mContext;
    private Intent mIntent;

    /* renamed from: ̗̖̗̖̗̗̙  reason: not valid java name and contains not printable characters */
    private AbstractC22727 f68793;

    /* renamed from: ̗̙̗̗̖̗̙  reason: not valid java name and contains not printable characters */
    final String f68799;

    /* renamed from: ̗̙̗̗̖̙̖  reason: not valid java name and contains not printable characters */
    private static final Object f68783 = new Object();

    /* renamed from: ̗̖̗̙̗̙̖  reason: not valid java name and contains not printable characters */
    private static final Map<String, C22719> f68781 = new HashMap();

    /* renamed from: ̗̙̗̗̙̗̙  reason: not valid java name and contains not printable characters */
    private final Object f68801 = new Object();

    /* renamed from: ̗̙̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    private final List<C22724> f68800 = new ArrayList();

    /* renamed from: ̗̖̗̖̗̙̗  reason: not valid java name and contains not printable characters */
    private final List<C22728> f68794 = new ArrayList();

    /* renamed from: ̗̙̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    private AbstractC22723 f68798 = new C22729();

    /* renamed from: ̗̖̗̖̙̙̖  reason: not valid java name and contains not printable characters */
    private int f68796 = 50;

    /* renamed from: ̗̖̗̖̙̗̖  reason: not valid java name and contains not printable characters */
    boolean f68795 = true;

    /* renamed from: ̗̖̗̖̗̖̗  reason: not valid java name and contains not printable characters */
    private boolean f68792 = false;

    /* renamed from: ̗̖̗̖̗̖̖  reason: not valid java name and contains not printable characters */
    private boolean f68791 = true;

    /* renamed from: ̗̙̗̗̖̖̙  reason: not valid java name and contains not printable characters */
    private boolean f68797 = false;

    /* renamed from: ̖ */
    public static C22719 m69160(Context context, String str) {
        C22719 r1;
        synchronized (f68783) {
            r1 = f68781.get(str);
            if (r1 == null) {
                r1 = new C22719(context, str);
                f68781.put(str, r1);
            }
        }
        return r1;
    }

    private C22719(Context context, String str) {
        this.mContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(CryptoBox.decrypt("05AD4E945875A47A"))) {
            this.f68799 = str;
            return;
        }
        this.f68799 = str + CryptoBox.decrypt("05AD4E945875A47A");
    }

    public void setIntent(Intent intent) {
        synchronized (this.f68801) {
            if (this.mIntent != intent) {
                this.mIntent = intent;
                this.f68797 = true;
                m73121();
            }
        }
    }

    public Intent getIntent() {
        Intent intent;
        synchronized (this.f68801) {
            intent = this.mIntent;
        }
        return intent;
    }

    /* renamed from: ̗̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    public int m73129() {
        int size;
        synchronized (this.f68801) {
            m73121();
            size = this.f68800.size();
        }
        return size;
    }

    /* renamed from: ̙̗̖̗  reason: not valid java name and contains not printable characters */
    public ResolveInfo m73130(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.f68801) {
            m73121();
            resolveInfo = this.f68800.get(i).resolveInfo;
        }
        return resolveInfo;
    }

    /* renamed from: ̗ */
    public int m69159(ResolveInfo resolveInfo) {
        synchronized (this.f68801) {
            m73121();
            List<C22724> list = this.f68800;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).resolveInfo == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* renamed from: ̖̗̙̖  reason: not valid java name and contains not printable characters */
    public Intent m73126(int i) {
        synchronized (this.f68801) {
            if (this.mIntent == null) {
                return null;
            }
            m73121();
            C22724 r7 = this.f68800.get(i);
            ComponentName componentName = new ComponentName(r7.resolveInfo.activityInfo.packageName, r7.resolveInfo.activityInfo.name);
            Intent intent = new Intent(this.mIntent);
            intent.setComponent(componentName);
            if (this.f68793 != null) {
                if (this.f68793.mo69148(this, new Intent(intent))) {
                    return null;
                }
            }
            m69156(new C22728(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    /* renamed from: ̗ */
    public void m69157(AbstractC22727 r2) {
        synchronized (this.f68801) {
            this.f68793 = r2;
        }
    }

    /* renamed from: ̗̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    public ResolveInfo m73128() {
        synchronized (this.f68801) {
            m73121();
            if (this.f68800.isEmpty()) {
                return null;
            }
            return this.f68800.get(0).resolveInfo;
        }
    }

    /* renamed from: ̖̗̗̙  reason: not valid java name and contains not printable characters */
    public void m73125(int i) {
        synchronized (this.f68801) {
            m73121();
            C22724 r6 = this.f68800.get(i);
            C22724 r1 = this.f68800.get(0);
            m69156(new C22728(new ComponentName(r6.resolveInfo.activityInfo.packageName, r6.resolveInfo.activityInfo.name), System.currentTimeMillis(), r1 != null ? (r1.weight - r6.weight) + 5.0f : 1.0f));
        }
    }

    /* renamed from: ̗̙̙̖̖̖  reason: not valid java name and contains not printable characters */
    private void m73123() {
        if (!this.f68792) {
            throw new IllegalStateException(CryptoBox.decrypt("A35DF22F862AF9B14C96FC87AD32223A162951A9E360A288A5D77D9522EE42AC0646444818EDE807909B1DED9DF0E89E"));
        } else if (this.f68791) {
            this.f68791 = false;
            if (!TextUtils.isEmpty(this.f68799)) {
                new AsyncTaskC22734(this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.f68794), this.f68799);
            }
        }
    }

    /* renamed from: ̗ */
    public void m69158(AbstractC22723 r3) {
        synchronized (this.f68801) {
            if (this.f68798 != r3) {
                this.f68798 = r3;
                if (m73119()) {
                    notifyChanged();
                }
            }
        }
    }

    /* renamed from: ̖̗̖̙  reason: not valid java name and contains not printable characters */
    public void m73124(int i) {
        synchronized (this.f68801) {
            if (this.f68796 != i) {
                this.f68796 = i;
                m73122();
                if (m73119()) {
                    notifyChanged();
                }
            }
        }
    }

    /* renamed from: ̗̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    public int m73127() {
        int i;
        synchronized (this.f68801) {
            i = this.f68796;
        }
        return i;
    }

    public int getHistorySize() {
        int size;
        synchronized (this.f68801) {
            m73121();
            size = this.f68794.size();
        }
        return size;
    }

    /* renamed from: ̗̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    private void m73121() {
        boolean z = m73120() | m73117();
        m73122();
        if (z) {
            m73119();
            notifyChanged();
        }
    }

    /* renamed from: ̗̖̙̖̙̖  reason: not valid java name and contains not printable characters */
    private boolean m73119() {
        if (this.f68798 == null || this.mIntent == null || this.f68800.isEmpty() || this.f68794.isEmpty()) {
            return false;
        }
        this.f68798.mo69147(this.mIntent, this.f68800, Collections.unmodifiableList(this.f68794));
        return true;
    }

    /* renamed from: ̗̖̙̙̗̙  reason: not valid java name and contains not printable characters */
    private boolean m73120() {
        if (!this.f68797 || this.mIntent == null) {
            return false;
        }
        this.f68797 = false;
        this.f68800.clear();
        List<ResolveInfo> queryIntentActivities = this.mContext.getPackageManager().queryIntentActivities(this.mIntent, 0);
        int size = queryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.f68800.add(new C22724(queryIntentActivities.get(i)));
        }
        return true;
    }

    /* renamed from: ̗̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    private boolean m73117() {
        if (!this.f68795 || !this.f68791 || TextUtils.isEmpty(this.f68799)) {
            return false;
        }
        this.f68795 = false;
        this.f68792 = true;
        m73118();
        return true;
    }

    /* renamed from: ̗ */
    private boolean m69156(C22728 r2) {
        boolean add = this.f68794.add(r2);
        if (add) {
            this.f68791 = true;
            m73122();
            m73123();
            m73119();
            notifyChanged();
        }
        return add;
    }

    /* renamed from: ̗̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    private void m73122() {
        int size = this.f68794.size() - this.f68796;
        if (size > 0) {
            this.f68791 = true;
            for (int i = 0; i < size; i++) {
                this.f68794.remove(0);
            }
        }
    }

    /* renamed from: ̗̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    private void m73118() {
        FileInputStream fileInputStream;
        XmlPullParser newPullParser;
        try {
            try {
                fileInputStream = this.mContext.openFileInput(this.f68799);
                try {
                    try {
                        newPullParser = Xml.newPullParser();
                        newPullParser.setInput(fileInputStream, CryptoBox.decrypt("20CDEC9616F5F551"));
                        for (int i = 0; i != 1 && i != 2; i = newPullParser.next()) {
                        }
                    } catch (IOException e) {
                        String str = LOG_TAG;
                        Log.e(str, CryptoBox.decrypt("19FF470FDCD4F94D4120DCCD203FF74A78A908D793BF2AF559EDDFB3CBC92B3C30600CDB55520AC2") + this.f68799, e);
                        if (fileInputStream == null) {
                            return;
                        }
                    }
                } catch (XmlPullParserException e2) {
                    String str2 = LOG_TAG;
                    Log.e(str2, CryptoBox.decrypt("19FF470FDCD4F94D4120DCCD203FF74A78A908D793BF2AF559EDDFB3CBC92B3C30600CDB55520AC2") + this.f68799, e2);
                    if (fileInputStream == null) {
                        return;
                    }
                }
                if (CryptoBox.decrypt("F809528942B336C1FBBFD488A5E8BD6CFC8F5D6128FCECA7").equals(newPullParser.getName())) {
                    List<C22728> list = this.f68794;
                    list.clear();
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            if (fileInputStream == null) {
                                return;
                            }
                        } else if (!(next == 3 || next == 4)) {
                            if (CryptoBox.decrypt("F809528942B336C1FBBFD488A5E8BD6C1801EA4D212D8E2F").equals(newPullParser.getName())) {
                                list.add(new C22728(newPullParser.getAttributeValue(null, CryptoBox.decrypt("97745B701803821FC4DAA84E293D44EE")), Long.parseLong(newPullParser.getAttributeValue(null, CryptoBox.decrypt("333E1FA403857E51"))), Float.parseFloat(newPullParser.getAttributeValue(null, CryptoBox.decrypt("9292FA5167968D90")))));
                            } else {
                                throw new XmlPullParserException(CryptoBox.decrypt("7FBA548556EC27271CB3E225B63684220B45AB63F8E97CE46645B472580188F8CEEB5C4403C6798F"));
                            }
                        }
                    }
                } else {
                    throw new XmlPullParserException(CryptoBox.decrypt("7FBA548556EC27271CB3E225B6368422F8376616160DE93DBFB0C1A61BCE0EB96C707BD60523BF2070B0B5EDF741B842101E7F32C77EF18D32FD564A93BE9626"));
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
}
