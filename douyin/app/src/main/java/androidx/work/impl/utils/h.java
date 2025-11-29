package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.n.x;
import b.k.a.b;
import b.k.a.f;
import com.alipay.sdk.util.g;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RawQueries.java */
/* loaded from: classes.dex */
public final class h {
    private h() {
    }

    @NonNull
    public static f a(@NonNull WorkQuery rVar) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
        List<WorkInfo.State> a2 = rVar.a();
        String str = " AND";
        String str2 = " WHERE";
        if (!a2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(a2.size());
            for (WorkInfo.State state : a2) {
                arrayList2.add(Integer.valueOf(x.a(state)));
            }
            sb.append(str2);
            sb.append(" state IN (");
            a(sb, arrayList2.size());
            sb.append(")");
            arrayList.addAll(arrayList2);
            str2 = str;
        }
        List<String> b2 = rVar.b();
        if (!b2.isEmpty()) {
            sb.append(str2);
            sb.append(" id IN (SELECT work_spec_id FROM worktag WHERE tag IN (");
            a(sb, b2.size());
            sb.append("))");
            arrayList.addAll(b2);
        } else {
            str = str2;
        }
        List<String> c2 = rVar.c();
        if (!c2.isEmpty()) {
            sb.append(str);
            sb.append(" id IN (SELECT work_spec_id FROM workname WHERE name IN (");
            a(sb, c2.size());
            sb.append("))");
            arrayList.addAll(c2);
        }
        sb.append(g.f3193b);
        return new b(sb.toString(), arrayList.toArray());
    }

    private static void a(@NonNull StringBuilder sb, int i) {
        if (i > 0) {
            sb.append("?");
            for (int i2 = 1; i2 < i; i2++) {
                sb.append(",");
                sb.append("?");
            }
        }
    }
}
