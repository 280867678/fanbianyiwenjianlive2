package tencent.p740x3;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: tencent.x3.s6 */
/* loaded from: classes.dex */
public final class C6591s6 extends AbstractC6601t6 {

    /* renamed from: b */
    public final int f24622b;

    /* renamed from: c */
    public final long f24623c;

    /* renamed from: d */
    public final String f24624d;

    /* renamed from: e */
    public final List<String> f24625e;

    /* renamed from: f */
    public final EnumC6592a f24626f;

    /* renamed from: tencent.x3.s6$a */
    /* loaded from: classes.dex */
    public enum EnumC6592a {
        Set(1),
        Add(2),
        Remove(3),
        Clear(4),
        Assign(5),
        Flag(6),
        Unknown(0);
        

        /* renamed from: h */
        private final int f24635h;

        EnumC6592a(int i) {
            this.f24635h = i;
        }
    }

    public C6591s6(int i, long j, String str, List<String> list, EnumC6592a aVar) {
        this.f24622b = i;
        this.f24623c = j;
        this.f24624d = str;
        this.f24625e = list;
        this.f24626f = aVar;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        JSONObject a = super.mo1463a();
        a.put("fl.user.property.id", this.f24622b);
        a.put("fl.user.property.uptime", this.f24623c);
        a.put("fl.user.property.key", this.f24624d);
        List<String> list = this.f24625e;
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                jSONArray.put(str);
            }
        }
        a.put("fl.user.property.values", jSONArray);
        a.put("fl.user.property.call.type", this.f24626f.f24635h);
        return a;
    }
}
