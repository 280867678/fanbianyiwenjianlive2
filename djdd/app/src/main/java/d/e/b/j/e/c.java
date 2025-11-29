package d.e.b.j.e;

import android.net.Uri;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.data.model.Video;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoCacheDownloadMgrImpl.java */
/* loaded from: classes.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    List<Video> f8143a;

    public static String a(long j2, String str) {
        return j2 + LoginConstants.UNDER_LINE + str;
    }

    private void d() {
    }

    @Override // d.e.a.b.a
    public void a() {
    }

    @Override // d.e.b.j.e.a
    public boolean a(Video video, String str) {
        return true;
    }

    @Override // d.e.b.j.e.a
    public boolean a(Video video, String str, String str2) {
        return video != null;
    }

    @Override // d.e.b.j.e.a
    public int b() {
        List<Video> list = this.f8143a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // d.e.b.j.e.a
    public Uri b(Video video, String str) {
        if (video == null) {
        }
        return null;
    }

    @Override // d.e.b.j.e.a
    public Video c(Video video, String str) {
        return null;
    }

    @Override // d.e.b.j.e.a
    public List<Video> c() {
        return this.f8143a;
    }

    @Override // d.e.b.j.e.a
    public void d(Video video, String str) {
    }

    @Override // d.e.b.j.e.a
    public Video e(Video video, String str) {
        return null;
    }

    @Override // d.e.a.b.a
    public void init() {
        this.f8143a = new ArrayList();
        d();
    }
}
