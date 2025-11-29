package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.p046h.p047a.SimpleSQLiteQuery;
import androidx.p046h.p047a.SupportSQLiteQuery;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.p066b.WorkTypeConverters;
import com.alipay.sdk.util.C1705g;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.utils.h */
/* loaded from: classes.dex */
public final class RawQueries {
    private RawQueries() {
    }

    @NonNull
    /* renamed from: a */
    public static SupportSQLiteQuery m34459a(@NonNull WorkQuery sVar) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
        String str = " WHERE";
        List<WorkInfo.State> c = sVar.m34361c();
        if (!c.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(c.size());
            for (WorkInfo.State state : c) {
                arrayList2.add(Integer.valueOf(WorkTypeConverters.m34695a(state)));
            }
            sb.append(str);
            sb.append(" state IN (");
            m34458a(sb, arrayList2.size());
            sb.append(")");
            arrayList.addAll(arrayList2);
            str = " AND";
        }
        List<String> b = sVar.m34362b();
        if (!b.isEmpty()) {
            sb.append(str);
            sb.append(" id IN (SELECT work_spec_id FROM worktag WHERE tag IN (");
            m34458a(sb, b.size());
            sb.append("))");
            arrayList.addAll(b);
            str = " AND";
        }
        List<String> a = sVar.m34363a();
        if (!a.isEmpty()) {
            sb.append(str);
            sb.append(" id IN (SELECT work_spec_id FROM workname WHERE name IN (");
            m34458a(sb, a.size());
            sb.append("))");
            arrayList.addAll(a);
        }
        sb.append(C1705g.f11536b);
        return new SimpleSQLiteQuery(sb.toString(), arrayList.toArray());
    }

    /* renamed from: a */
    private static void m34458a(@NonNull StringBuilder sb, int i) {
        if (i > 0) {
            sb.append("?");
            for (int i2 = 1; i2 < i; i2++) {
                sb.append(",");
                sb.append("?");
            }
        }
    }
}
