package com.bumptech.glide.load.data.mediastore;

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
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.ExifOrientationStream;
import com.lody.virtual.client.hook.providers.MediaProviderHook;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class ThumbFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    public final Uri f11445a;

    /* renamed from: b */
    public final ThumbnailStreamOpener f11446b;

    /* renamed from: c */
    public InputStream f11447c;

    /* loaded from: classes.dex */
    static class ImageThumbnailQuery implements ThumbnailQuery {

        /* renamed from: a */
        public static final String[] f11448a = {MediaProviderHook.COLUMN_NAME};

        /* renamed from: b */
        public final ContentResolver f11449b;

        public ImageThumbnailQuery(ContentResolver contentResolver) {
            this.f11449b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo32976a(Uri uri) {
            return this.f11449b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f11448a, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* loaded from: classes.dex */
    static class VideoThumbnailQuery implements ThumbnailQuery {

        /* renamed from: a */
        public static final String[] f11450a = {MediaProviderHook.COLUMN_NAME};

        /* renamed from: b */
        public final ContentResolver f11451b;

        public VideoThumbnailQuery(ContentResolver contentResolver) {
            this.f11451b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.ThumbnailQuery
        /* renamed from: a */
        public Cursor mo32976a(Uri uri) {
            return this.f11451b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f11450a, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @VisibleForTesting
    public ThumbFetcher(Uri uri, ThumbnailStreamOpener thumbnailStreamOpener) {
        this.f11445a = uri;
        this.f11446b = thumbnailStreamOpener;
    }

    /* renamed from: a */
    public static ThumbFetcher m32980a(Context context, Uri uri) {
        return m32979a(context, uri, new ImageThumbnailQuery(context.getContentResolver()));
    }

    /* renamed from: b */
    public static ThumbFetcher m32978b(Context context, Uri uri) {
        return m32979a(context, uri, new VideoThumbnailQuery(context.getContentResolver()));
    }

    /* renamed from: c */
    public final InputStream m32977c() throws FileNotFoundException {
        InputStream c = this.f11446b.m32972c(this.f11445a);
        int a = c != null ? this.f11446b.m32975a(this.f11445a) : -1;
        return a != -1 ? new ExifOrientationStream(c, a) : c;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    /* renamed from: a */
    public static ThumbFetcher m32979a(Context context, Uri uri, ThumbnailQuery thumbnailQuery) {
        return new ThumbFetcher(uri, new ThumbnailStreamOpener(Glide.m33215a(context).m33198g().m33174a(), thumbnailQuery, Glide.m33215a(context).m33208b(), context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: b */
    public void mo14517b() {
        InputStream inputStream = this.f11447c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    /* renamed from: a */
    public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super InputStream> dataCallback) {
        try {
            this.f11447c = m32977c();
            dataCallback.mo32635a((DataFetcher.DataCallback<? super InputStream>) this.f11447c);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            dataCallback.mo32636a((Exception) e);
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo14519a() {
        return InputStream.class;
    }
}
