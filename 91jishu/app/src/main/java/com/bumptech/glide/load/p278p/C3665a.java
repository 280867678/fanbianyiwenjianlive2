package com.bumptech.glide.load.p278p;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.data.C3511h;
import com.bumptech.glide.load.data.C3519m;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p294s.C3941d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.a */
/* loaded from: classes.dex */
public class C3665a<Data> implements AbstractC3707n<Uri, Data> {

    /* renamed from: a */
    private static final int f14416a = 22;

    /* renamed from: b */
    private final AssetManager f14417b;

    /* renamed from: c */
    private final AbstractC3666a<Data> f14418c;

    /* renamed from: com.bumptech.glide.load.p.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3666a<Data> {
        /* renamed from: a */
        AbstractC3503d<Data> mo13640a(AssetManager assetManager, String str);
    }

    /* renamed from: com.bumptech.glide.load.p.a$b */
    /* loaded from: classes.dex */
    public static class C3667b implements AbstractC3709o<Uri, ParcelFileDescriptor>, AbstractC3666a<ParcelFileDescriptor> {

        /* renamed from: a */
        private final AssetManager f14419a;

        public C3667b(AssetManager assetManager) {
            this.f14419a = assetManager;
        }

        @Override // com.bumptech.glide.load.p278p.C3665a.AbstractC3666a
        /* renamed from: a */
        public AbstractC3503d<ParcelFileDescriptor> mo13640a(AssetManager assetManager, String str) {
            return new C3511h(assetManager, str);
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, ParcelFileDescriptor> mo7540b(C3715r c3715r) {
            return new C3665a(this.f14419a, this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.a$c */
    /* loaded from: classes.dex */
    public static class C3668c implements AbstractC3709o<Uri, InputStream>, AbstractC3666a<InputStream> {

        /* renamed from: a */
        private final AssetManager f14420a;

        public C3668c(AssetManager assetManager) {
            this.f14420a = assetManager;
        }

        @Override // com.bumptech.glide.load.p278p.C3665a.AbstractC3666a
        /* renamed from: a */
        public AbstractC3503d<InputStream> mo13640a(AssetManager assetManager, String str) {
            return new C3519m(assetManager, str);
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, InputStream> mo7540b(C3715r c3715r) {
            return new C3665a(this.f14420a, this);
        }
    }

    public C3665a(AssetManager assetManager, AbstractC3666a<Data> abstractC3666a) {
        this.f14417b = assetManager;
        this.f14418c = abstractC3666a;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<Data> mo7543b(Uri uri, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(uri), this.f14418c.mo13640a(this.f14417b, uri.toString().substring(f14416a)));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
