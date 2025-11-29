package d.b.a.q.q;

import a.b.a.g0;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import d.b.a.q.k;
import d.b.a.q.o.i;
import d.b.a.q.o.n;
import d.b.a.q.q.n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: UriLoader.java */
/* loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f6907b = Collections.unmodifiableSet(new HashSet(Arrays.asList(e.a.a.d.c.b.SCHEME_FILE_TAG, "android.resource", com.heytap.mcssdk.n.d.CONTENT)));

    /* renamed from: a  reason: collision with root package name */
    private final c<Data> f6908a;

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f6909a;

        public a(ContentResolver contentResolver) {
            this.f6909a = contentResolver;
        }

        @Override // d.b.a.q.q.o
        public n<Uri, AssetFileDescriptor> a(r rVar) {
            return new w(this);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }

        @Override // d.b.a.q.q.w.c
        public d.b.a.q.o.d<AssetFileDescriptor> a(Uri uri) {
            return new d.b.a.q.o.a(this.f6909a, uri);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f6910a;

        public b(ContentResolver contentResolver) {
            this.f6910a = contentResolver;
        }

        @Override // d.b.a.q.q.w.c
        public d.b.a.q.o.d<ParcelFileDescriptor> a(Uri uri) {
            return new i(this.f6910a, uri);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new w(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public interface c<Data> {
        d.b.a.q.o.d<Data> a(Uri uri);
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f6911a;

        public d(ContentResolver contentResolver) {
            this.f6911a = contentResolver;
        }

        @Override // d.b.a.q.q.w.c
        public d.b.a.q.o.d<InputStream> a(Uri uri) {
            return new n(this.f6911a, uri);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Uri, InputStream> a(r rVar) {
            return new w(this);
        }
    }

    public w(c<Data> cVar) {
        this.f6908a = cVar;
    }

    public n.a<Data> a(@g0 Uri uri, int i2, int i3, @g0 k kVar) {
        return new n.a<>(new d.b.a.v.d(uri), this.f6908a.a(uri));
    }

    public boolean a(@g0 Uri uri) {
        return f6907b.contains(uri.getScheme());
    }
}
