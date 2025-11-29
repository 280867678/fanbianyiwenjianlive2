package com;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import arm.m9;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.util.List;

/* compiled from: ۖۖۖۖۢۢۢۖۢۢۢۢۖۖۖۖۖۖۖۖۢۖۢۖۖۢۢۢۖۖ */
/* renamed from: com.gy */
/* loaded from: classes6.dex */
public final class C7496gy implements AbstractC7495gx {

    /* renamed from: a */
    public final C17238y f24995a;

    /* renamed from: b */
    public final AbstractC7969js f24996b;

    /* renamed from: c */
    public final List<ImageHeaderParser> f24997c;

    public C7496gy(InputStream inputStream, List<ImageHeaderParser> list, m9 m9Var) {
        C11458rl.m33503a(m9Var, "Argument must not be null");
        this.f24996b = m9Var;
        C11458rl.m33503a(list, "Argument must not be null");
        this.f24997c = list;
        this.f24995a = new C17238y(inputStream, m9Var);
    }

    @Override // com.AbstractC7495gx
    /* renamed from: a */
    public Bitmap mo44604a(BitmapFactory.Options options) {
        return BitmapFactory.decodeStream(this.f24995a.m19043a(), null, options);
    }

    @Override // com.AbstractC7495gx
    /* renamed from: a */
    public EnumC12073tP mo44605a() {
        return C11458rl.m33492b(this.f24997c, this.f24995a.m19043a(), this.f24996b);
    }

    @Override // com.AbstractC7495gx
    /* renamed from: b */
    public void mo44603b() {
        this.f24995a.f54852a.m44025j();
    }

    @Override // com.AbstractC7495gx
    /* renamed from: c */
    public int mo44602c() {
        return C11458rl.m33500a(this.f24997c, this.f24995a.m19043a(), this.f24996b);
    }
}
