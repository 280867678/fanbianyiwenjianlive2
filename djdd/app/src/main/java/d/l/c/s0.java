package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import d.l.a.a.a.c;

/* loaded from: classes.dex */
public class s0 extends u0 {
    public s0(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr, str3);
    }

    public static s0 a(Context context, String str, int i2) {
        c.b("delete  messages when db size is too bigger");
        String a2 = y0.a(context).m5984a(str);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("rowDataId in (select ");
        sb.append("rowDataId from " + a2);
        sb.append(" order by createTimeStamp asc");
        sb.append(" limit ?)");
        return new s0(str, sb.toString(), new String[]{String.valueOf(i2)}, "a job build to delete history message");
    }

    private void a(long j2) {
        String[] strArr = this.f11040i;
        if (strArr != null && strArr.length > 0) {
            strArr[0] = String.valueOf(j2);
        }
    }

    @Override // d.l.c.y0.a
    public void a(Context context, Object obj) {
        if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            long a2 = f1.a(m5986a());
            long j2 = q0.f44a;
            if (a2 > j2) {
                double d2 = a2 - j2;
                Double.isNaN(d2);
                double d3 = j2;
                Double.isNaN(d3);
                double d4 = longValue;
                Double.isNaN(d4);
                long j3 = (long) (((d2 * 1.2d) / d3) * d4);
                a(j3);
                m0.a(context).a("begin delete " + j3 + "noUpload messages , because db size is " + a2 + "B");
                super.a(context, obj);
                return;
            }
            c.b("db size is suitable");
        }
    }
}
