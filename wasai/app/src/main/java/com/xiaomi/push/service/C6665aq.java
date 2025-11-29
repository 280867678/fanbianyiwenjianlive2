package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6297ad;
import com.xiaomi.push.C6344bj;
import com.xiaomi.push.EnumC6549hk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.push.service.aq */
/* loaded from: classes2.dex */
public class C6665aq {

    /* renamed from: a */
    private static volatile C6665aq f25878a;

    /* renamed from: a */
    protected SharedPreferences f25879a;

    /* renamed from: a */
    private HashSet<AbstractRunnableC6666a> f25880a = new HashSet<>();

    /* renamed from: com.xiaomi.push.service.aq$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC6666a implements Runnable {
        private String mDescription;
        private int mId;

        public AbstractRunnableC6666a(int i, String str) {
            this.mId = i;
            this.mDescription = str;
        }

        public boolean equals(Object obj) {
            return (obj instanceof AbstractRunnableC6666a) && this.mId == ((AbstractRunnableC6666a) obj).mId;
        }

        public int hashCode() {
            return this.mId;
        }

        protected abstract void onCallback();

        @Override // java.lang.Runnable
        public final void run() {
            onCallback();
        }
    }

    private C6665aq(Context context) {
        this.f25879a = context.getSharedPreferences("mipush_oc", 0);
    }

    /* renamed from: a */
    public static C6665aq m676a(Context context) {
        if (f25878a == null) {
            synchronized (C6665aq.class) {
                if (f25878a == null) {
                    f25878a = new C6665aq(context);
                }
            }
        }
        return f25878a;
    }

    /* renamed from: a */
    private String m680a(int i) {
        return "normal_oc_" + i;
    }

    /* renamed from: a */
    private void m675a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        if (pair.second instanceof Integer) {
            editor.putInt(str, ((Integer) pair.second).intValue());
        } else if (pair.second instanceof Long) {
            editor.putLong(str, ((Long) pair.second).longValue());
        } else if (pair.second instanceof String) {
            String str2 = (String) pair.second;
            if (str.equals(m680a(EnumC6549hk.AppIsInstalledList.m1596a()))) {
                str2 = C6344bj.m2534a(str2);
            }
            editor.putString(str, str2);
        } else if (pair.second instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) pair.second).booleanValue());
        }
    }

    /* renamed from: b */
    private String m671b(int i) {
        return "custom_oc_" + i;
    }

    /* renamed from: a */
    public int m679a(int i, int i2) {
        try {
            String b = m671b(i);
            if (this.f25879a.contains(b)) {
                return this.f25879a.getInt(b, 0);
            }
            String a = m680a(i);
            return this.f25879a.contains(a) ? this.f25879a.getInt(a, 0) : i2;
        } catch (Exception e) {
            AbstractC6188c.m3173a(i + " oc int error " + e);
            return i2;
        }
    }

    /* renamed from: a */
    public String m678a(int i, String str) {
        try {
            String b = m671b(i);
            if (this.f25879a.contains(b)) {
                return this.f25879a.getString(b, null);
            }
            String a = m680a(i);
            return this.f25879a.contains(a) ? this.f25879a.getString(a, null) : str;
        } catch (Exception e) {
            AbstractC6188c.m3173a(i + " oc string error " + e);
            return str;
        }
    }

    /* renamed from: a */
    public synchronized void m681a() {
        this.f25880a.clear();
    }

    /* renamed from: a */
    public synchronized void m674a(AbstractRunnableC6666a aVar) {
        if (!this.f25880a.contains(aVar)) {
            this.f25880a.add(aVar);
        }
    }

    /* renamed from: a */
    public void m673a(List<Pair<Integer, Object>> list) {
        if (!C6297ad.m2694a(list)) {
            SharedPreferences.Editor edit = this.f25879a.edit();
            for (Pair<Integer, Object> pair : list) {
                if (!(pair.first == null || pair.second == null)) {
                    m675a(edit, pair, m680a(((Integer) pair.first).intValue()));
                }
            }
            edit.commit();
        }
    }

    /* renamed from: a */
    public boolean m677a(int i, boolean z) {
        try {
            String b = m671b(i);
            if (this.f25879a.contains(b)) {
                return this.f25879a.getBoolean(b, false);
            }
            String a = m680a(i);
            return this.f25879a.contains(a) ? this.f25879a.getBoolean(a, false) : z;
        } catch (Exception e) {
            AbstractC6188c.m3173a(i + " oc boolean error " + e);
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m672b() {
        AbstractC6188c.m3165c("OC_Callback : receive new oc data");
        HashSet hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f25880a);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            AbstractRunnableC6666a aVar = (AbstractRunnableC6666a) it2.next();
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    /* renamed from: b */
    public void m670b(List<Pair<Integer, Object>> list) {
        if (!C6297ad.m2694a(list)) {
            SharedPreferences.Editor edit = this.f25879a.edit();
            for (Pair<Integer, Object> pair : list) {
                if (pair.first != null) {
                    String b = m671b(((Integer) pair.first).intValue());
                    if (pair.second == null) {
                        edit.remove(b);
                    } else {
                        m675a(edit, pair, b);
                    }
                }
            }
            edit.commit();
        }
    }
}
