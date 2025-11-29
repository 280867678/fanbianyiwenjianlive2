package com.bumptech.glide.load.p279p;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.data.p274o.C3504b;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: com.bumptech.glide.load.p.k */
/* loaded from: classes.dex */
public final class C3682k implements AbstractC3689n<Uri, File> {

    /* renamed from: a */
    private final Context f14442a;

    /* renamed from: com.bumptech.glide.load.p.k$a */
    /* loaded from: classes.dex */
    public static final class C3683a implements AbstractC3691o<Uri, File> {

        /* renamed from: a */
        private final Context f14443a;

        public C3683a(Context context) {
            this.f14443a = context;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, File> mo13260b(C3697r c3697r) {
            return new C3682k(this.f14443a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.k$b */
    /* loaded from: classes.dex */
    public static class C3684b implements AbstractC3485d<File> {

        /* renamed from: a */
        private static final String[] f14444a = {"_data"};

        /* renamed from: b */
        private final Context f14445b;

        /* renamed from: c */
        private final Uri f14446c;

        C3684b(Context context, Uri uri) {
            this.f14445b = context;
            this.f14446c = uri;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<File> mo12949a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super File> abstractC3486a) {
            Cursor query = this.f14445b.getContentResolver().query(this.f14446c, f14444a, null, null, null);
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
                abstractC3486a.mo12966d(new File(str));
                return;
            }
            abstractC3486a.mo12965c(new FileNotFoundException("Failed to find file path for: " + this.f14446c));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return EnumC3477a.LOCAL;
        }
    }

    public C3682k(Context context) {
        this.f14442a = context;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<File> mo13256b(Uri uri, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(uri), new C3684b(this.f14442a, uri));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(Uri uri) {
        return C3504b.m15989b(uri);
    }
}
