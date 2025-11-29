package d.e.b.g;

import com.duoduo.data.model.r;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.b.e.b;
import java.util.List;
import org.json.JSONObject;

/* compiled from: CloudFavMgr.java */
/* loaded from: classes.dex */
public class d implements j<r> {

    /* renamed from: a  reason: collision with root package name */
    private static b<r> f7949a;

    private d() {
    }

    public static b c() {
        if (f7949a == null) {
            f7949a = new b<>(new d());
        }
        return f7949a;
    }

    @Override // d.e.b.g.j
    public String b() {
        return "";
    }

    public int a(r rVar) {
        return rVar.f3687a;
    }

    @Override // d.e.b.g.j
    public List<r> a(int i2) {
        return b.k().f(i2);
    }

    public boolean a(int i2, r rVar) {
        return b.k().b(i2, rVar);
    }

    @Override // d.e.b.g.j
    public boolean a(int i2, int i3) {
        return b.k().b(i2, i3);
    }

    @Override // d.e.b.g.j
    public List<r> a(JSONObject jSONObject) {
        return r.b(jSONObject);
    }

    @Override // d.e.b.g.j
    public String a() {
        return k0.b((int) R.string.cloud_action_fav);
    }
}
