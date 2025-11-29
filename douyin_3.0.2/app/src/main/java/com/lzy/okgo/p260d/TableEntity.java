package com.lzy.okgo.p260d;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.lzy.okgo.d.h */
/* loaded from: classes2.dex */
public class TableEntity {

    /* renamed from: a */
    public String f26162a;

    /* renamed from: b */
    private List<ColumnEntity> f26163b = new ArrayList();

    public TableEntity(String str) {
        this.f26162a = str;
    }

    /* renamed from: a */
    public TableEntity m10240a(ColumnEntity cVar) {
        this.f26163b.add(cVar);
        return this;
    }

    /* renamed from: a */
    public String m10242a() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb.append(this.f26162a);
        sb.append('(');
        for (ColumnEntity cVar : this.f26163b) {
            if (cVar.f26144c != null) {
                sb.append("PRIMARY KEY (");
                for (String str : cVar.f26144c) {
                    sb.append(str);
                    sb.append(",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
            } else {
                sb.append(cVar.f26142a);
                sb.append(" ");
                sb.append(cVar.f26143b);
                if (cVar.f26146e) {
                    sb.append(" NOT NULL");
                }
                if (cVar.f26145d) {
                    sb.append(" PRIMARY KEY");
                }
                if (cVar.f26147f) {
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
    public String m10241a(int i) {
        return this.f26163b.get(i).f26142a;
    }

    /* renamed from: b */
    public int m10238b() {
        return this.f26163b.size();
    }

    /* renamed from: a */
    public int m10239a(String str) {
        int b = m10238b();
        for (int i = 0; i < b; i++) {
            if (this.f26163b.get(i).f26142a.equals(str)) {
                return i;
            }
        }
        return -1;
    }
}
