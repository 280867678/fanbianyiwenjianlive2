package p063c.p120j.p121a.p122a.p152l2;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C4602h0;
import java.io.InputStream;
import java.util.List;
import p063c.p120j.p121a.p122a.p152l2.AbstractC2219a;

/* renamed from: c.j.a.a.l2.b */
/* loaded from: classes.dex */
public final class C2220b<T extends AbstractC2219a<T>> implements C4602h0.AbstractC4603a<T> {

    /* renamed from: a */
    private final C4602h0.AbstractC4603a<? extends T> f9410a;

    /* renamed from: b */
    private final List<C2221c> f9411b;

    public C2220b(C4602h0.AbstractC4603a<? extends T> abstractC4603a, List<C2221c> list) {
        this.f9410a = abstractC4603a;
        this.f9411b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.C4602h0.AbstractC4603a
    /* renamed from: b */
    public T mo12103a(Uri uri, InputStream inputStream) {
        T mo12103a = this.f9410a.mo12103a(uri, inputStream);
        List<C2221c> list = this.f9411b;
        return (list == null || list.isEmpty()) ? mo12103a : (T) mo12103a.mo12615a(this.f9411b);
    }
}
