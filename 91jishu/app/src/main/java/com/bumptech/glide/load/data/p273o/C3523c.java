package com.bumptech.glide.load.data.p273o;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.data.C3510g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.o.c */
/* loaded from: classes.dex */
public class C3523c implements AbstractC3503d<InputStream> {

    /* renamed from: a */
    private final Uri f14065a;

    /* renamed from: b */
    private final C3527e f14066b;

    /* renamed from: c */
    private InputStream f14067c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.o.c$a */
    /* loaded from: classes.dex */
    public static class C3524a implements AbstractC3526d {

        /* renamed from: a */
        private static final String[] f14068a = {"_data"};

        /* renamed from: b */
        private final ContentResolver f14069b;

        C3524a(ContentResolver contentResolver) {
            this.f14069b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.p273o.AbstractC3526d
        /* renamed from: a */
        public Cursor mo13947a(Uri uri) {
            return this.f14069b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f14068a, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.o.c$b */
    /* loaded from: classes.dex */
    public static class C3525b implements AbstractC3526d {

        /* renamed from: a */
        private static final String[] f14070a = {"_data"};

        /* renamed from: b */
        private final ContentResolver f14071b;

        C3525b(ContentResolver contentResolver) {
            this.f14071b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.p273o.AbstractC3526d
        /* renamed from: a */
        public Cursor mo13947a(Uri uri) {
            return this.f14071b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f14070a, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    C3523c(Uri uri, C3527e c3527e) {
        this.f14065a = uri;
        this.f14066b = c3527e;
    }

    /* renamed from: c */
    private static C3523c m13951c(Context context, Uri uri, AbstractC3526d abstractC3526d) {
        return new C3523c(uri, new C3527e(ComponentCallbacks2C3436c.m14189d(context).m14182k().m14035g(), abstractC3526d, ComponentCallbacks2C3436c.m14189d(context).m14187f(), context.getContentResolver()));
    }

    /* renamed from: d */
    public static C3523c m13950d(Context context, Uri uri) {
        return m13951c(context, uri, new C3524a(context.getContentResolver()));
    }

    /* renamed from: f */
    public static C3523c m13949f(Context context, Uri uri) {
        return m13951c(context, uri, new C3525b(context.getContentResolver()));
    }

    /* renamed from: g */
    private InputStream m13948g() {
        InputStream m13943d = this.f14066b.m13943d(this.f14065a);
        int m13946a = m13943d != null ? this.f14066b.m13946a(this.f14065a) : -1;
        return m13946a != -1 ? new C3510g(m13943d, m13946a) : m13943d;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: a */
    public Class<InputStream> mo7547a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: b */
    public void mo7546b() {
        InputStream inputStream = this.f14067c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    /* renamed from: e */
    public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super InputStream> abstractC3504a) {
        try {
            InputStream m13948g = m13948g();
            this.f14067c = m13948g;
            abstractC3504a.mo13591d(m13948g);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            abstractC3504a.mo13592c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d
    public EnumC3495a getDataSource() {
        return EnumC3495a.LOCAL;
    }
}
