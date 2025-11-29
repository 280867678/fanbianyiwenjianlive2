package d.e.b.j.e;

import android.net.Uri;
import com.duoduo.data.model.Video;
import java.util.List;

/* compiled from: IVideoCacheDownloadMgr.java */
/* loaded from: classes.dex */
public interface a extends d.e.a.b.a {
    boolean a(Video video, String str);

    boolean a(Video video, String str, String str2);

    int b();

    Uri b(Video video, String str);

    Video c(Video video, String str);

    List<Video> c();

    void d(Video video, String str);

    Video e(Video video, String str);
}
