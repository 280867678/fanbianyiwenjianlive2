package pl.droidsonroids.gif;

import a.b.a.h0;
import a.b.a.x;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import pl.droidsonroids.gif.l;
import pl.droidsonroids.gif.u.a;

/* compiled from: GifDrawableBuilder.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private l f13186a;

    /* renamed from: b  reason: collision with root package name */
    private e f13187b;

    /* renamed from: c  reason: collision with root package name */
    private ScheduledThreadPoolExecutor f13188c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f13189d = true;

    /* renamed from: e  reason: collision with root package name */
    private h f13190e = new h();

    public f a(@x(from = 1, to = 65535) int i2) {
        this.f13190e.a(i2);
        return this;
    }

    public f b(int i2) {
        this.f13188c = new ScheduledThreadPoolExecutor(i2);
        return this;
    }

    public e a() throws IOException {
        l lVar = this.f13186a;
        if (lVar != null) {
            return lVar.a(this.f13187b, this.f13188c, this.f13189d, this.f13190e);
        }
        throw new NullPointerException("Source is not set");
    }

    public f b(boolean z) {
        return a(z);
    }

    public f a(e eVar) {
        this.f13187b = eVar;
        return this;
    }

    public f a(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f13188c = scheduledThreadPoolExecutor;
        return this;
    }

    public f a(boolean z) {
        this.f13189d = z;
        return this;
    }

    @a
    public f a(@h0 h hVar) {
        this.f13190e.a(hVar);
        return this;
    }

    public f a(InputStream inputStream) {
        this.f13186a = new l.h(inputStream);
        return this;
    }

    public f a(AssetFileDescriptor assetFileDescriptor) {
        this.f13186a = new l.b(assetFileDescriptor);
        return this;
    }

    public f a(FileDescriptor fileDescriptor) {
        this.f13186a = new l.f(fileDescriptor);
        return this;
    }

    public f a(AssetManager assetManager, String str) {
        this.f13186a = new l.c(assetManager, str);
        return this;
    }

    public f a(ContentResolver contentResolver, Uri uri) {
        this.f13186a = new l.j(contentResolver, uri);
        return this;
    }

    public f a(File file) {
        this.f13186a = new l.g(file);
        return this;
    }

    public f a(String str) {
        this.f13186a = new l.g(str);
        return this;
    }

    public f a(byte[] bArr) {
        this.f13186a = new l.d(bArr);
        return this;
    }

    public f a(ByteBuffer byteBuffer) {
        this.f13186a = new l.e(byteBuffer);
        return this;
    }

    public f a(Resources resources, int i2) {
        this.f13186a = new l.i(resources, i2);
        return this;
    }
}
