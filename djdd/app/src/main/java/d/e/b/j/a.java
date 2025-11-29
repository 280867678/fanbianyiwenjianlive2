package d.e.b.j;

import com.duoduo.data.model.Video;

/* compiled from: IVideoCacheMgr.java */
/* loaded from: classes.dex */
public interface a {
    public static final int ERROR_FILE_IO_ERROR = 4;
    public static final int ERROR_LOCALURL_EMPTY = 2;
    public static final int ERROR_NETWORK_ERROR = 3;
    public static final int ERROR_URL_EMPTY = 1;

    String a(Video video, String str);

    void a();

    void a(Video video, String str, int i2);

    boolean a(Video video);

    boolean b();

    boolean b(Video video);

    boolean b(Video video, String str);

    boolean c();

    boolean c(Video video, String str);

    void d();

    void d(Video video, String str);

    void e(Video video, String str);

    boolean e();

    void f();

    boolean f(Video video, String str);

    void g();

    boolean g(Video video, String str);

    int h();

    void h(Video video, String str);

    boolean i();

    boolean j();
}
