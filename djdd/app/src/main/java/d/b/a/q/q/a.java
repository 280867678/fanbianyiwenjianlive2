package d.b.a.q.q;

import a.b.a.g0;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.q.o.h;
import d.b.a.q.o.m;
import d.b.a.q.q.n;
import java.io.InputStream;

/* compiled from: AssetUriLoader.java */
/* loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f6812c = "android_asset";

    /* renamed from: d  reason: collision with root package name */
    private static final String f6813d = "file:///android_asset/";

    /* renamed from: e  reason: collision with root package name */
    private static final int f6814e = 22;

    /* renamed from: a  reason: collision with root package name */
    private final AssetManager f6815a;

    /* renamed from: b  reason: collision with root package name */
    private final AbstractC0174a<Data> f6816b;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: d.b.a.q.q.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0174a<Data> {
        d<Data> a(AssetManager assetManager, String str);
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<Uri, ParcelFileDescriptor>, AbstractC0174a<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f6817a;

        public b(AssetManager assetManager) {
            this.f6817a = assetManager;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new a(this.f6817a, this);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }

        @Override // d.b.a.q.q.a.AbstractC0174a
        public d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new h(assetManager, str);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class c implements o<Uri, InputStream>, AbstractC0174a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f6818a;

        public c(AssetManager assetManager) {
            this.f6818a = assetManager;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, InputStream> a(r rVar) {
            return new a(this.f6818a, this);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }

        @Override // d.b.a.q.q.a.AbstractC0174a
        public d<InputStream> a(AssetManager assetManager, String str) {
            return new m(assetManager, str);
        }
    }

    public a(AssetManager assetManager, AbstractC0174a<Data> aVar) {
        this.f6815a = assetManager;
        this.f6816b = aVar;
    }

    public n.a<Data> a(@g0 Uri uri, int i2, int i3, @g0 k kVar) {
        return new n.a<>(new d.b.a.v.d(uri), this.f6816b.a(this.f6815a, uri.toString().substring(f6814e)));
    }

    public boolean a(@g0 Uri uri) {
        return e.a.a.d.c.b.SCHEME_FILE_TAG.equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && f6812c.equals(uri.getPathSegments().get(0));
    }
}
