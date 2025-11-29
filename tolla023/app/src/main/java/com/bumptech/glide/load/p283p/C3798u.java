package com.bumptech.glide.load.p283p;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import java.io.File;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.u */
/* loaded from: classes.dex */
public class C3798u<Data> implements AbstractC3780n<String, Data> {

    /* renamed from: a */
    private final AbstractC3780n<Uri, Data> f14664a;

    /* renamed from: com.bumptech.glide.load.p.u$a */
    /* loaded from: classes.dex */
    public static final class C3799a implements AbstractC3782o<String, AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<String, AssetFileDescriptor> mo8349b(C3788r c3788r) {
            return new C3798u(c3788r.m14497d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.u$b */
    /* loaded from: classes.dex */
    public static class C3800b implements AbstractC3782o<String, ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<String, ParcelFileDescriptor> mo8349b(C3788r c3788r) {
            return new C3798u(c3788r.m14497d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.u$c */
    /* loaded from: classes.dex */
    public static class C3801c implements AbstractC3782o<String, InputStream> {
        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<String, InputStream> mo8349b(C3788r c3788r) {
            return new C3798u(c3788r.m14497d(Uri.class, InputStream.class));
        }
    }

    public C3798u(AbstractC3780n<Uri, Data> abstractC3780n) {
        this.f14664a = abstractC3780n;
    }

    /* renamed from: e */
    private static Uri m14483e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) != '/') {
            Uri parse = Uri.parse(str);
            if (parse.getScheme() != null) {
                return parse;
            }
        }
        return m14482f(str);
    }

    /* renamed from: f */
    private static Uri m14482f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<Data> mo8352b(String str, int i, int i2, C3615j c3615j) {
        Uri m14483e = m14483e(str);
        if (m14483e == null || !this.f14664a.mo8353a(m14483e)) {
            return null;
        }
        return this.f14664a.mo8352b(m14483e, i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(String str) {
        return true;
    }
}
