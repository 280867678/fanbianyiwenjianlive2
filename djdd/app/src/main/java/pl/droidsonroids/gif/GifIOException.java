package pl.droidsonroids.gif;

import a.b.a.g0;
import java.io.IOException;

/* loaded from: classes.dex */
public class GifIOException extends IOException {

    /* renamed from: c  reason: collision with root package name */
    private static final long f13145c = 13038402904505L;
    @g0

    /* renamed from: a  reason: collision with root package name */
    public final g f13146a;

    /* renamed from: b  reason: collision with root package name */
    private final String f13147b;

    private GifIOException(int i2, String str) {
        this.f13146a = g.a(i2);
        this.f13147b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GifIOException a(int i2) {
        if (i2 == g.NO_ERROR.f13193b) {
            return null;
        }
        return new GifIOException(i2, null);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.f13147b == null) {
            return this.f13146a.b();
        }
        return this.f13146a.b() + ": " + this.f13147b;
    }
}
