package com.bumptech.glide.load.p279p;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.data.C3493h;
import com.bumptech.glide.load.data.C3501m;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.a */
/* loaded from: classes.dex */
public class C3647a<Data> implements AbstractC3689n<Uri, Data> {

    /* renamed from: a */
    private static final int f14410a = 22;

    /* renamed from: b */
    private final AssetManager f14411b;

    /* renamed from: c */
    private final AbstractC3648a<Data> f14412c;

    /* renamed from: com.bumptech.glide.load.p.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3648a<Data> {
        /* renamed from: a */
        AbstractC3485d<Data> mo13259a(AssetManager assetManager, String str);
    }

    /* renamed from: com.bumptech.glide.load.p.a$b */
    /* loaded from: classes.dex */
    public static class C3649b implements AbstractC3691o<Uri, ParcelFileDescriptor>, AbstractC3648a<ParcelFileDescriptor> {

        /* renamed from: a */
        private final AssetManager f14413a;

        public C3649b(AssetManager assetManager) {
            this.f14413a = assetManager;
        }

        @Override // com.bumptech.glide.load.p279p.C3647a.AbstractC3648a
        /* renamed from: a */
        public AbstractC3485d<ParcelFileDescriptor> mo13259a(AssetManager assetManager, String str) {
            return new C3493h(assetManager, str);
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, ParcelFileDescriptor> mo13260b(C3697r c3697r) {
            return new C3647a(this.f14413a, this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.a$c */
    /* loaded from: classes.dex */
    public static class C3650c implements AbstractC3691o<Uri, InputStream>, AbstractC3648a<InputStream> {

        /* renamed from: a */
        private final AssetManager f14414a;

        public C3650c(AssetManager assetManager) {
            this.f14414a = assetManager;
        }

        @Override // com.bumptech.glide.load.p279p.C3647a.AbstractC3648a
        /* renamed from: a */
        public AbstractC3485d<InputStream> mo13259a(AssetManager assetManager, String str) {
            return new C3501m(assetManager, str);
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, InputStream> mo13260b(C3697r c3697r) {
            return new C3647a(this.f14414a, this);
        }
    }

    public C3647a(AssetManager assetManager, AbstractC3648a<Data> abstractC3648a) {
        this.f14411b = assetManager;
        this.f14412c = abstractC3648a;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<Data> mo13256b(Uri uri, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(uri), this.f14412c.mo13259a(this.f14411b, uri.toString().substring(f14410a)));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
