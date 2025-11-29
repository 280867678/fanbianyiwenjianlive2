package com.bumptech.glide.load.data.p274o;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.data.C3492g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.o.c */
/* loaded from: classes.dex */
public class C3505c implements AbstractC3485d<InputStream> {

    /* renamed from: a */
    private final Uri f14059a;

    /* renamed from: b */
    private final C3509e f14060b;

    /* renamed from: c */
    private InputStream f14061c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.o.c$a */
    /* loaded from: classes.dex */
    public static class C3506a implements AbstractC3508d {

        /* renamed from: a */
        private static final String[] f14062a = {"_data"};

        /* renamed from: b */
        private final ContentResolver f14063b;

        C3506a(ContentResolver contentResolver) {
            this.f14063b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.p274o.AbstractC3508d
        /* renamed from: a */
        public Cursor mo12990a(Uri uri) {
            return this.f14063b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f14062a, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.data.o.c$b */
    /* loaded from: classes.dex */
    public static class C3507b implements AbstractC3508d {

        /* renamed from: a */
        private static final String[] f14064a = {"_data"};

        /* renamed from: b */
        private final ContentResolver f14065b;

        C3507b(ContentResolver contentResolver) {
            this.f14065b = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.p274o.AbstractC3508d
        /* renamed from: a */
        public Cursor mo12990a(Uri uri) {
            return this.f14065b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f14064a, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    C3505c(Uri uri, C3509e c3509e) {
        this.f14059a = uri;
        this.f14060b = c3509e;
    }

    /* renamed from: c */
    private static C3505c m15993c(Context context, Uri uri, AbstractC3508d abstractC3508d) {
        return new C3505c(uri, new C3509e(ComponentCallbacks2C3418c.m15641d(context).mo12719k().mo12875g(), abstractC3508d, ComponentCallbacks2C3418c.m15641d(context).mo12714f(), context.getContentResolver()));
    }

    /* renamed from: d */
    public static C3505c m15994d(Context context, Uri uri) {
        return m15993c(context, uri, new C3506a(context.getContentResolver()));
    }

    /* renamed from: f */
    public static C3505c m15995f(Context context, Uri uri) {
        return m15993c(context, uri, new C3507b(context.getContentResolver()));
    }

    /* renamed from: g */
    private InputStream m15996g() {
        InputStream mo12992d = this.f14060b.mo12992d(this.f14059a);
        int mo12991a = mo12992d != null ? this.f14060b.mo12991a(this.f14059a) : -1;
        return mo12991a != -1 ? new C3492g(mo12992d, mo12991a) : mo12992d;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: a */
    public Class<InputStream> mo12949a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: b */
    public void mo12954b() {
        InputStream inputStream = this.f14061c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    /* renamed from: e */
    public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super InputStream> abstractC3486a) {
        try {
            InputStream m15996g = m15996g();
            this.f14061c = m15996g;
            abstractC3486a.mo12966d(m15996g);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            abstractC3486a.mo12965c(e);
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d
    public EnumC3477a getDataSource() {
        return EnumC3477a.LOCAL;
    }
}
