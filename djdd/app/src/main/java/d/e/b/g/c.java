package d.e.b.g;

import com.duoduo.data.model.r;
import com.duoduo.data.model.t;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import java.util.List;
import org.json.JSONObject;

/* compiled from: CloudDlMgr.java */
/* loaded from: classes.dex */
public class c implements j<r> {

    /* renamed from: a  reason: collision with root package name */
    private static b<r> f7947a;

    /* renamed from: b  reason: collision with root package name */
    private static c f7948b;

    private c() {
    }

    public static b c() {
        if (f7947a == null) {
            f7948b = new c();
            f7947a = new b<>(f7948b);
        }
        return f7947a;
    }

    @Override // d.e.b.g.j
    public String b() {
        return "dl_";
    }

    public int a(r rVar) {
        return rVar.f3687a;
    }

    @Override // d.e.b.g.j
    public List<r> a(int i2) {
        return d.e.c.c.a(d.e.c.c.e().a());
    }

    public boolean a(int i2, r rVar) {
        return d.e.c.c.e().b(rVar);
    }

    @Override // d.e.b.g.j
    public boolean a(int i2, int i3) {
        d.e.c.c.e().a(new t(i3, 0));
        return true;
    }

    @Override // d.e.b.g.j
    public List<r> a(JSONObject jSONObject) {
        return r.b(jSONObject);
    }

    @Override // d.e.b.g.j
    public String a() {
        return k0.b((int) R.string.cloud_action_download);
    }
}
