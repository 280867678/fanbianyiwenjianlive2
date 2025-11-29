package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.push.ca */
/* loaded from: classes2.dex */
public class C6363ca extends C6365cc {
    public C6363ca(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr, str3);
    }

    /* renamed from: a */
    public static C6363ca m2427a(Context context, String str, int i) {
        AbstractC6188c.m3168b("delete  messages when db size is too bigger");
        String a = C6369cg.m2420a(context).m2415a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("rowDataId in (select ");
        sb.append("rowDataId from " + a);
        sb.append(" order by createTimeStamp asc");
        sb.append(" limit ?)");
        return new C6363ca(str, sb.toString(), new String[]{String.valueOf(i)}, "a job build to delete history message");
    }

    /* renamed from: a */
    private void m2428a(long j) {
        if (this.f24165a != null && this.f24165a.length > 0) {
            this.f24165a[0] = String.valueOf(j);
        }
    }

    @Override // com.xiaomi.push.C6369cg.AbstractRunnableC6370a
    /* renamed from: a */
    public void mo2409a(Context context, Object obj) {
        if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            long a = C6380cm.m2395a(mo2405a());
            long j = C6359by.f24130a;
            if (a > j) {
                long j2 = (long) ((((a - j) * 1.2d) / j) * longValue);
                m2428a(j2);
                C6355bu a2 = C6355bu.m2489a(context);
                a2.m2482a("begin delete " + j2 + "noUpload messages , because db size is " + a + "B");
                super.mo2409a(context, obj);
                return;
            }
            AbstractC6188c.m3168b("db size is suitable");
        }
    }
}
