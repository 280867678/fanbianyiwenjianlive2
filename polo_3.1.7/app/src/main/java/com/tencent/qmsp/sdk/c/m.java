package com.tencent.qmsp.sdk.c;

import com.tencent.qmsp.sdk.c.f;
import com.tencent.qmsp.sdk.f.g;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class m implements d, c {

    /* renamed from: a  reason: collision with root package name */
    public static volatile m f6547a;

    /* loaded from: classes2.dex */
    public class a implements f.AbstractC0047f {
        public a() {
        }

        @Override // com.tencent.qmsp.sdk.c.f.AbstractC0047f
        public int a(long j, long j2, long j3, Object obj, Object obj2, Object[] objArr, Object[] objArr2) {
            if (obj != null && (obj instanceof String)) {
                String str = (String) obj;
                g.a("QSec.Rpt", 1, String.format("Op: %d, Rid: %d, val: %s", Long.valueOf(j), Long.valueOf(j2), str));
                m.this.a(j, j2, str);
            }
            return 0;
        }
    }

    public m() {
        f.a(3L, new a());
    }

    public static m b() {
        if (f6547a == null) {
            synchronized (m.class) {
                if (f6547a == null) {
                    f6547a = new m();
                }
            }
        }
        return f6547a;
    }

    @Override // com.tencent.qmsp.sdk.c.d
    public String a() {
        return "Rpt";
    }

    public void a(long j, long j2, String str) {
        new JSONObject();
        if (j == 1 || j == 2) {
            com.tencent.qmsp.sdk.a.f.a(str, (int) j2);
        }
    }
}
