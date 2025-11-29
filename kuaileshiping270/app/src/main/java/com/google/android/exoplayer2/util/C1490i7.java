package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.didi.drouter.remote.RemoteBridge;
import com.didi.drouter.router.ResultAgent;
import com.google.android.exoplayer2.util.AbstractC2101z6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.i7 */
/* loaded from: classes6.dex */
public class C1490i7 {
    public C1313d7 OooO00o;
    public AbstractC1386f7 OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.i7$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC2101z6.OooO00o {
        public final /* synthetic */ Map.Entry OooO00o;
        public final /* synthetic */ C1349e7 OooO0O0;

        /* renamed from: com.google.android.exoplayer2.util.i7$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3023OooO00o implements AbstractC2101z6.OooO00o {
            public C3023OooO00o(OooO00o oooO00o) {
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2101z6.OooO00o
            public void OooO00o() {
            }
        }

        public OooO00o(Map.Entry entry, boolean[] zArr, C1349e7 e7Var) {
            this.OooO00o = entry;
            this.OooO0O0 = e7Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2101z6.OooO00o
        public void OooO00o() {
            ((C1313d7) this.OooO00o.getKey()).OooOO0o = new C3023OooO00o(this);
            C1421g7.OooO00o((C1313d7) this.OooO00o.getKey(), (C2065y7) this.OooO00o.getValue(), this.OooO0O0, C1490i7.this.OooO0O0);
            ((C1313d7) this.OooO00o.getKey()).OooOO0o = null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.i7$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 implements Comparator<C2065y7> {
        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public int compare(C2065y7 y7Var, C2065y7 y7Var2) {
            int OooOOO0 = y7Var2.OooOOO0() - y7Var.OooOOO0();
            if (OooOOO0 == 0 && !y7Var.OooOoo0() && y7Var2.OooOoo0()) {
                return -1;
            }
            if (OooOOO0 != 0 || !y7Var.OooOoo0() || y7Var2.OooOoo0()) {
                return OooOOO0;
            }
            return 1;
        }

        public /* synthetic */ OooO0O0(OooO00o oooO00o) {
            this();
        }
    }

    @NonNull
    public static C1490i7 OooO0O0(C1313d7 d7Var, AbstractC1386f7 f7Var) {
        C1490i7 i7Var = new C1490i7();
        i7Var.OooO00o = d7Var;
        i7Var.OooO0O0 = f7Var;
        return i7Var;
    }

    public static C1313d7 OooO0OO(C1313d7 d7Var, boolean z, int i, int i2) {
        d7Var.OooO0oo = z ? -1 : i;
        if (!z) {
            return d7Var;
        }
        C1313d7 OooO0oo = C1313d7.OooO0oo(d7Var.OooOO0O().toString());
        OooO0oo.OooO0O0 = d7Var.OooO0O0;
        OooO0oo.OooO0OO = d7Var.OooO0OO;
        OooO0oo.OooO0o0 = d7Var.OooO0o0;
        OooO0oo.OooO0o = d7Var.OooO0o;
        OooO0oo.OooO0oO = d7Var.OooO0oO;
        OooO0oo.OooO = d7Var.OooO;
        OooO0oo.OooOO0 = d7Var.OooOO0;
        OooO0oo.OooOO0O = d7Var.OooOO0() + "_" + i2;
        OooO0oo.OooO0oo = i;
        return OooO0oo;
    }

    @NonNull
    public final List<C2065y7> OooO0Oo() {
        ArrayList arrayList = new ArrayList();
        ArrayList<C2065y7> arrayList2 = new ArrayList(C2102z7.OooO0o0(this.OooO00o.OooOO0O()));
        String OooO0o = this.OooO00o.OooO0o("DRouter_start_activity_with_default_scheme_host");
        if (!C1457h8.OooO0o(OooO0o) && this.OooO00o.OooOO0O().toString().startsWith(OooO0o.toLowerCase())) {
            for (C2065y7 y7Var : C2102z7.OooO0o0(Uri.parse(this.OooO00o.OooOO0O().getPath()))) {
                if (y7Var.OooOOOo() == 1) {
                    arrayList2.add(y7Var);
                }
            }
        }
        Collections.sort(arrayList2, new OooO0O0(null));
        SparseArray sparseArray = new SparseArray();
        for (C2065y7 y7Var2 : arrayList2) {
            if (y7Var2.OooOOOo() == 1) {
                if (sparseArray.get(0) != null) {
                    C1387f8.OooO0o0().OooO0oO("warning: request match more than one activity and this \"%s\" will be ignored", y7Var2.OooOOoo());
                } else {
                    sparseArray.put(0, y7Var2);
                }
            } else if (y7Var2.OooOOOo() == 2) {
                if (sparseArray.get(1) != null) {
                    C1387f8.OooO0o0().OooO0oO("warning: request match more than one fragment and this \"%s\" will be ignored", y7Var2.OooOOoo());
                } else {
                    sparseArray.put(1, y7Var2);
                }
            } else if (y7Var2.OooOOOo() == 3) {
                if (sparseArray.get(2) != null) {
                    C1387f8.OooO0o0().OooO0oO("warning: request match more than one view and this \"%s\" will be ignored", y7Var2.OooOOoo());
                } else {
                    sparseArray.put(2, y7Var2);
                }
            } else if (y7Var2.OooOOOo() == 4) {
                arrayList.add(y7Var2);
            }
        }
        if (sparseArray.get(0) != null) {
            arrayList.add(sparseArray.get(0));
        } else if (sparseArray.get(1) != null) {
            arrayList.add(sparseArray.get(1));
        } else if (sparseArray.get(2) != null) {
            arrayList.add(sparseArray.get(2));
        }
        return arrayList;
    }

    public void OooO0o() {
        boolean z = false;
        C1387f8.OooO0o0().OooO0O0("Request start -------------------------------------------------------------", new Object[0]);
        C1387f8 OooO0o0 = C1387f8.OooO0o0();
        Object[] objArr = new Object[3];
        objArr[0] = this.OooO00o.OooOO0();
        objArr[1] = this.OooO00o.OooOO0O();
        if (this.OooO0O0 != null) {
            z = true;
        }
        objArr[2] = Boolean.valueOf(z);
        OooO0o0.OooO0O0("primary request \"%s\", router uri \"%s\", need callback \"%s\"", objArr);
        if (!C1457h8.OooO0o(this.OooO00o.OooO0oO)) {
            OooO0oo();
        } else {
            OooO0oO();
        }
    }

    @NonNull
    public final Map<C1313d7, C2065y7> OooO0o0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Parcelable OooO0o0 = this.OooO00o.OooO0o0("DRouter_start_activity_via_intent");
        if (OooO0o0 instanceof Intent) {
            this.OooO00o.OooO0O0().remove("DRouter_start_activity_via_intent");
            Intent intent = (Intent) OooO0o0;
            C1387f8.OooO0o0().OooO0O0("request %s, intent \"%s\"", this.OooO00o.OooOO0(), intent);
            List<ResolveInfo> queryIntentActivities = this.OooO00o.OooO().getPackageManager().queryIntentActivities(intent, 65536);
            if (!queryIntentActivities.isEmpty()) {
                this.OooO00o.OooO0oo = 1;
                C1387f8.OooO0o0().OooO0O0("request \"%s\" find target class \"%s\", type \"%s\"", this.OooO00o.OooOO0(), queryIntentActivities.get(0).activityInfo.name, Integer.valueOf(this.OooO00o.OooO0oo));
                C1313d7 d7Var = this.OooO00o;
                C2065y7 OooO0o02 = C2065y7.OooO0o0(1);
                OooO0o02.OooO0O0(intent);
                linkedHashMap.put(d7Var, OooO0o02);
            }
        } else {
            List<C2065y7> OooO0Oo = OooO0Oo();
            int i = 0;
            for (C2065y7 y7Var : OooO0Oo) {
                if (!y7Var.OooOo0o(this.OooO00o.OooOO0O(), this.OooO00o.OooO0O0)) {
                    C1387f8.OooO0o0().OooO0OO("inject placeholder key value to bundle error, class=%s, uri=%s", y7Var.OooOOoo(), this.OooO00o.OooOO0O());
                } else {
                    i++;
                    C1313d7 OooO0OO = OooO0OO(this.OooO00o, OooO0Oo.size() > 1, y7Var.OooOOOo(), i);
                    C1387f8.OooO0o0().OooO0O0("request \"%s\" find target class \"%s\", type \"%s\", priority \"%s\"", OooO0OO.OooOO0(), y7Var.OooOOoo(), Integer.valueOf(y7Var.OooOOOo()), Integer.valueOf(y7Var.OooOOO0()));
                    linkedHashMap.put(OooO0OO, y7Var);
                }
            }
        }
        return linkedHashMap;
    }

    public final void OooO0oO() {
        C1457h8.OooO00o(this.OooO00o.OooO0O0(), C1457h8.OooO0OO(this.OooO00o.OooOO0O()));
        Map<C1313d7, C2065y7> OooO0o0 = OooO0o0();
        if (OooO0o0.isEmpty()) {
            C1387f8.OooO0o0().OooO0oO("warning: there is no request target match", new Object[0]);
            new C1349e7(this.OooO00o, null, this.OooO0O0);
            ResultAgent.OooO0oO(this.OooO00o, "not_found");
            return;
        }
        C1349e7 e7Var = new C1349e7(this.OooO00o, OooO0o0.keySet(), this.OooO0O0);
        if (OooO0o0.size() > 1) {
            C1387f8.OooO0o0().OooO0oO("warning: request match %s targets", Integer.valueOf(OooO0o0.size()));
        }
        boolean[] zArr = {false};
        for (Map.Entry<C1313d7, C2065y7> entry : OooO0o0.entrySet()) {
            if (zArr[0]) {
                ResultAgent.OooO0oO(entry.getKey(), "stop_by_router_target");
            } else {
                C1203a7.OooO0O0(entry.getKey(), entry.getValue(), new OooO00o(entry, zArr, e7Var));
            }
        }
    }

    public final void OooO0oo() {
        C1313d7 d7Var = this.OooO00o;
        C1349e7 e7Var = new C1349e7(d7Var, Collections.singleton(d7Var), this.OooO0O0);
        C1313d7 d7Var2 = this.OooO00o;
        RemoteBridge.OooO0oo(d7Var2.OooO0oO, d7Var2.OooO, d7Var2.OooO0o != null ? new WeakReference(this.OooO00o.OooO0o) : null).OooOO0o(this.OooO00o, e7Var, this.OooO0O0);
    }
}
