package com.bumptech.glide.load.p243a.p244a;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p243a.ExifOrientationStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.a.c */
/* loaded from: classes.dex */
public class ThumbFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    private final Uri f13716a;

    /* renamed from: b */
    private final ThumbnailStreamOpener f13717b;

    /* renamed from: c */
    private InputStream f13718c;

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: c */
    public void mo10701c() {
    }

    /* renamed from: a */
    public static ThumbFetcher m11107a(Context context, Uri uri) {
        return m11106a(context, uri, new C2737a(context.getContentResolver()));
    }

    /* renamed from: b */
    public static ThumbFetcher m11105b(Context context, Uri uri) {
        return m11106a(context, uri, new C2738b(context.getContentResolver()));
    }

    /* renamed from: a */
    private static ThumbFetcher m11106a(Context context, Uri uri, ThumbnailQuery dVar) {
        return new ThumbFetcher(uri, new ThumbnailStreamOpener(Glide.m11479a(context).m11460h().m11188a(), dVar, Glide.m11479a(context).m11471b(), context.getContentResolver()));
    }

    ThumbFetcher(Uri uri, ThumbnailStreamOpener eVar) {
        this.f13716a = uri;
        this.f13717b = eVar;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: a */
    public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super InputStream> aVar) {
        try {
            this.f13718c = m11104e();
            aVar.mo10726a((DataFetcher.AbstractC2739a<? super InputStream>) this.f13718c);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.mo10727a((Exception) e);
        }
    }

    /* renamed from: e */
    private InputStream m11104e() throws FileNotFoundException {
        InputStream b = this.f13717b.m11100b(this.f13716a);
        int a = b != null ? this.f13717b.m11102a(this.f13716a) : -1;
        return a != -1 ? new ExifOrientationStream(b, a) : b;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: b */
    public void mo10702b() {
        InputStream inputStream = this.f13718c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo10704a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.p243a.DataFetcher
    /* renamed from: d */
    public DataSource mo10700d() {
        return DataSource.LOCAL;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThumbFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.a.c$b */
    /* loaded from: classes.dex */
    public static class C2738b implements ThumbnailQuery {

        /* renamed from: b */
        private static final String[] f13721b = {"_data"};

        /* renamed from: a */
        private final ContentResolver f13722a;

        C2738b(ContentResolver contentResolver) {
            this.f13722a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p243a.p244a.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo11103a(Uri uri) {
            return this.f13722a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f13721b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThumbFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.a.c$a */
    /* loaded from: classes.dex */
    public static class C2737a implements ThumbnailQuery {

        /* renamed from: b */
        private static final String[] f13719b = {"_data"};

        /* renamed from: a */
        private final ContentResolver f13720a;

        C2737a(ContentResolver contentResolver) {
            this.f13720a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p243a.p244a.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo11103a(Uri uri) {
            return this.f13720a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f13719b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }
}
