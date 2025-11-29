package p063c.p118i.p119a.p120a.p150l2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4529h0;
import java.io.InputStream;
import java.util.List;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2195a;

/* renamed from: c.i.a.a.l2.b */
/* loaded from: classes.dex */
public final class C2196b<T extends AbstractC2195a<T>> implements C4529h0.AbstractC4530a<T> {

    /* renamed from: a */
    private final C4529h0.AbstractC4530a<? extends T> f9382a;

    /* renamed from: b */
    private final List<C2197c> f9383b;

    public C2196b(C4529h0.AbstractC4530a<? extends T> abstractC4530a, List<C2197c> list) {
        this.f9382a = abstractC4530a;
        this.f9383b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.C4529h0.AbstractC4530a
    /* renamed from: b */
    public T mo11193a(Uri uri, InputStream inputStream) {
        T mo11193a = this.f9382a.mo11193a(uri, inputStream);
        List<C2197c> list = this.f9383b;
        return (list == null || list.isEmpty()) ? mo11193a : (T) mo11193a.mo11705a(this.f9383b);
    }
}
