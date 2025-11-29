package com.tencent.qmsp.sdk.p042c;

import com.tencent.qmsp.sdk.p040a.C3484f;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p045f.C3569g;
import org.json.JSONObject;

/* renamed from: com.tencent.qmsp.sdk.c.m */
/* loaded from: classes2.dex */
public class C3542m implements AbstractC3512d, AbstractC3511c {

    /* renamed from: a */
    public static volatile C3542m f10548a;

    /* renamed from: com.tencent.qmsp.sdk.c.m$a */
    /* loaded from: classes2.dex */
    public class C3543a implements C3517f.AbstractC3523f {
        public C3543a() {
        }

        @Override // com.tencent.qmsp.sdk.p042c.C3517f.AbstractC3523f
        /* renamed from: a */
        public int mo12200a(long j, long j2, long j3, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
            if (obj != null && (obj instanceof String)) {
                String str = (String) obj;
                C3569g.m12123a("QSec.Rpt", 1, String.format("Op: %d, Rid: %d, val: %s", Long.valueOf(j), Long.valueOf(j2), str));
                C3542m.this.m12202a(j, j2, str);
            }
            return 0;
        }
    }

    public C3542m() {
        C3517f.m12294a(3L, new C3543a());
    }

    /* renamed from: b */
    public static C3542m m12201b() {
        if (f10548a == null) {
            synchronized (C3542m.class) {
                if (f10548a == null) {
                    f10548a = new C3542m();
                }
            }
        }
        return f10548a;
    }

    @Override // com.tencent.qmsp.sdk.p042c.AbstractC3512d
    /* renamed from: a */
    public String mo12203a() {
        return "Rpt";
    }

    /* renamed from: a */
    public void m12202a(long j, long j2, String str) {
        new JSONObject();
        if (j == 1 || j == 2) {
            C3484f.m12376a(str, (int) j2);
        }
    }
}
