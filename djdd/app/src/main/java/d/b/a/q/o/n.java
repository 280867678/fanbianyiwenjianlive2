package d.b.a.q.o;

import a.b.a.g0;
import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamLocalUriFetcher.java */
/* loaded from: classes.dex */
public class n extends l<InputStream> {

    /* renamed from: e  reason: collision with root package name */
    private static final int f6453e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f6454f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final int f6455g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final int f6456h = 4;

    /* renamed from: i  reason: collision with root package name */
    private static final int f6457i = 5;

    /* renamed from: j  reason: collision with root package name */
    private static final UriMatcher f6458j = new UriMatcher(-1);

    public n(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    private InputStream a(ContentResolver contentResolver, Uri uri) {
        return null;
    }

    private InputStream b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.q.o.l
    public InputStream a(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream b2 = b(uri, contentResolver);
        if (b2 != null) {
            return b2;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // d.b.a.q.o.d
    @g0
    public Class<InputStream> a() {
        return InputStream.class;
    }
}
