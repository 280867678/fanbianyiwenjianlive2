package c.f.a.g;

import java.util.ArrayList;
import java.util.List;

/* compiled from: TableEntity.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public String f2819a;

    /* renamed from: b  reason: collision with root package name */
    private List<c> f2820b = new ArrayList();

    public h(String str) {
        this.f2819a = str;
    }

    public h a(c cVar) {
        this.f2820b.add(cVar);
        return this;
    }

    public int b() {
        return this.f2820b.size();
    }

    public String a() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb.append(this.f2819a);
        sb.append('(');
        for (c cVar : this.f2820b) {
            if (cVar.f2812c != null) {
                sb.append("PRIMARY KEY (");
                for (String str : cVar.f2812c) {
                    sb.append(str);
                    sb.append(",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
            } else {
                sb.append(cVar.f2810a);
                sb.append(" ");
                sb.append(cVar.f2811b);
                if (cVar.e) {
                    sb.append(" NOT NULL");
                }
                if (cVar.f2813d) {
                    sb.append(" PRIMARY KEY");
                }
                if (cVar.f) {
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

    public String a(int i) {
        return this.f2820b.get(i).f2810a;
    }

    public int a(String str) {
        int b2 = b();
        for (int i = 0; i < b2; i++) {
            if (this.f2820b.get(i).f2810a.equals(str)) {
                return i;
            }
        }
        return -1;
    }
}
