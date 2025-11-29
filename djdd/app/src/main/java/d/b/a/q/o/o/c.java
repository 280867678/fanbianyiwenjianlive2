package d.b.a.q.o.o;

import a.b.a.g0;
import a.b.a.w0;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import d.b.a.i;
import d.b.a.q.o.d;
import d.b.a.q.o.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ThumbFetcher.java */
/* loaded from: classes.dex */
public class c implements d<InputStream> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f6461d = "MediaStoreThumbFetcher";

    /* renamed from: a  reason: collision with root package name */
    private final Uri f6462a;

    /* renamed from: b  reason: collision with root package name */
    private final e f6463b;

    /* renamed from: c  reason: collision with root package name */
    private InputStream f6464c;

    /* compiled from: ThumbFetcher.java */
    /* loaded from: classes.dex */
    static class a implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f6465b = {"_data"};

        /* renamed from: c  reason: collision with root package name */
        private static final String f6466c = "kind = 1 AND image_id = ?";

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f6467a;

        a(ContentResolver contentResolver) {
            this.f6467a = contentResolver;
        }

        @Override // d.b.a.q.o.o.d
        public Cursor a(Uri uri) {
            return this.f6467a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f6465b, f6466c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* loaded from: classes.dex */
    static class b implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f6468b = {"_data"};

        /* renamed from: c  reason: collision with root package name */
        private static final String f6469c = "kind = 1 AND video_id = ?";

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f6470a;

        b(ContentResolver contentResolver) {
            this.f6470a = contentResolver;
        }

        @Override // d.b.a.q.o.o.d
        public Cursor a(Uri uri) {
            return this.f6470a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f6468b, f6469c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @w0
    c(Uri uri, e eVar) {
        this.f6462a = uri;
        this.f6463b = eVar;
    }

    public static c a(Context context, Uri uri) {
        return a(context, uri, new a(context.getContentResolver()));
    }

    public static c b(Context context, Uri uri) {
        return a(context, uri, new b(context.getContentResolver()));
    }

    private InputStream d() throws FileNotFoundException {
        InputStream b2 = this.f6463b.b(this.f6462a);
        int a2 = b2 != null ? this.f6463b.a(this.f6462a) : -1;
        return a2 != -1 ? new g(b2, a2) : b2;
    }

    @Override // d.b.a.q.o.d
    @g0
    public d.b.a.q.a c() {
        return d.b.a.q.a.LOCAL;
    }

    @Override // d.b.a.q.o.d
    public void cancel() {
    }

    private static c a(Context context, Uri uri, d dVar) {
        return new c(uri, new e(d.b.a.c.b(context).h().a(), dVar, d.b.a.c.b(context).c(), context.getContentResolver()));
    }

    @Override // d.b.a.q.o.d
    public void b() {
        InputStream inputStream = this.f6464c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // d.b.a.q.o.d
    public void a(@g0 i iVar, @g0 d.a<? super InputStream> aVar) {
        try {
            this.f6464c = d();
            aVar.a((d.a<? super InputStream>) this.f6464c);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable(f6461d, 3)) {
                Log.d(f6461d, "Failed to find thumbnail file", e2);
            }
            aVar.a((Exception) e2);
        }
    }

    @Override // d.b.a.q.o.d
    @g0
    public Class<InputStream> a() {
        return InputStream.class;
    }
}
