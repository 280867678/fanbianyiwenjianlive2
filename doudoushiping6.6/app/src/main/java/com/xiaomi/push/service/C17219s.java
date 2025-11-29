package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16797ap;
import com.xiaomi.push.C17016h;
import com.xiaomi.push.EnumC17027hk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.push.service.s */
/* loaded from: classes3.dex */
public class C17219s {

    /* renamed from: b */
    private static volatile C17219s f54808b;

    /* renamed from: a */
    protected SharedPreferences f54809a;

    /* renamed from: c */
    private HashSet<AbstractRunnableC17220a> f54810c = new HashSet<>();

    /* renamed from: com.xiaomi.push.service.s$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC17220a implements Runnable {

        /* renamed from: a */
        private int f54811a;

        /* renamed from: b */
        private String f54812b;

        public AbstractRunnableC17220a(int i, String str) {
            this.f54811a = i;
            this.f54812b = str;
        }

        /* renamed from: a */
        protected abstract void mo19091a();

        public boolean equals(Object obj) {
            return (obj instanceof AbstractRunnableC17220a) && this.f54811a == ((AbstractRunnableC17220a) obj).f54811a;
        }

        public int hashCode() {
            return this.f54811a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mo19091a();
        }
    }

    private C17219s(Context context) {
        this.f54809a = context.getSharedPreferences("mipush_oc", 0);
    }

    /* renamed from: a */
    public static C17219s m19098a(Context context) {
        if (f54808b == null) {
            synchronized (C17219s.class) {
                if (f54808b == null) {
                    f54808b = new C17219s(context);
                }
            }
        }
        return f54808b;
    }

    /* renamed from: a */
    private String m19102a(int i) {
        return "normal_oc_" + i;
    }

    /* renamed from: a */
    private void m19097a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        if (pair.second instanceof Integer) {
            editor.putInt(str, ((Integer) pair.second).intValue());
        } else if (pair.second instanceof Long) {
            editor.putLong(str, ((Long) pair.second).longValue());
        } else if (pair.second instanceof String) {
            String str2 = (String) pair.second;
            if (str.equals(m19102a(EnumC17027hk.AppIsInstalledList.m20262a()))) {
                str2 = C16797ap.m21367a(str2);
            }
            editor.putString(str, str2);
        } else if (pair.second instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) pair.second).booleanValue());
        }
    }

    /* renamed from: b */
    private String m19093b(int i) {
        return "custom_oc_" + i;
    }

    /* renamed from: a */
    public int m19101a(int i, int i2) {
        try {
            String b = m19093b(i);
            if (this.f54809a.contains(b)) {
                return this.f54809a.getInt(b, 0);
            }
            String a = m19102a(i);
            return this.f54809a.contains(a) ? this.f54809a.getInt(a, 0) : i2;
        } catch (Exception e) {
            AbstractC16662c.m22023a(i + " oc int error " + e);
            return i2;
        }
    }

    /* renamed from: a */
    public String m19100a(int i, String str) {
        try {
            String b = m19093b(i);
            if (this.f54809a.contains(b)) {
                return this.f54809a.getString(b, null);
            }
            String a = m19102a(i);
            return this.f54809a.contains(a) ? this.f54809a.getString(a, null) : str;
        } catch (Exception e) {
            AbstractC16662c.m22023a(i + " oc string error " + e);
            return str;
        }
    }

    /* renamed from: a */
    public synchronized void m19103a() {
        this.f54810c.clear();
    }

    /* renamed from: a */
    public synchronized void m19096a(AbstractRunnableC17220a aVar) {
        if (!this.f54810c.contains(aVar)) {
            this.f54810c.add(aVar);
        }
    }

    /* renamed from: a */
    public void m19095a(List<Pair<Integer, Object>> list) {
        if (!C17016h.m20313a(list)) {
            SharedPreferences.Editor edit = this.f54809a.edit();
            for (Pair<Integer, Object> pair : list) {
                if (!(pair.first == null || pair.second == null)) {
                    m19097a(edit, pair, m19102a(((Integer) pair.first).intValue()));
                }
            }
            edit.commit();
        }
    }

    /* renamed from: a */
    public boolean m19099a(int i, boolean z) {
        try {
            String b = m19093b(i);
            if (this.f54809a.contains(b)) {
                return this.f54809a.getBoolean(b, false);
            }
            String a = m19102a(i);
            return this.f54809a.contains(a) ? this.f54809a.getBoolean(a, false) : z;
        } catch (Exception e) {
            AbstractC16662c.m22023a(i + " oc boolean error " + e);
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m19094b() {
        AbstractC16662c.m22015c("OC_Callback : receive new oc data");
        HashSet hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f54810c);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            AbstractRunnableC17220a aVar = (AbstractRunnableC17220a) it2.next();
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    /* renamed from: b */
    public void m19092b(List<Pair<Integer, Object>> list) {
        if (!C17016h.m20313a(list)) {
            SharedPreferences.Editor edit = this.f54809a.edit();
            for (Pair<Integer, Object> pair : list) {
                if (pair.first != null) {
                    String b = m19093b(((Integer) pair.first).intValue());
                    if (pair.second == null) {
                        edit.remove(b);
                    } else {
                        m19097a(edit, pair, b);
                    }
                }
            }
            edit.commit();
        }
    }
}
