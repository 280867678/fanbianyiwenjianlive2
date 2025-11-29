package com.bumptech.glide.load.p278p;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import java.io.File;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.u */
/* loaded from: classes.dex */
public class C3725u<Data> implements AbstractC3707n<String, Data> {

    /* renamed from: a */
    private final AbstractC3707n<Uri, Data> f14491a;

    /* renamed from: com.bumptech.glide.load.p.u$a */
    /* loaded from: classes.dex */
    public static final class C3726a implements AbstractC3709o<String, AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<String, AssetFileDescriptor> mo7540b(C3715r c3715r) {
            return new C3725u(c3715r.m13586d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.u$b */
    /* loaded from: classes.dex */
    public static class C3727b implements AbstractC3709o<String, ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<String, ParcelFileDescriptor> mo7540b(C3715r c3715r) {
            return new C3725u(c3715r.m13586d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.u$c */
    /* loaded from: classes.dex */
    public static class C3728c implements AbstractC3709o<String, InputStream> {
        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<String, InputStream> mo7540b(C3715r c3715r) {
            return new C3725u(c3715r.m13586d(Uri.class, InputStream.class));
        }
    }

    public C3725u(AbstractC3707n<Uri, Data> abstractC3707n) {
        this.f14491a = abstractC3707n;
    }

    /* renamed from: e */
    private static Uri m13572e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) != '/') {
            Uri parse = Uri.parse(str);
            if (parse.getScheme() != null) {
                return parse;
            }
        }
        return m13571f(str);
    }

    /* renamed from: f */
    private static Uri m13571f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<Data> mo7543b(String str, int i, int i2, C3542j c3542j) {
        Uri m13572e = m13572e(str);
        if (m13572e == null || !this.f14491a.mo7544a(m13572e)) {
            return null;
        }
        return this.f14491a.mo7543b(m13572e, i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(String str) {
        return true;
    }
}
