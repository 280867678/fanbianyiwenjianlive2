package d.c.b.a.e;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* compiled from: HttpResponse.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f7369a;

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f7370b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7371c;

    /* renamed from: d  reason: collision with root package name */
    private final InputStream f7372d;

    public b(int i2, List<a> list) {
        this(i2, list, -1, null);
    }

    public final InputStream a() {
        return this.f7372d;
    }

    public final int b() {
        return this.f7371c;
    }

    public final List<a> c() {
        return Collections.unmodifiableList(this.f7370b);
    }

    public final int d() {
        return this.f7369a;
    }

    public b(int i2, List<a> list, int i3, InputStream inputStream) {
        this.f7369a = i2;
        this.f7370b = list;
        this.f7371c = i3;
        this.f7372d = inputStream;
    }
}
