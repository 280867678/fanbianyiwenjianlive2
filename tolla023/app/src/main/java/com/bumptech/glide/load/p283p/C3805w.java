package com.bumptech.glide.load.p283p;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.data.C3573a;
import com.bumptech.glide.load.data.C3585i;
import com.bumptech.glide.load.data.C3593n;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.p.w */
/* loaded from: classes.dex */
public class C3805w<Data> implements AbstractC3780n<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14668a = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: b */
    private final AbstractC3808c<Data> f14669b;

    /* renamed from: com.bumptech.glide.load.p.w$a */
    /* loaded from: classes.dex */
    public static final class C3806a implements AbstractC3782o<Uri, AssetFileDescriptor>, AbstractC3808c<AssetFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14670a;

        public C3806a(ContentResolver contentResolver) {
            this.f14670a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p283p.C3805w.AbstractC3808c
        /* renamed from: a */
        public AbstractC3576d<AssetFileDescriptor> mo14477a(Uri uri) {
            return new C3573a(this.f14670a, uri);
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, AssetFileDescriptor> mo8349b(C3788r c3788r) {
            return new C3805w(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.w$b */
    /* loaded from: classes.dex */
    public static class C3807b implements AbstractC3782o<Uri, ParcelFileDescriptor>, AbstractC3808c<ParcelFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14671a;

        public C3807b(ContentResolver contentResolver) {
            this.f14671a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p283p.C3805w.AbstractC3808c
        /* renamed from: a */
        public AbstractC3576d<ParcelFileDescriptor> mo14477a(Uri uri) {
            return new C3585i(this.f14671a, uri);
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, ParcelFileDescriptor> mo8349b(C3788r c3788r) {
            return new C3805w(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC3808c<Data> {
        /* renamed from: a */
        AbstractC3576d<Data> mo14477a(Uri uri);
    }

    /* renamed from: com.bumptech.glide.load.p.w$d */
    /* loaded from: classes.dex */
    public static class C3809d implements AbstractC3782o<Uri, InputStream>, AbstractC3808c<InputStream> {

        /* renamed from: a */
        private final ContentResolver f14672a;

        public C3809d(ContentResolver contentResolver) {
            this.f14672a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p283p.C3805w.AbstractC3808c
        /* renamed from: a */
        public AbstractC3576d<InputStream> mo14477a(Uri uri) {
            return new C3593n(this.f14672a, uri);
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, InputStream> mo8349b(C3788r c3788r) {
            return new C3805w(this);
        }
    }

    public C3805w(AbstractC3808c<Data> abstractC3808c) {
        this.f14669b = abstractC3808c;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<Data> mo8352b(Uri uri, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(uri), this.f14669b.mo14477a(uri));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(Uri uri) {
        return f14668a.contains(uri.getScheme());
    }
}
