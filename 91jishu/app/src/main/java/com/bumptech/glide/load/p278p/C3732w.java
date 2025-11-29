package com.bumptech.glide.load.p278p;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.data.C3500a;
import com.bumptech.glide.load.data.C3512i;
import com.bumptech.glide.load.data.C3520n;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p294s.C3941d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.p.w */
/* loaded from: classes.dex */
public class C3732w<Data> implements AbstractC3707n<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14495a = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: b */
    private final AbstractC3735c<Data> f14496b;

    /* renamed from: com.bumptech.glide.load.p.w$a */
    /* loaded from: classes.dex */
    public static final class C3733a implements AbstractC3709o<Uri, AssetFileDescriptor>, AbstractC3735c<AssetFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14497a;

        public C3733a(ContentResolver contentResolver) {
            this.f14497a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p278p.C3732w.AbstractC3735c
        /* renamed from: a */
        public AbstractC3503d<AssetFileDescriptor> mo13566a(Uri uri) {
            return new C3500a(this.f14497a, uri);
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, AssetFileDescriptor> mo7540b(C3715r c3715r) {
            return new C3732w(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.w$b */
    /* loaded from: classes.dex */
    public static class C3734b implements AbstractC3709o<Uri, ParcelFileDescriptor>, AbstractC3735c<ParcelFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14498a;

        public C3734b(ContentResolver contentResolver) {
            this.f14498a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p278p.C3732w.AbstractC3735c
        /* renamed from: a */
        public AbstractC3503d<ParcelFileDescriptor> mo13566a(Uri uri) {
            return new C3512i(this.f14498a, uri);
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, ParcelFileDescriptor> mo7540b(C3715r c3715r) {
            return new C3732w(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC3735c<Data> {
        /* renamed from: a */
        AbstractC3503d<Data> mo13566a(Uri uri);
    }

    /* renamed from: com.bumptech.glide.load.p.w$d */
    /* loaded from: classes.dex */
    public static class C3736d implements AbstractC3709o<Uri, InputStream>, AbstractC3735c<InputStream> {

        /* renamed from: a */
        private final ContentResolver f14499a;

        public C3736d(ContentResolver contentResolver) {
            this.f14499a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p278p.C3732w.AbstractC3735c
        /* renamed from: a */
        public AbstractC3503d<InputStream> mo13566a(Uri uri) {
            return new C3520n(this.f14499a, uri);
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, InputStream> mo7540b(C3715r c3715r) {
            return new C3732w(this);
        }
    }

    public C3732w(AbstractC3735c<Data> abstractC3735c) {
        this.f14496b = abstractC3735c;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<Data> mo7543b(Uri uri, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(uri), this.f14496b.mo13566a(uri));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(Uri uri) {
        return f14495a.contains(uri.getScheme());
    }
}
