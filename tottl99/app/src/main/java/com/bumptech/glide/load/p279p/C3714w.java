package com.bumptech.glide.load.p279p;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.data.C3482a;
import com.bumptech.glide.load.data.C3494i;
import com.bumptech.glide.load.data.C3502n;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.p.w */
/* loaded from: classes.dex */
public class C3714w<Data> implements AbstractC3689n<Uri, Data> {

    /* renamed from: a */
    private static final Set<String> f14489a = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* renamed from: b */
    private final AbstractC3717c<Data> f14490b;

    /* renamed from: com.bumptech.glide.load.p.w$a */
    /* loaded from: classes.dex */
    public static final class C3715a implements AbstractC3691o<Uri, AssetFileDescriptor>, AbstractC3717c<AssetFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14491a;

        public C3715a(ContentResolver contentResolver) {
            this.f14491a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p279p.C3714w.AbstractC3717c
        /* renamed from: a */
        public AbstractC3485d<AssetFileDescriptor> mo13330a(Uri uri) {
            return new C3482a(this.f14491a, uri);
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, AssetFileDescriptor> mo13260b(C3697r c3697r) {
            return new C3714w(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.w$b */
    /* loaded from: classes.dex */
    public static class C3716b implements AbstractC3691o<Uri, ParcelFileDescriptor>, AbstractC3717c<ParcelFileDescriptor> {

        /* renamed from: a */
        private final ContentResolver f14492a;

        public C3716b(ContentResolver contentResolver) {
            this.f14492a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p279p.C3714w.AbstractC3717c
        /* renamed from: a */
        public AbstractC3485d<ParcelFileDescriptor> mo13330a(Uri uri) {
            return new C3494i(this.f14492a, uri);
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, ParcelFileDescriptor> mo13260b(C3697r c3697r) {
            return new C3714w(this);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.w$c */
    /* loaded from: classes.dex */
    public interface AbstractC3717c<Data> {
        /* renamed from: a */
        AbstractC3485d<Data> mo13330a(Uri uri);
    }

    /* renamed from: com.bumptech.glide.load.p.w$d */
    /* loaded from: classes.dex */
    public static class C3718d implements AbstractC3691o<Uri, InputStream>, AbstractC3717c<InputStream> {

        /* renamed from: a */
        private final ContentResolver f14493a;

        public C3718d(ContentResolver contentResolver) {
            this.f14493a = contentResolver;
        }

        @Override // com.bumptech.glide.load.p279p.C3714w.AbstractC3717c
        /* renamed from: a */
        public AbstractC3485d<InputStream> mo13330a(Uri uri) {
            return new C3502n(this.f14493a, uri);
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, InputStream> mo13260b(C3697r c3697r) {
            return new C3714w(this);
        }
    }

    public C3714w(AbstractC3717c<Data> abstractC3717c) {
        this.f14490b = abstractC3717c;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<Data> mo13256b(Uri uri, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(uri), this.f14490b.mo13330a(uri));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(Uri uri) {
        return f14489a.contains(uri.getScheme());
    }
}
