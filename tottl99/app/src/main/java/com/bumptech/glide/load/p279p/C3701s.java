package com.bumptech.glide.load.p279p;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.s */
/* loaded from: classes.dex */
public class C3701s<Data> implements AbstractC3689n<Integer, Data> {

    /* renamed from: a */
    private final AbstractC3689n<Uri, Data> f14478a;

    /* renamed from: b */
    private final Resources f14479b;

    /* renamed from: com.bumptech.glide.load.p.s$a */
    /* loaded from: classes.dex */
    public static final class C3702a implements AbstractC3691o<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        private final Resources f14480a;

        public C3702a(Resources resources) {
            this.f14480a = resources;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Integer, AssetFileDescriptor> mo13260b(C3697r c3697r) {
            return new C3701s(this.f14480a, c3697r.mo13316d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$b */
    /* loaded from: classes.dex */
    public static class C3703b implements AbstractC3691o<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        private final Resources f14481a;

        public C3703b(Resources resources) {
            this.f14481a = resources;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Integer, ParcelFileDescriptor> mo13260b(C3697r c3697r) {
            return new C3701s(this.f14481a, c3697r.mo13316d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$c */
    /* loaded from: classes.dex */
    public static class C3704c implements AbstractC3691o<Integer, InputStream> {

        /* renamed from: a */
        private final Resources f14482a;

        public C3704c(Resources resources) {
            this.f14482a = resources;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Integer, InputStream> mo13260b(C3697r c3697r) {
            return new C3701s(this.f14482a, c3697r.mo13316d(Uri.class, InputStream.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$d */
    /* loaded from: classes.dex */
    public static class C3705d implements AbstractC3691o<Integer, Uri> {

        /* renamed from: a */
        private final Resources f14483a;

        public C3705d(Resources resources) {
            this.f14483a = resources;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Integer, Uri> mo13260b(C3697r c3697r) {
            return new C3701s(this.f14483a, C3711v.m16577c());
        }
    }

    public C3701s(Resources resources, AbstractC3689n<Uri, Data> abstractC3689n) {
        this.f14479b = resources;
        this.f14478a = abstractC3689n;
    }

    /* renamed from: d */
    private Uri m16557d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f14479b.getResourcePackageName(num.intValue()) + '/' + this.f14479b.getResourceTypeName(num.intValue()) + '/' + this.f14479b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<Data> mo13256b(Integer num, int i, int i2, C3524j c3524j) {
        Uri m16557d = m16557d(num);
        if (m16557d == null) {
            return null;
        }
        return this.f14478a.mo13256b(m16557d, i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: e */
    public boolean mo13255a(Integer num) {
        return true;
    }
}
