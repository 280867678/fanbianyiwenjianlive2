package com.bumptech.glide.load.p278p;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.s */
/* loaded from: classes.dex */
public class C3719s<Data> implements AbstractC3707n<Integer, Data> {

    /* renamed from: a */
    private final AbstractC3707n<Uri, Data> f14484a;

    /* renamed from: b */
    private final Resources f14485b;

    /* renamed from: com.bumptech.glide.load.p.s$a */
    /* loaded from: classes.dex */
    public static final class C3720a implements AbstractC3709o<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        private final Resources f14486a;

        public C3720a(Resources resources) {
            this.f14486a = resources;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Integer, AssetFileDescriptor> mo7540b(C3715r c3715r) {
            return new C3719s(this.f14486a, c3715r.m13586d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$b */
    /* loaded from: classes.dex */
    public static class C3721b implements AbstractC3709o<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        private final Resources f14487a;

        public C3721b(Resources resources) {
            this.f14487a = resources;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Integer, ParcelFileDescriptor> mo7540b(C3715r c3715r) {
            return new C3719s(this.f14487a, c3715r.m13586d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$c */
    /* loaded from: classes.dex */
    public static class C3722c implements AbstractC3709o<Integer, InputStream> {

        /* renamed from: a */
        private final Resources f14488a;

        public C3722c(Resources resources) {
            this.f14488a = resources;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Integer, InputStream> mo7540b(C3715r c3715r) {
            return new C3719s(this.f14488a, c3715r.m13586d(Uri.class, InputStream.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$d */
    /* loaded from: classes.dex */
    public static class C3723d implements AbstractC3709o<Integer, Uri> {

        /* renamed from: a */
        private final Resources f14489a;

        public C3723d(Resources resources) {
            this.f14489a = resources;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Integer, Uri> mo7540b(C3715r c3715r) {
            return new C3719s(this.f14489a, C3729v.m13570c());
        }
    }

    public C3719s(Resources resources, AbstractC3707n<Uri, Data> abstractC3707n) {
        this.f14485b = resources;
        this.f14484a = abstractC3707n;
    }

    /* renamed from: d */
    private Uri m13577d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f14485b.getResourcePackageName(num.intValue()) + '/' + this.f14485b.getResourceTypeName(num.intValue()) + '/' + this.f14485b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<Data> mo7543b(Integer num, int i, int i2, C3542j c3542j) {
        Uri m13577d = m13577d(num);
        if (m13577d == null) {
            return null;
        }
        return this.f14484a.mo7543b(m13577d, i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: e */
    public boolean mo7544a(Integer num) {
        return true;
    }
}
