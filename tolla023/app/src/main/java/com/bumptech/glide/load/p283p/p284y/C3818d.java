package com.bumptech.glide.load.p283p.p284y;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.data.p278o.C3595b;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p283p.AbstractC3782o;
import com.bumptech.glide.load.p283p.C3788r;
import com.bumptech.glide.p299s.C4014d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.d */
/* loaded from: classes.dex */
public final class C3818d<DataT> implements AbstractC3780n<Uri, DataT> {

    /* renamed from: a */
    private final Context f14682a;

    /* renamed from: b */
    private final AbstractC3780n<File, DataT> f14683b;

    /* renamed from: c */
    private final AbstractC3780n<Uri, DataT> f14684c;

    /* renamed from: d */
    private final Class<DataT> f14685d;

    /* renamed from: com.bumptech.glide.load.p.y.d$a */
    /* loaded from: classes.dex */
    private static abstract class AbstractC3819a<DataT> implements AbstractC3782o<Uri, DataT> {

        /* renamed from: a */
        private final Context f14686a;

        /* renamed from: b */
        private final Class<DataT> f14687b;

        AbstractC3819a(Context context, Class<DataT> cls) {
            this.f14686a = context;
            this.f14687b = cls;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public final AbstractC3780n<Uri, DataT> mo8349b(C3788r c3788r) {
            return new C3818d(this.f14686a, c3788r.m14497d(File.class, this.f14687b), c3788r.m14497d(Uri.class, this.f14687b), this.f14687b);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.y.d$b */
    /* loaded from: classes.dex */
    public static final class C3820b extends AbstractC3819a<ParcelFileDescriptor> {
        public C3820b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.y.d$c */
    /* loaded from: classes.dex */
    public static final class C3821c extends AbstractC3819a<InputStream> {
        public C3821c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.y.d$d */
    /* loaded from: classes.dex */
    public static final class C3822d<DataT> implements AbstractC3576d<DataT> {

        /* renamed from: a */
        private static final String[] f14688a = {"_data"};

        /* renamed from: b */
        private final Context f14689b;

        /* renamed from: c */
        private final AbstractC3780n<File, DataT> f14690c;

        /* renamed from: d */
        private final AbstractC3780n<Uri, DataT> f14691d;

        /* renamed from: e */
        private final Uri f14692e;

        /* renamed from: f */
        private final int f14693f;

        /* renamed from: g */
        private final int f14694g;

        /* renamed from: h */
        private final C3615j f14695h;

        /* renamed from: i */
        private final Class<DataT> f14696i;

        /* renamed from: j */
        private volatile boolean f14697j;

        /* renamed from: k */
        private volatile AbstractC3576d<DataT> f14698k;

        C3822d(Context context, AbstractC3780n<File, DataT> abstractC3780n, AbstractC3780n<Uri, DataT> abstractC3780n2, Uri uri, int i, int i2, C3615j c3615j, Class<DataT> cls) {
            this.f14689b = context.getApplicationContext();
            this.f14690c = abstractC3780n;
            this.f14691d = abstractC3780n2;
            this.f14692e = uri;
            this.f14693f = i;
            this.f14694g = i2;
            this.f14695h = c3615j;
            this.f14696i = cls;
        }

        /* renamed from: c */
        private AbstractC3780n.C3781a<DataT> m14465c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f14690c.mo8352b(m14462g(this.f14692e), this.f14693f, this.f14694g, this.f14695h);
            }
            return this.f14691d.mo8352b(m14463f() ? MediaStore.setRequireOriginal(this.f14692e) : this.f14692e, this.f14693f, this.f14694g, this.f14695h);
        }

        /* renamed from: d */
        private AbstractC3576d<DataT> m14464d() {
            AbstractC3780n.C3781a<DataT> m14465c = m14465c();
            if (m14465c != null) {
                return m14465c.f14634c;
            }
            return null;
        }

        /* renamed from: f */
        private boolean m14463f() {
            return this.f14689b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        /* renamed from: g */
        private File m14462g(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor query = this.f14689b.getContentResolver().query(uri, f14688a, null, null, null);
                if (query == null || !query.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    query.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<DataT> mo8356a() {
            return this.f14696i;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
            AbstractC3576d<DataT> abstractC3576d = this.f14698k;
            if (abstractC3576d != null) {
                abstractC3576d.mo8355b();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
            this.f14697j = true;
            AbstractC3576d<DataT> abstractC3576d = this.f14698k;
            if (abstractC3576d != null) {
                abstractC3576d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super DataT> abstractC3577a) {
            try {
                AbstractC3576d<DataT> m14464d = m14464d();
                if (m14464d == null) {
                    abstractC3577a.mo14503c(new IllegalArgumentException("Failed to build fetcher for: " + this.f14692e));
                    return;
                }
                this.f14698k = m14464d;
                if (this.f14697j) {
                    cancel();
                } else {
                    m14464d.mo8354e(enumC3521h, abstractC3577a);
                }
            } catch (FileNotFoundException e) {
                abstractC3577a.mo14503c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return EnumC3568a.LOCAL;
        }
    }

    C3818d(Context context, AbstractC3780n<File, DataT> abstractC3780n, AbstractC3780n<Uri, DataT> abstractC3780n2, Class<DataT> cls) {
        this.f14682a = context.getApplicationContext();
        this.f14683b = abstractC3780n;
        this.f14684c = abstractC3780n2;
        this.f14685d = cls;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<DataT> mo8352b(Uri uri, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(uri), new C3822d(this.f14682a, this.f14683b, this.f14684c, uri, i, i2, c3615j, this.f14685d));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C3595b.m14866b(uri);
    }
}
