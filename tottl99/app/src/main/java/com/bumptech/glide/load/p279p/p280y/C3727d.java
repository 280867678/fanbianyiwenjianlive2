package com.bumptech.glide.load.p279p.p280y;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.data.p274o.C3504b;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p279p.AbstractC3691o;
import com.bumptech.glide.load.p279p.C3697r;
import com.bumptech.glide.p295s.C3923d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.d */
/* loaded from: classes.dex */
public final class C3727d<DataT> implements AbstractC3689n<Uri, DataT> {

    /* renamed from: a */
    private final Context f14503a;

    /* renamed from: b */
    private final AbstractC3689n<File, DataT> f14504b;

    /* renamed from: c */
    private final AbstractC3689n<Uri, DataT> f14505c;

    /* renamed from: d */
    private final Class<DataT> f14506d;

    /* renamed from: com.bumptech.glide.load.p.y.d$a */
    /* loaded from: classes.dex */
    private static abstract class AbstractC3728a<DataT> implements AbstractC3691o<Uri, DataT> {

        /* renamed from: a */
        private final Context f14507a;

        /* renamed from: b */
        private final Class<DataT> f14508b;

        AbstractC3728a(Context context, Class<DataT> cls) {
            this.f14507a = context;
            this.f14508b = cls;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public final AbstractC3689n<Uri, DataT> mo13260b(C3697r c3697r) {
            return new C3727d(this.f14507a, c3697r.mo13316d(File.class, this.f14508b), c3697r.mo13316d(Uri.class, this.f14508b), this.f14508b);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.y.d$b */
    /* loaded from: classes.dex */
    public static final class C3729b extends AbstractC3728a<ParcelFileDescriptor> {
        public C3729b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.y.d$c */
    /* loaded from: classes.dex */
    public static final class C3730c extends AbstractC3728a<InputStream> {
        public C3730c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.y.d$d */
    /* loaded from: classes.dex */
    public static final class C3731d<DataT> implements AbstractC3485d<DataT> {

        /* renamed from: a */
        private static final String[] f14509a = {"_data"};

        /* renamed from: b */
        private final Context f14510b;

        /* renamed from: c */
        private final AbstractC3689n<File, DataT> f14511c;

        /* renamed from: d */
        private final AbstractC3689n<Uri, DataT> f14512d;

        /* renamed from: e */
        private final Uri f14513e;

        /* renamed from: f */
        private final int f14514f;

        /* renamed from: g */
        private final int f14515g;

        /* renamed from: h */
        private final C3524j f14516h;

        /* renamed from: i */
        private final Class<DataT> f14517i;

        /* renamed from: j */
        private volatile boolean f14518j;

        /* renamed from: k */
        private volatile AbstractC3485d<DataT> f14519k;

        C3731d(Context context, AbstractC3689n<File, DataT> abstractC3689n, AbstractC3689n<Uri, DataT> abstractC3689n2, Uri uri, int i, int i2, C3524j c3524j, Class<DataT> cls) {
            this.f14510b = context.getApplicationContext();
            this.f14511c = abstractC3689n;
            this.f14512d = abstractC3689n2;
            this.f14513e = uri;
            this.f14514f = i;
            this.f14515g = i2;
            this.f14516h = c3524j;
            this.f14517i = cls;
        }

        /* renamed from: c */
        private AbstractC3689n.C3690a<DataT> m16622c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f14511c.mo13256b(m16625g(this.f14513e), this.f14514f, this.f14515g, this.f14516h);
            }
            return this.f14512d.mo13256b(m16624f() ? MediaStore.setRequireOriginal(this.f14513e) : this.f14513e, this.f14514f, this.f14515g, this.f14516h);
        }

        /* renamed from: d */
        private AbstractC3485d<DataT> m16623d() {
            AbstractC3689n.C3690a<DataT> m16622c = m16622c();
            if (m16622c != null) {
                return m16622c.f14455c;
            }
            return null;
        }

        /* renamed from: f */
        private boolean m16624f() {
            return this.f14510b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        /* renamed from: g */
        private File m16625g(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor query = this.f14510b.getContentResolver().query(uri, f14509a, null, null, null);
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

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<DataT> mo12949a() {
            return this.f14517i;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
            AbstractC3485d<DataT> abstractC3485d = this.f14519k;
            if (abstractC3485d != null) {
                abstractC3485d.mo12954b();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
            this.f14518j = true;
            AbstractC3485d<DataT> abstractC3485d = this.f14519k;
            if (abstractC3485d != null) {
                abstractC3485d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super DataT> abstractC3486a) {
            try {
                AbstractC3485d<DataT> m16623d = m16623d();
                if (m16623d == null) {
                    abstractC3486a.mo12965c(new IllegalArgumentException("Failed to build fetcher for: " + this.f14513e));
                    return;
                }
                this.f14519k = m16623d;
                if (this.f14518j) {
                    cancel();
                } else {
                    m16623d.mo12958e(enumC3430h, abstractC3486a);
                }
            } catch (FileNotFoundException e) {
                abstractC3486a.mo12965c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return EnumC3477a.LOCAL;
        }
    }

    C3727d(Context context, AbstractC3689n<File, DataT> abstractC3689n, AbstractC3689n<Uri, DataT> abstractC3689n2, Class<DataT> cls) {
        this.f14503a = context.getApplicationContext();
        this.f14504b = abstractC3689n;
        this.f14505c = abstractC3689n2;
        this.f14506d = cls;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<DataT> mo13256b(Uri uri, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(uri), new C3731d(this.f14503a, this.f14504b, this.f14505c, uri, i, i2, c3524j, this.f14506d));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C3504b.m15989b(uri);
    }
}
