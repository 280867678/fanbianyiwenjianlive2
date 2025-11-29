package d.e.b.j.d;

import android.net.Uri;
import com.duoduo.data.model.Video;
import java.io.File;

/* compiled from: IHttpCacheFilter.java */
/* loaded from: classes.dex */
public interface d {
    public static final String EXT_FINISH = ".vdat";
    public static final String EXT_UNFINISH = ".cat";

    void a();

    void a(Video video);

    void a(Video video, int i2, long j2);

    void a(Video video, String str);

    void a(Video video, byte[] bArr, int i2, long j2);

    void a(Video video, byte[] bArr, long j2, long j3);

    void a(boolean z);

    void b();

    boolean b(Video video);

    Uri c();

    File c(Video video);

    String d();

    void d(Video video);

    Uri e();
}
