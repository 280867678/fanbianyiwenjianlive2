package com.bumptech.glide.load.p283p;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.s */
/* loaded from: classes.dex */
public class C3792s<Data> implements AbstractC3780n<Integer, Data> {

    /* renamed from: a */
    private final AbstractC3780n<Uri, Data> f14657a;

    /* renamed from: b */
    private final Resources f14658b;

    /* renamed from: com.bumptech.glide.load.p.s$a */
    /* loaded from: classes.dex */
    public static final class C3793a implements AbstractC3782o<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        private final Resources f14659a;

        public C3793a(Resources resources) {
            this.f14659a = resources;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Integer, AssetFileDescriptor> mo8349b(C3788r c3788r) {
            return new C3792s(this.f14659a, c3788r.m14497d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$b */
    /* loaded from: classes.dex */
    public static class C3794b implements AbstractC3782o<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        private final Resources f14660a;

        public C3794b(Resources resources) {
            this.f14660a = resources;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Integer, ParcelFileDescriptor> mo8349b(C3788r c3788r) {
            return new C3792s(this.f14660a, c3788r.m14497d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$c */
    /* loaded from: classes.dex */
    public static class C3795c implements AbstractC3782o<Integer, InputStream> {

        /* renamed from: a */
        private final Resources f14661a;

        public C3795c(Resources resources) {
            this.f14661a = resources;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Integer, InputStream> mo8349b(C3788r c3788r) {
            return new C3792s(this.f14661a, c3788r.m14497d(Uri.class, InputStream.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.s$d */
    /* loaded from: classes.dex */
    public static class C3796d implements AbstractC3782o<Integer, Uri> {

        /* renamed from: a */
        private final Resources f14662a;

        public C3796d(Resources resources) {
            this.f14662a = resources;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Integer, Uri> mo8349b(C3788r c3788r) {
            return new C3792s(this.f14662a, C3802v.m14481c());
        }
    }

    public C3792s(Resources resources, AbstractC3780n<Uri, Data> abstractC3780n) {
        this.f14658b = resources;
        this.f14657a = abstractC3780n;
    }

    /* renamed from: d */
    private Uri m14488d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f14658b.getResourcePackageName(num.intValue()) + '/' + this.f14658b.getResourceTypeName(num.intValue()) + '/' + this.f14658b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<Data> mo8352b(Integer num, int i, int i2, C3615j c3615j) {
        Uri m14488d = m14488d(num);
        if (m14488d == null) {
            return null;
        }
        return this.f14657a.mo8352b(m14488d, i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: e */
    public boolean mo8353a(Integer num) {
        return true;
    }
}
