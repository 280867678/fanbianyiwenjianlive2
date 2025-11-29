package d.l.c;

import android.content.Context;
import android.database.Cursor;
import d.l.c.y0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class t0 extends y0.b<Long> {
    private long p = 0;
    private String q;

    public t0(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i2, String str6) {
        super(str, list, str2, strArr, str3, str4, str5, i2);
        this.q = str6;
    }

    public static t0 a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("count(*)");
        return new t0(str, arrayList, null, null, null, null, null, 0, "job to get count of all message");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.l.c.y0.b
    public Long a(Context context, Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // d.l.c.y0.b, d.l.c.y0.a
    public Object a() {
        return Long.valueOf(this.p);
    }

    @Override // d.l.c.y0.b
    public void a(Context context, List<Long> list) {
        if (context != null && list != null && list.size() > 0) {
            this.p = list.get(0).longValue();
        }
    }
}
