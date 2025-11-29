package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.ro */
/* loaded from: classes6.dex */
public class C1827ro {
    public final List<AbstractC1791qo> OooO00o;
    public final Map<String, AbstractC1791qo> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.ro$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 {
        public static final C1827ro OooO00o = new C1827ro();
    }

    public static C1827ro OooO0O0() {
        return OooO0O0.OooO00o;
    }

    public Object OooO00o(Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("leb_ipc_processor_name");
        Bundle bundleExtra = intent.getBundleExtra("leb_ipc_bundle");
        if (!(stringExtra == null || stringExtra.length() == 0 || bundleExtra == null)) {
            if (!this.OooO0O0.containsKey(stringExtra)) {
                try {
                    this.OooO0O0.put(stringExtra, (AbstractC1791qo) Class.forName(stringExtra).newInstance());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            AbstractC1791qo qoVar = this.OooO0O0.get(stringExtra);
            if (qoVar == null) {
                return null;
            }
            try {
                return qoVar.OooO00o(bundleExtra);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public C1827ro() {
        this.OooO00o = new LinkedList(Arrays.asList(new C1899to(), new C1647mo(), new C1541jo(), new C1576ko(), new C1611lo(), new C1683no(), new C1864so(), new C1756po()));
        this.OooO0O0 = new HashMap();
        for (AbstractC1791qo qoVar : this.OooO00o) {
            this.OooO0O0.put(qoVar.getClass().getName(), qoVar);
        }
    }
}
