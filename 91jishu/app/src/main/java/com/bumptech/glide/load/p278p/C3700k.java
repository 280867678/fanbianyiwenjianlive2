package com.bumptech.glide.load.p278p;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.data.p273o.C3522b;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p294s.C3941d;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: com.bumptech.glide.load.p.k */
/* loaded from: classes.dex */
public final class C3700k implements AbstractC3707n<Uri, File> {

    /* renamed from: a */
    private final Context f14448a;

    /* renamed from: com.bumptech.glide.load.p.k$a */
    /* loaded from: classes.dex */
    public static final class C3701a implements AbstractC3709o<Uri, File> {

        /* renamed from: a */
        private final Context f14449a;

        public C3701a(Context context) {
            this.f14449a = context;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, File> mo7540b(C3715r c3715r) {
            return new C3700k(this.f14449a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.k$b */
    /* loaded from: classes.dex */
    public static class C3702b implements AbstractC3503d<File> {

        /* renamed from: a */
        private static final String[] f14450a = {"_data"};

        /* renamed from: b */
        private final Context f14451b;

        /* renamed from: c */
        private final Uri f14452c;

        C3702b(Context context, Uri uri) {
            this.f14451b = context;
            this.f14452c = uri;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: a */
        public Class<File> mo7547a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: b */
        public void mo7546b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: e */
        public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super File> abstractC3504a) {
            Cursor query = this.f14451b.getContentResolver().query(this.f14452c, f14450a, null, null, null);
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
                abstractC3504a.mo13591d(new File(str));
                return;
            }
            abstractC3504a.mo13592c(new FileNotFoundException("Failed to find file path for: " + this.f14452c));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public EnumC3495a getDataSource() {
            return EnumC3495a.LOCAL;
        }
    }

    public C3700k(Context context) {
        this.f14448a = context;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<File> mo7543b(Uri uri, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(uri), new C3702b(this.f14448a, uri));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(Uri uri) {
        return C3522b.m13955b(uri);
    }
}
