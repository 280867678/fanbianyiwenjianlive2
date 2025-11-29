package d.e.b.g;

import com.duoduo.data.model.Video;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.b.e.b;
import java.util.List;
import org.json.JSONObject;

/* compiled from: CloudVideoMgr.java */
/* loaded from: classes.dex */
public class e implements j<Video> {

    /* renamed from: a  reason: collision with root package name */
    private static b<Video> f7950a;

    private e() {
    }

    public static b c() {
        if (f7950a == null) {
            f7950a = new b<>(new e());
        }
        return f7950a;
    }

    @Override // d.e.b.g.j
    public String b() {
        return "sv_";
    }

    public int a(Video video) {
        return video.f3577a;
    }

    @Override // d.e.b.g.j
    public List<Video> a(int i2) {
        return b.k().g(i2);
    }

    public boolean a(int i2, Video video) {
        return b.k().a(i2, video);
    }

    @Override // d.e.b.g.j
    public boolean a(int i2, int i3) {
        return b.k().c(i2, i3);
    }

    @Override // d.e.b.g.j
    public List<Video> a(JSONObject jSONObject) {
        return Video.b(jSONObject);
    }

    @Override // d.e.b.g.j
    public String a() {
        return k0.b((int) R.string.cloud_action_vd);
    }
}
