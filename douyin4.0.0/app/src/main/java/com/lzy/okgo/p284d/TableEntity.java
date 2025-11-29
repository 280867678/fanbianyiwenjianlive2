package com.lzy.okgo.p284d;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.lzy.okgo.d.h */
/* loaded from: classes2.dex */
public class TableEntity {

    /* renamed from: a */
    public String f28346a;

    /* renamed from: b */
    private List<ColumnEntity> f28347b = new ArrayList();

    public TableEntity(String str) {
        this.f28346a = str;
    }

    /* renamed from: a */
    public TableEntity m12653a(ColumnEntity cVar) {
        this.f28347b.add(cVar);
        return this;
    }

    /* renamed from: a */
    public String m12655a() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb.append(this.f28346a);
        sb.append('(');
        for (ColumnEntity cVar : this.f28347b) {
            if (cVar.f28328c != null) {
                sb.append("PRIMARY KEY (");
                for (String str : cVar.f28328c) {
                    sb.append(str);
                    sb.append(",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
            } else {
                sb.append(cVar.f28326a);
                sb.append(" ");
                sb.append(cVar.f28327b);
                if (cVar.f28330e) {
                    sb.append(" NOT NULL");
                }
                if (cVar.f28329d) {
                    sb.append(" PRIMARY KEY");
                }
                if (cVar.f28331f) {
                    sb.append(" AUTOINCREMENT");
                }
                sb.append(",");
            }
        }
        if (sb.toString().endsWith(",")) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: a */
    public String m12654a(int i) {
        return this.f28347b.get(i).f28326a;
    }

    /* renamed from: b */
    public int m12651b() {
        return this.f28347b.size();
    }

    /* renamed from: a */
    public int m12652a(String str) {
        int b = m12651b();
        for (int i = 0; i < b; i++) {
            if (this.f28347b.get(i).f28326a.equals(str)) {
                return i;
            }
        }
        return -1;
    }
}
