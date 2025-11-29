package p063c.p118i.p119a.p120a.p150l2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4507h0;
import java.io.InputStream;
import java.util.List;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2177a;

/* renamed from: c.i.a.a.l2.b */
/* loaded from: classes.dex */
public final class C2178b<T extends AbstractC2177a<T>> implements C4507h0.AbstractC4508a<T> {

    /* renamed from: a */
    private final C4507h0.AbstractC4508a<? extends T> f9376a;

    /* renamed from: b */
    private final List<C2179c> f9377b;

    public C2178b(C4507h0.AbstractC4508a<? extends T> abstractC4508a, List<C2179c> list) {
        this.f9376a = abstractC4508a;
        this.f9377b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.C4507h0.AbstractC4508a
    /* renamed from: b */
    public T mo8204a(Uri uri, InputStream inputStream) {
        T mo8204a = this.f9376a.mo8204a(uri, inputStream);
        List<C2179c> list = this.f9377b;
        return (list == null || list.isEmpty()) ? mo8204a : (T) mo8204a.mo8203a(this.f9377b);
    }
}
