package d.b.a.q.o.o;

import a.b.a.g0;
import a.b.a.h0;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import d.b.a.q.f;
import d.b.a.q.g;
import d.b.a.q.p.z.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: ThumbnailStreamOpener.java */
/* loaded from: classes.dex */
class e {

    /* renamed from: f  reason: collision with root package name */
    private static final String f6471f = "ThumbStreamOpener";

    /* renamed from: g  reason: collision with root package name */
    private static final a f6472g = new a();

    /* renamed from: a  reason: collision with root package name */
    private final a f6473a;

    /* renamed from: b  reason: collision with root package name */
    private final d f6474b;

    /* renamed from: c  reason: collision with root package name */
    private final b f6475c;

    /* renamed from: d  reason: collision with root package name */
    private final ContentResolver f6476d;

    /* renamed from: e  reason: collision with root package name */
    private final List<f> f6477e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(List<f> list, d dVar, b bVar, ContentResolver contentResolver) {
        this(list, f6472g, dVar, bVar, contentResolver);
    }

    @h0
    private String c(@g0 Uri uri) {
        Cursor a2 = this.f6474b.a(uri);
        if (a2 != null) {
            try {
                if (a2.moveToFirst()) {
                    return a2.getString(0);
                }
            } finally {
                if (a2 != null) {
                    a2.close();
                }
            }
        }
        if (a2 != null) {
            a2.close();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(Uri uri) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = this.f6476d.openInputStream(uri);
                return g.a(this.f6477e, inputStream, this.f6475c);
            } finally {
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException | NullPointerException e2) {
            if (Log.isLoggable(f6471f, 3)) {
                Log.d(f6471f, "Failed to open uri: " + uri, e2);
            }
            if (inputStream == null) {
                return -1;
            }
            try {
                inputStream.close();
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        }
    }

    public InputStream b(Uri uri) throws FileNotFoundException {
        String c2 = c(uri);
        if (TextUtils.isEmpty(c2)) {
            return null;
        }
        File a2 = this.f6473a.a(c2);
        if (!a(a2)) {
            return null;
        }
        Uri fromFile = Uri.fromFile(a2);
        try {
            return this.f6476d.openInputStream(fromFile);
        } catch (NullPointerException e2) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + fromFile).initCause(e2));
        }
    }

    e(List<f> list, a aVar, d dVar, b bVar, ContentResolver contentResolver) {
        this.f6473a = aVar;
        this.f6474b = dVar;
        this.f6475c = bVar;
        this.f6476d = contentResolver;
        this.f6477e = list;
    }

    private boolean a(File file) {
        return this.f6473a.a(file) && 0 < this.f6473a.b(file);
    }
}
