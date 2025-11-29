package com.bumptech.glide.load.p279p;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import java.io.File;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.u */
/* loaded from: classes.dex */
public class C3707u<Data> implements AbstractC3689n<String, Data> {

    /* renamed from: a */
    private final AbstractC3689n<Uri, Data> f14485a;

    /* renamed from: com.bumptech.glide.load.p.u$a */
    /* loaded from: classes.dex */
    public static final class C3708a implements AbstractC3691o<String, AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<String, AssetFileDescriptor> mo13260b(C3697r c3697r) {
            return new C3707u(c3697r.mo13316d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.u$b */
    /* loaded from: classes.dex */
    public static class C3709b implements AbstractC3691o<String, ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<String, ParcelFileDescriptor> mo13260b(C3697r c3697r) {
            return new C3707u(c3697r.mo13316d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* renamed from: com.bumptech.glide.load.p.u$c */
    /* loaded from: classes.dex */
    public static class C3710c implements AbstractC3691o<String, InputStream> {
        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<String, InputStream> mo13260b(C3697r c3697r) {
            return new C3707u(c3697r.mo13316d(Uri.class, InputStream.class));
        }
    }

    public C3707u(AbstractC3689n<Uri, Data> abstractC3689n) {
        this.f14485a = abstractC3689n;
    }

    /* renamed from: e */
    private static Uri m16568e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) != '/') {
            Uri parse = Uri.parse(str);
            if (parse.getScheme() != null) {
                return parse;
            }
        }
        return m16569f(str);
    }

    /* renamed from: f */
    private static Uri m16569f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<Data> mo13256b(String str, int i, int i2, C3524j c3524j) {
        Uri m16568e = m16568e(str);
        if (m16568e == null || !this.f14485a.mo13255a(m16568e)) {
            return null;
        }
        return this.f14485a.mo13256b(m16568e, i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(String str) {
        return true;
    }
}
