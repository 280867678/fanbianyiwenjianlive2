package d.l.c;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    public int f10778a;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, String> f10779b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public String f10780c;

    public String a() {
        return this.f10780c;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f10778a), this.f10779b.toString(), this.f10780c);
    }
}
