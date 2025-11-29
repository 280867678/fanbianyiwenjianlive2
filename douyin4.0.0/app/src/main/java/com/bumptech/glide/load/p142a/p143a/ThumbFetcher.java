package com.bumptech.glide.load.p142a.p143a;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p142a.ExifOrientationStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.a.c */
/* loaded from: classes.dex */
public class ThumbFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    private static final String f13198a = "MediaStoreThumbFetcher";

    /* renamed from: b */
    private final Uri f13199b;

    /* renamed from: c */
    private final ThumbnailStreamOpener f13200c;

    /* renamed from: d */
    private InputStream f13201d;

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: c */
    public void mo11774c() {
    }

    /* renamed from: a */
    public static ThumbFetcher m28447a(Context context, Uri uri) {
        return m28446a(context, uri, new C2042a(context.getContentResolver()));
    }

    /* renamed from: b */
    public static ThumbFetcher m28445b(Context context, Uri uri) {
        return m28446a(context, uri, new C2043b(context.getContentResolver()));
    }

    /* renamed from: a */
    private static ThumbFetcher m28446a(Context context, Uri uri, ThumbnailQuery dVar) {
        return new ThumbFetcher(uri, new ThumbnailStreamOpener(Glide.m28640b(context).m28627j().m28762a(), dVar, Glide.m28640b(context).m28637c(), context.getContentResolver()));
    }

    @VisibleForTesting
    ThumbFetcher(Uri uri, ThumbnailStreamOpener eVar) {
        this.f13199b = uri;
        this.f13200c = eVar;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: a */
    public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super InputStream> aVar) {
        try {
            this.f13201d = m28444e();
            aVar.mo27925a((DataFetcher.AbstractC2044a<? super InputStream>) this.f13201d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable(f13198a, 3)) {
                Log.d(f13198a, "Failed to find thumbnail file", e);
            }
            aVar.mo27926a((Exception) e);
        }
    }

    /* renamed from: e */
    private InputStream m28444e() throws FileNotFoundException {
        InputStream b = this.f13200c.m28440b(this.f13199b);
        int a = b != null ? this.f13200c.m28442a(this.f13199b) : -1;
        return a != -1 ? new ExifOrientationStream(b, a) : b;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    /* renamed from: b */
    public void mo11775b() {
        InputStream inputStream = this.f13201d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo11777a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p142a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo11773d() {
        return DataSource.LOCAL;
    }

    /* compiled from: ThumbFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.a.c$b */
    /* loaded from: classes.dex */
    static class C2043b implements ThumbnailQuery {

        /* renamed from: b */
        private static final String[] f13205b = {"_data"};

        /* renamed from: c */
        private static final String f13206c = "kind = 1 AND video_id = ?";

        /* renamed from: a */
        private final ContentResolver f13207a;

        C2043b(ContentResolver contentResolver) {
            this.f13207a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p142a.p143a.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo28443a(Uri uri) {
            return this.f13207a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f13205b, f13206c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.a.c$a */
    /* loaded from: classes.dex */
    static class C2042a implements ThumbnailQuery {

        /* renamed from: b */
        private static final String[] f13202b = {"_data"};

        /* renamed from: c */
        private static final String f13203c = "kind = 1 AND image_id = ?";

        /* renamed from: a */
        private final ContentResolver f13204a;

        C2042a(ContentResolver contentResolver) {
            this.f13204a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p142a.p143a.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo28443a(Uri uri) {
            return this.f13204a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f13202b, f13203c, new String[]{uri.getLastPathSegment()}, null);
        }
    }
}
