package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.push.bg */
/* loaded from: classes3.dex */
public class C16815bg extends C16817bi {
    public C16815bg(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr, str3);
    }

    /* renamed from: a */
    public static C16815bg m21304a(Context context, String str, int i) {
        AbstractC16662c.m22018b("delete  messages when db size is too bigger");
        String a = C16821bm.m21296a(context).m21292a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("rowDataId in (select ");
        sb.append("rowDataId from " + a);
        sb.append(" order by createTimeStamp asc");
        sb.append(" limit ?)");
        return new C16815bg(str, sb.toString(), new String[]{String.valueOf(i)}, "a job build to delete history message");
    }

    /* renamed from: a */
    private void m21305a(long j) {
        if (this.f52822d != null && this.f52822d.length > 0) {
            this.f52822d[0] = String.valueOf(j);
        }
    }

    @Override // com.xiaomi.push.C16821bm.AbstractRunnableC16822a
    /* renamed from: a */
    public void mo21287a(Context context, Object obj) {
        if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            long a = C16832bs.m21271a(m21282c());
            long j = C16813be.f52791b;
            if (a > j) {
                double d = a - j;
                Double.isNaN(d);
                double d2 = j;
                Double.isNaN(d2);
                double d3 = longValue;
                Double.isNaN(d3);
                long j2 = (long) (((d * 1.2d) / d2) * d3);
                m21305a(j2);
                C16809ba.m21318a(context).m21313a("begin delete " + j2 + "noUpload messages , because db size is " + a + "B");
                super.mo21287a(context, obj);
                return;
            }
            AbstractC16662c.m22018b("db size is suitable");
        }
    }
}
