package com.bumptech.glide.load.p278p.p279y;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.data.p273o.C3522b;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p278p.AbstractC3709o;
import com.bumptech.glide.load.p278p.C3715r;
import com.bumptech.glide.p294s.C3941d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.d */
/* loaded from: classes.dex */
public final class C3745d<DataT> implements AbstractC3707n<Uri, DataT> {

    /* renamed from: a */
    private final Context f14509a;

    /* renamed from: b */
    private final AbstractC3707n<File, DataT> f14510b;

    /* renamed from: c */
    private final AbstractC3707n<Uri, DataT> f14511c;

    /* renamed from: d */
    private final Class<DataT> f14512d;

    /* renamed from: com.bumptech.glide.load.p.y.d$a */
    /* loaded from: classes.dex */
    private static abstract class AbstractC3746a<DataT> implements AbstractC3709o<Uri, DataT> {

        /* renamed from: a */
        private final Context f14513a;

        /* renamed from: b */
        private final Class<DataT> f14514b;

        AbstractC3746a(Context context, Class<DataT> cls) {
            this.f14513a = context;
            this.f14514b = cls;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public final AbstractC3707n<Uri, DataT> mo7540b(C3715r c3715r) {
            return new C3745d(this.f14513a, c3715r.m13586d(File.class, this.f14514b), c3715r.m13586d(Uri.class, this.f14514b), this.f14514b);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.y.d$b */
    /* loaded from: classes.dex */
    public static final class C3747b extends AbstractC3746a<ParcelFileDescriptor> {
        public C3747b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.y.d$c */
    /* loaded from: classes.dex */
    public static final class C3748c extends AbstractC3746a<InputStream> {
        public C3748c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.y.d$d */
    /* loaded from: classes.dex */
    public static final class C3749d<DataT> implements AbstractC3503d<DataT> {

        /* renamed from: a */
        private static final String[] f14515a = {"_data"};

        /* renamed from: b */
        private final Context f14516b;

        /* renamed from: c */
        private final AbstractC3707n<File, DataT> f14517c;

        /* renamed from: d */
        private final AbstractC3707n<Uri, DataT> f14518d;

        /* renamed from: e */
        private final Uri f14519e;

        /* renamed from: f */
        private final int f14520f;

        /* renamed from: g */
        private final int f14521g;

        /* renamed from: h */
        private final C3542j f14522h;

        /* renamed from: i */
        private final Class<DataT> f14523i;

        /* renamed from: j */
        private volatile boolean f14524j;

        /* renamed from: k */
        private volatile AbstractC3503d<DataT> f14525k;

        C3749d(Context context, AbstractC3707n<File, DataT> abstractC3707n, AbstractC3707n<Uri, DataT> abstractC3707n2, Uri uri, int i, int i2, C3542j c3542j, Class<DataT> cls) {
            this.f14516b = context.getApplicationContext();
            this.f14517c = abstractC3707n;
            this.f14518d = abstractC3707n2;
            this.f14519e = uri;
            this.f14520f = i;
            this.f14521g = i2;
            this.f14522h = c3542j;
            this.f14523i = cls;
        }

        /* renamed from: c */
        private AbstractC3707n.C3708a<DataT> m13554c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f14517c.mo7543b(m13551g(this.f14519e), this.f14520f, this.f14521g, this.f14522h);
            }
            return this.f14518d.mo7543b(m13552f() ? MediaStore.setRequireOriginal(this.f14519e) : this.f14519e, this.f14520f, this.f14521g, this.f14522h);
        }

        /* renamed from: d */
        private AbstractC3503d<DataT> m13553d() {
            AbstractC3707n.C3708a<DataT> m13554c = m13554c();
            if (m13554c != null) {
                return m13554c.f14461c;
            }
            return null;
        }

        /* renamed from: f */
        private boolean m13552f() {
            return this.f14516b.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        /* renamed from: g */
        private File m13551g(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor query = this.f14516b.getContentResolver().query(uri, f14515a, null, null, null);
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

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: a */
        public Class<DataT> mo7547a() {
            return this.f14523i;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: b */
        public void mo7546b() {
            AbstractC3503d<DataT> abstractC3503d = this.f14525k;
            if (abstractC3503d != null) {
                abstractC3503d.mo7546b();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public void cancel() {
            this.f14524j = true;
            AbstractC3503d<DataT> abstractC3503d = this.f14525k;
            if (abstractC3503d != null) {
                abstractC3503d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: e */
        public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super DataT> abstractC3504a) {
            try {
                AbstractC3503d<DataT> m13553d = m13553d();
                if (m13553d == null) {
                    abstractC3504a.mo13592c(new IllegalArgumentException("Failed to build fetcher for: " + this.f14519e));
                    return;
                }
                this.f14525k = m13553d;
                if (this.f14524j) {
                    cancel();
                } else {
                    m13553d.mo7545e(enumC3448h, abstractC3504a);
                }
            } catch (FileNotFoundException e) {
                abstractC3504a.mo13592c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public EnumC3495a getDataSource() {
            return EnumC3495a.LOCAL;
        }
    }

    C3745d(Context context, AbstractC3707n<File, DataT> abstractC3707n, AbstractC3707n<Uri, DataT> abstractC3707n2, Class<DataT> cls) {
        this.f14509a = context.getApplicationContext();
        this.f14510b = abstractC3707n;
        this.f14511c = abstractC3707n2;
        this.f14512d = cls;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<DataT> mo7543b(Uri uri, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(uri), new C3749d(this.f14509a, this.f14510b, this.f14511c, uri, i, i2, c3542j, this.f14512d));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C3522b.m13955b(uri);
    }
}
