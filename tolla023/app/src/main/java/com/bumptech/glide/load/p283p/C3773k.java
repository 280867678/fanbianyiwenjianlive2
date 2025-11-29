package com.bumptech.glide.load.p283p;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.data.p278o.C3595b;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: com.bumptech.glide.load.p.k */
/* loaded from: classes.dex */
public final class C3773k implements AbstractC3780n<Uri, File> {

    /* renamed from: a */
    private final Context f14621a;

    /* renamed from: com.bumptech.glide.load.p.k$a */
    /* loaded from: classes.dex */
    public static final class C3774a implements AbstractC3782o<Uri, File> {

        /* renamed from: a */
        private final Context f14622a;

        public C3774a(Context context) {
            this.f14622a = context;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, File> mo8349b(C3788r c3788r) {
            return new C3773k(this.f14622a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.k$b */
    /* loaded from: classes.dex */
    public static class C3775b implements AbstractC3576d<File> {

        /* renamed from: a */
        private static final String[] f14623a = {"_data"};

        /* renamed from: b */
        private final Context f14624b;

        /* renamed from: c */
        private final Uri f14625c;

        C3775b(Context context, Uri uri) {
            this.f14624b = context;
            this.f14625c = uri;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<File> mo8356a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super File> abstractC3577a) {
            Cursor query = this.f14624b.getContentResolver().query(this.f14625c, f14623a, null, null, null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (!TextUtils.isEmpty(str)) {
                abstractC3577a.mo14502d(new File(str));
                return;
            }
            abstractC3577a.mo14503c(new FileNotFoundException("Failed to find file path for: " + this.f14625c));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return EnumC3568a.LOCAL;
        }
    }

    public C3773k(Context context) {
        this.f14621a = context;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<File> mo8352b(Uri uri, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(uri), new C3775b(this.f14621a, uri));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(Uri uri) {
        return C3595b.m14866b(uri);
    }
}
