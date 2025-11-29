package com.bumptech.glide.load.p135a.p136a;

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
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p135a.ExifOrientationStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.a.c */
/* loaded from: classes.dex */
public class ThumbFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    private static final String f11454a = "MediaStoreThumbFetcher";

    /* renamed from: b */
    private final Uri f11455b;

    /* renamed from: c */
    private final ThumbnailStreamOpener f11456c;

    /* renamed from: d */
    private InputStream f11457d;

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: c */
    public void mo9394c() {
    }

    /* renamed from: a */
    public static ThumbFetcher m25314a(Context context, Uri uri) {
        return m25313a(context, uri, new C1758a(context.getContentResolver()));
    }

    /* renamed from: b */
    public static ThumbFetcher m25312b(Context context, Uri uri) {
        return m25313a(context, uri, new C1759b(context.getContentResolver()));
    }

    /* renamed from: a */
    private static ThumbFetcher m25313a(Context context, Uri uri, ThumbnailQuery dVar) {
        return new ThumbFetcher(uri, new ThumbnailStreamOpener(Glide.m25507b(context).m25494j().m25629a(), dVar, Glide.m25507b(context).m25504c(), context.getContentResolver()));
    }

    @VisibleForTesting
    ThumbFetcher(Uri uri, ThumbnailStreamOpener eVar) {
        this.f11455b = uri;
        this.f11456c = eVar;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: a */
    public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super InputStream> aVar) {
        try {
            this.f11457d = m25311e();
            aVar.mo24792a((DataFetcher.AbstractC1760a<? super InputStream>) this.f11457d);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable(f11454a, 3)) {
                Log.d(f11454a, "Failed to find thumbnail file", e);
            }
            aVar.mo24793a((Exception) e);
        }
    }

    /* renamed from: e */
    private InputStream m25311e() throws FileNotFoundException {
        InputStream b = this.f11456c.m25307b(this.f11455b);
        int a = b != null ? this.f11456c.m25309a(this.f11455b) : -1;
        return a != -1 ? new ExifOrientationStream(b, a) : b;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    /* renamed from: b */
    public void mo9395b() {
        InputStream inputStream = this.f11457d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo9397a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p135a.DataFetcher
    @NonNull
    /* renamed from: d */
    public DataSource mo9393d() {
        return DataSource.LOCAL;
    }

    /* compiled from: ThumbFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.a.c$b */
    /* loaded from: classes.dex */
    static class C1759b implements ThumbnailQuery {

        /* renamed from: b */
        private static final String[] f11461b = {"_data"};

        /* renamed from: c */
        private static final String f11462c = "kind = 1 AND video_id = ?";

        /* renamed from: a */
        private final ContentResolver f11463a;

        C1759b(ContentResolver contentResolver) {
            this.f11463a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p135a.p136a.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo25310a(Uri uri) {
            return this.f11463a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f11461b, f11462c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: ThumbFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.a.c$a */
    /* loaded from: classes.dex */
    static class C1758a implements ThumbnailQuery {

        /* renamed from: b */
        private static final String[] f11458b = {"_data"};

        /* renamed from: c */
        private static final String f11459c = "kind = 1 AND image_id = ?";

        /* renamed from: a */
        private final ContentResolver f11460a;

        C1758a(ContentResolver contentResolver) {
            this.f11460a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p135a.p136a.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo25310a(Uri uri) {
            return this.f11460a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f11458b, f11459c, new String[]{uri.getLastPathSegment()}, null);
        }
    }
}
