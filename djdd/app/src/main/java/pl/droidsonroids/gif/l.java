package pl.droidsonroids.gif;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k0;
import a.b.a.p;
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

/* compiled from: InputSource.java */
/* loaded from: classes.dex */
public abstract class l {

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static class b extends l {

        /* renamed from: a  reason: collision with root package name */
        private final AssetFileDescriptor f13203a;

        public b(@g0 AssetFileDescriptor assetFileDescriptor) {
            super();
            this.f13203a = assetFileDescriptor;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws IOException {
            return new GifInfoHandle(this.f13203a);
        }
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static final class c extends l {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f13204a;

        /* renamed from: b  reason: collision with root package name */
        private final String f13205b;

        public c(@g0 AssetManager assetManager, @g0 String str) {
            super();
            this.f13204a = assetManager;
            this.f13205b = str;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws IOException {
            return new GifInfoHandle(this.f13204a.openFd(this.f13205b));
        }
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static final class d extends l {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f13206a;

        public d(@g0 byte[] bArr) {
            super();
            this.f13206a = bArr;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws GifIOException {
            return new GifInfoHandle(this.f13206a);
        }
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static final class e extends l {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f13207a;

        public e(@g0 ByteBuffer byteBuffer) {
            super();
            this.f13207a = byteBuffer;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws GifIOException {
            return new GifInfoHandle(this.f13207a);
        }
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static final class f extends l {

        /* renamed from: a  reason: collision with root package name */
        private final FileDescriptor f13208a;

        public f(@g0 FileDescriptor fileDescriptor) {
            super();
            this.f13208a = fileDescriptor;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws IOException {
            return new GifInfoHandle(this.f13208a);
        }
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static final class h extends l {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f13210a;

        public h(@g0 InputStream inputStream) {
            super();
            this.f13210a = inputStream;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws IOException {
            return new GifInfoHandle(this.f13210a);
        }
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static class i extends l {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f13211a;

        /* renamed from: b  reason: collision with root package name */
        private final int f13212b;

        public i(@g0 Resources resources, @p @k0 int i2) {
            super();
            this.f13211a = resources;
            this.f13212b = i2;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws IOException {
            return new GifInfoHandle(this.f13211a.openRawResourceFd(this.f13212b));
        }
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static final class j extends l {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f13213a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f13214b;

        public j(@h0 ContentResolver contentResolver, @g0 Uri uri) {
            super();
            this.f13213a = contentResolver;
            this.f13214b = uri;
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws IOException {
            return GifInfoHandle.a(this.f13213a, this.f13214b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract GifInfoHandle a() throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final pl.droidsonroids.gif.e a(pl.droidsonroids.gif.e eVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z, pl.droidsonroids.gif.h hVar) throws IOException {
        GifInfoHandle a2 = a();
        a2.a(hVar.f13194a, hVar.f13195b);
        return new pl.droidsonroids.gif.e(a2, eVar, scheduledThreadPoolExecutor, z);
    }

    /* compiled from: InputSource.java */
    /* loaded from: classes.dex */
    public static final class g extends l {

        /* renamed from: a  reason: collision with root package name */
        private final String f13209a;

        public g(@g0 File file) {
            super();
            this.f13209a = file.getPath();
        }

        @Override // pl.droidsonroids.gif.l
        GifInfoHandle a() throws GifIOException {
            return new GifInfoHandle(this.f13209a);
        }

        public g(@g0 String str) {
            super();
            this.f13209a = str;
        }
    }

    private l() {
    }
}
