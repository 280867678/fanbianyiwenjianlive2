package com.bumptech.glide.load.data.p278o;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.data.C3583g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.o.c */
/* loaded from: classes.dex */
public class C3596c implements AbstractC3576d<InputStream> {

    /* renamed from: a */
    private final Uri f14238a;

    /* renamed from: b */
    private final C3600e f14239b;

    /* renamed from: c */
    private InputStream f14240c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.o.c$a */
    /* loaded from: classes.dex */
    public static class C3597a implements AbstractC3599d {

        /* renamed from: a */
        private static final String[] f14241a = {"_data"};

        /* renamed from: b */
        private final ContentResolver f14242b;

        C3597a(ContentResolver contentResolver) {
            this.f14242b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.p278o.AbstractC3599d
        /* renamed from: a */
        public Cursor mo14858a(Uri uri) {
            return this.f14242b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f14241a, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.o.c$b */
    /* loaded from: classes.dex */
    public static class C3598b implements AbstractC3599d {

        /* renamed from: a */
        private static final String[] f14243a = {"_data"};

        /* renamed from: b */
        private final ContentResolver f14244b;

        C3598b(ContentResolver contentResolver) {
            this.f14244b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.p278o.AbstractC3599d
        /* renamed from: a */
        public Cursor mo14858a(Uri uri) {
            return this.f14244b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f14243a, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    C3596c(Uri uri, C3600e c3600e) {
        this.f14238a = uri;
        this.f14239b = c3600e;
    }

    /* renamed from: c */
    private static C3596c m14862c(Context context, Uri uri, AbstractC3599d abstractC3599d) {
        return new C3596c(uri, new C3600e(ComponentCallbacks2C3509c.m15100d(context).m15093k().m14946g(), abstractC3599d, ComponentCallbacks2C3509c.m15100d(context).m15098f(), context.getContentResolver()));
    }

    /* renamed from: d */
    public static C3596c m14861d(Context context, Uri uri) {
        return m14862c(context, uri, new C3597a(context.getContentResolver()));
    }

    /* renamed from: f */
    public static C3596c m14860f(Context context, Uri uri) {
        return m14862c(context, uri, new C3598b(context.getContentResolver()));
    }

    /* renamed from: g */
    private InputStream m14859g() {
        InputStream m14854d = this.f14239b.m14854d(this.f14238a);
        int m14857a = m14854d != null ? this.f14239b.m14857a(this.f14238a) : -1;
        return m14857a != -1 ? new C3583g(m14854d, m14857a) : m14854d;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: a */
    public Class<InputStream> mo8356a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: b */
    public void mo8355b() {
        InputStream inputStream = this.f14240c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    /* renamed from: e */
    public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super InputStream> abstractC3577a) {
        try {
            InputStream m14859g = m14859g();
            this.f14240c = m14859g;
            abstractC3577a.mo14502d(m14859g);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            abstractC3577a.mo14503c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d
    public EnumC3568a getDataSource() {
        return EnumC3568a.LOCAL;
    }
}
