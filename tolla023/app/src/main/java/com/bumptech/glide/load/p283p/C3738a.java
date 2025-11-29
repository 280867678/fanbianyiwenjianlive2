package com.bumptech.glide.load.p283p;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.data.C3584h;
import com.bumptech.glide.load.data.C3592m;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.a */
/* loaded from: classes.dex */
public class C3738a<Data> implements AbstractC3780n<Uri, Data> {

    /* renamed from: a */
    private static final int f14589a = 22;

    /* renamed from: b */
    private final AssetManager f14590b;

    /* renamed from: c */
    private final AbstractC3739a<Data> f14591c;

    /* renamed from: com.bumptech.glide.load.p.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3739a<Data> {
        /* renamed from: a */
        AbstractC3576d<Data> mo14551a(AssetManager assetManager, String str);
    }

    /* renamed from: com.bumptech.glide.load.p.a$b */
    /* loaded from: classes.dex */
    public static class C3740b implements AbstractC3782o<Uri, ParcelFileDescriptor>, AbstractC3739a<ParcelFileDescriptor> {

        /* renamed from: a */
        private final AssetManager f14592a;

        public C3740b(AssetManager assetManager) {
            this.f14592a = assetManager;
        }

        @Override // com.bumptech.glide.load.p283p.C3738a.AbstractC3739a
        /* renamed from: a */
        public AbstractC3576d<ParcelFileDescriptor> mo14551a(AssetManager assetManager, String str) {
            return new C3584h(assetManager, str);
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, ParcelFileDescriptor> mo8349b(C3788r c3788r) {
            return new C3738a(this.f14592a, this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.a$c */
    /* loaded from: classes.dex */
    public static class C3741c implements AbstractC3782o<Uri, InputStream>, AbstractC3739a<InputStream> {

        /* renamed from: a */
        private final AssetManager f14593a;

        public C3741c(AssetManager assetManager) {
            this.f14593a = assetManager;
        }

        @Override // com.bumptech.glide.load.p283p.C3738a.AbstractC3739a
        /* renamed from: a */
        public AbstractC3576d<InputStream> mo14551a(AssetManager assetManager, String str) {
            return new C3592m(assetManager, str);
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, InputStream> mo8349b(C3788r c3788r) {
            return new C3738a(this.f14593a, this);
        }
    }

    public C3738a(AssetManager assetManager, AbstractC3739a<Data> abstractC3739a) {
        this.f14590b = assetManager;
        this.f14591c = abstractC3739a;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<Data> mo8352b(Uri uri, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(uri), this.f14591c.mo14551a(this.f14590b, uri.toString().substring(f14589a)));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
