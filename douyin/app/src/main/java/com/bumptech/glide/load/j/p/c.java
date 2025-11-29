package com.bumptech.glide.load.j.p;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.j.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ThumbFetcher.java */
/* loaded from: classes.dex */
public class c implements d<InputStream> {
    private static final String r0 = "MediaStoreThumbFetcher";
    private final Uri o0;
    private final e p0;
    private InputStream q0;

    /* compiled from: ThumbFetcher.java */
    /* loaded from: classes.dex */
    static class a implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f3917b = {"_data"};

        /* renamed from: c  reason: collision with root package name */
        private static final String f3918c = "kind = 1 AND image_id = ?";

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f3919a;

        a(ContentResolver contentResolver) {
            this.f3919a = contentResolver;
        }

        @Override // com.bumptech.glide.load.j.p.d
        public Cursor a(Uri uri) {
            return this.f3919a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f3917b, f3918c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* loaded from: classes.dex */
    static class b implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f3920b = {"_data"};

        /* renamed from: c  reason: collision with root package name */
        private static final String f3921c = "kind = 1 AND video_id = ?";

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f3922a;

        b(ContentResolver contentResolver) {
            this.f3922a = contentResolver;
        }

        @Override // com.bumptech.glide.load.j.p.d
        public Cursor a(Uri uri) {
            return this.f3922a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f3920b, f3921c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @VisibleForTesting
    c(Uri uri, e eVar) {
        this.o0 = uri;
        this.p0 = eVar;
    }

    public static c a(Context context, Uri uri) {
        return a(context, uri, new a(context.getContentResolver()));
    }

    public static c b(Context context, Uri uri) {
        return a(context, uri, new b(context.getContentResolver()));
    }

    private InputStream d() throws FileNotFoundException {
        InputStream b2 = this.p0.b(this.o0);
        int a2 = b2 != null ? this.p0.a(this.o0) : -1;
        return a2 != -1 ? new g(b2, a2) : b2;
    }

    @Override // com.bumptech.glide.load.j.d
    @NonNull
    public DataSource c() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.j.d
    public void cancel() {
    }

    private static c a(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.bumptech.glide.c.a(context).h().a(), dVar, com.bumptech.glide.c.a(context).c(), context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.j.d
    public void b() {
        InputStream inputStream = this.q0;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.j.d
    public void a(@NonNull Priority priority, @NonNull d.a<? super InputStream> aVar) {
        try {
            this.q0 = d();
            aVar.a((d.a<? super InputStream>) this.q0);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable(r0, 3)) {
                Log.d(r0, "Failed to find thumbnail file", e);
            }
            aVar.a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.j.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }
}
