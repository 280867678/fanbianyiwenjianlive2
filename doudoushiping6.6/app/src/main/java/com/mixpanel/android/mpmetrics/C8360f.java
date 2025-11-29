package com.mixpanel.android.mpmetrics;

import android.content.Context;
import com.mixpanel.android.mpmetrics.C8341a;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.viewcrawler.AbstractC8465i;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.mpmetrics.f */
/* loaded from: classes3.dex */
public class C8360f {

    /* renamed from: i */
    private static final Set<Integer> f26960i = new HashSet();

    /* renamed from: m */
    private static final String f26961m = "MixpanelAPI.DecideUpdts";

    /* renamed from: b */
    private final String f26963b;

    /* renamed from: c */
    private final Set<Integer> f26964c;

    /* renamed from: f */
    private final AbstractC8361a f26967f;

    /* renamed from: g */
    private final AbstractC8465i f26968g;

    /* renamed from: j */
    private Boolean f26970j;

    /* renamed from: k */
    private Context f26971k;

    /* renamed from: a */
    private String f26962a = null;

    /* renamed from: d */
    private final List<InAppNotification> f26965d = new LinkedList();

    /* renamed from: e */
    private final List<InAppNotification> f26966e = new LinkedList();

    /* renamed from: h */
    private JSONArray f26969h = null;

    /* renamed from: l */
    private Set<String> f26972l = new HashSet();

    /* renamed from: com.mixpanel.android.mpmetrics.f$a */
    /* loaded from: classes3.dex */
    public interface AbstractC8361a {
        /* renamed from: a */
        void mo42616a();
    }

    public C8360f(Context context, String str, AbstractC8361a aVar, AbstractC8465i iVar, HashSet<Integer> hashSet) {
        this.f26971k = context;
        this.f26963b = str;
        this.f26967f = aVar;
        this.f26968g = iVar;
        this.f26964c = new HashSet(hashSet);
    }

    /* renamed from: a */
    public String m42822a() {
        return this.f26963b;
    }

    /* renamed from: a */
    public synchronized void m42818a(String str) {
        if (this.f26962a == null || !this.f26962a.equals(str)) {
            this.f26965d.clear();
        }
        this.f26962a = str;
    }

    /* renamed from: b */
    public synchronized String m42815b() {
        return this.f26962a;
    }

    /* renamed from: a */
    public synchronized void m42817a(List<InAppNotification> list, List<InAppNotification> list2, JSONArray jSONArray, JSONArray jSONArray2, boolean z, JSONArray jSONArray3) {
        boolean z2;
        int length = jSONArray2.length();
        this.f26968g.mo42315b(jSONArray);
        boolean z3 = false;
        for (InAppNotification inAppNotification : list) {
            int c = inAppNotification.m43040c();
            if (!this.f26964c.contains(Integer.valueOf(c))) {
                this.f26964c.add(Integer.valueOf(c));
                this.f26965d.add(inAppNotification);
                z3 = true;
            }
        }
        for (InAppNotification inAppNotification2 : list2) {
            int c2 = inAppNotification2.m43040c();
            if (!this.f26964c.contains(Integer.valueOf(c2))) {
                this.f26964c.add(Integer.valueOf(c2));
                this.f26966e.add(inAppNotification2);
                z3 = true;
            }
        }
        this.f26969h = jSONArray2;
        int i = 0;
        while (true) {
            if (i >= length) {
                z2 = false;
                break;
            }
            try {
            } catch (JSONException e) {
                C8435f.m42384e(f26961m, "Could not convert variants[" + i + "] into a JSONObject while comparing the new variants", e);
            }
            if (!f26960i.contains(Integer.valueOf(jSONArray2.getJSONObject(i).getInt("id")))) {
                z2 = true;
                z3 = true;
                break;
            }
            i++;
        }
        if (z2 && this.f26969h != null) {
            f26960i.clear();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    f26960i.add(Integer.valueOf(this.f26969h.getJSONObject(i2).getInt("id")));
                } catch (JSONException e2) {
                    C8435f.m42384e(f26961m, "Could not convert variants[" + i2 + "] into a JSONObject while updating the map", e2);
                }
            }
        }
        if (length == 0) {
            this.f26969h = new JSONArray();
            if (f26960i.size() > 0) {
                f26960i.clear();
                z3 = true;
            }
        }
        this.f26968g.mo42318a(this.f26969h);
        if (this.f26970j == null && !z) {
            MPDbAdapter.m43025a(this.f26971k).m43022a(this.f26963b);
        }
        this.f26970j = Boolean.valueOf(z);
        if (jSONArray3 != null) {
            try {
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                    hashSet.add(jSONArray3.getString(i3));
                }
                if (!this.f26972l.equals(hashSet)) {
                    this.f26972l = hashSet;
                    z3 = true;
                }
            } catch (JSONException e3) {
                C8435f.m42384e(f26961m, "Got an integration id from " + jSONArray3.toString() + " that wasn't an int", e3);
            }
        }
        C8435f.m42394a(f26961m, "New Decide content has become available. " + list.size() + " notifications and " + jSONArray2.length() + " experiments have been added.");
        if (z3 && this.f26967f != null) {
            this.f26967f.mo42616a();
        }
    }

    /* renamed from: c */
    public synchronized JSONArray m42814c() {
        return this.f26969h;
    }

    /* renamed from: a */
    public synchronized InAppNotification m42816a(boolean z) {
        if (this.f26965d.isEmpty()) {
            C8435f.m42394a(f26961m, "No unseen notifications exist, none will be returned.");
            return null;
        }
        InAppNotification remove = this.f26965d.remove(0);
        if (z) {
            this.f26965d.add(remove);
        } else {
            C8435f.m42394a(f26961m, "Recording notification " + remove + " as seen.");
        }
        return remove;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
        r3.f26965d.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        r0 = r3.f26965d.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
        if (r5 != false) goto L12;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.mixpanel.android.mpmetrics.InAppNotification m42821a(int r4, boolean r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            r1 = 0
        L3:
            java.util.List<com.mixpanel.android.mpmetrics.InAppNotification> r2 = r3.f26965d     // Catch: java.lang.Throwable -> L2f
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L2f
            if (r1 >= r2) goto L2d
            java.util.List<com.mixpanel.android.mpmetrics.InAppNotification> r2 = r3.f26965d     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L2f
            com.mixpanel.android.mpmetrics.InAppNotification r2 = (com.mixpanel.android.mpmetrics.InAppNotification) r2     // Catch: java.lang.Throwable -> L2f
            int r2 = r2.m43040c()     // Catch: java.lang.Throwable -> L2f
            if (r2 != r4) goto L2a
            java.util.List<com.mixpanel.android.mpmetrics.InAppNotification> r4 = r3.f26965d     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.Throwable -> L2f
            r0 = r4
            com.mixpanel.android.mpmetrics.InAppNotification r0 = (com.mixpanel.android.mpmetrics.InAppNotification) r0     // Catch: java.lang.Throwable -> L2f
            if (r5 != 0) goto L2d
            java.util.List<com.mixpanel.android.mpmetrics.InAppNotification> r4 = r3.f26965d     // Catch: java.lang.Throwable -> L2f
            r4.remove(r1)     // Catch: java.lang.Throwable -> L2f
            goto L2d
        L2a:
            int r1 = r1 + 1
            goto L3
        L2d:
            monitor-exit(r3)
            return r0
        L2f:
            r4 = move-exception
            monitor-exit(r3)
            goto L33
        L32:
            throw r4
        L33:
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8360f.m42821a(int, boolean):com.mixpanel.android.mpmetrics.InAppNotification");
    }

    /* renamed from: a */
    public synchronized InAppNotification m42819a(C8341a.C8342a aVar, boolean z) {
        if (this.f26966e.isEmpty()) {
            C8435f.m42394a(f26961m, "No unseen triggered notifications exist, none will be returned.");
            return null;
        }
        for (int i = 0; i < this.f26966e.size(); i++) {
            InAppNotification inAppNotification = this.f26966e.get(i);
            if (inAppNotification.m43043a(aVar)) {
                if (!z) {
                    this.f26966e.remove(i);
                    C8435f.m42394a(f26961m, "recording triggered notification " + inAppNotification.m43040c() + " as seen " + aVar.m42862a());
                }
                return inAppNotification;
            }
            C8435f.m42394a(f26961m, "triggered notification " + inAppNotification.m43040c() + " does not match event " + aVar.m42862a());
        }
        return null;
    }

    /* renamed from: d */
    public synchronized Set<String> m42813d() {
        return this.f26972l;
    }

    /* renamed from: a */
    public synchronized void m42820a(InAppNotification inAppNotification) {
        if (!C8368i.f26999b) {
            if (inAppNotification.m43030n()) {
                this.f26966e.add(inAppNotification);
            } else {
                this.f26965d.add(inAppNotification);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        if (r1.f26969h.length() > 0) goto L10;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m42812e() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.List<com.mixpanel.android.mpmetrics.InAppNotification> r0 = r1.f26965d     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L18
            org.json.JSONArray r0 = r1.f26969h     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L16
            org.json.JSONArray r0 = r1.f26969h     // Catch: java.lang.Throwable -> L1b
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L1b
            if (r0 <= 0) goto L16
            goto L18
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = 1
        L19:
            monitor-exit(r1)
            return r0
        L1b:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8360f.m42812e():boolean");
    }

    /* renamed from: f */
    synchronized boolean m42811f() {
        boolean z;
        if (this.f26966e.isEmpty()) {
            if (this.f26965d.isEmpty()) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    /* renamed from: g */
    public Boolean m42810g() {
        return this.f26970j;
    }

    /* renamed from: h */
    public boolean m42809h() {
        if (m42810g() == null) {
            return true;
        }
        return m42810g().booleanValue();
    }
}
