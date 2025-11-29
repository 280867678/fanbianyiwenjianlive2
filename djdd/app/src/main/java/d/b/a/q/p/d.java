package d.b.a.q.p;

import a.b.a.g0;
import d.b.a.q.k;
import d.b.a.q.p.a0.a;
import java.io.File;

/* compiled from: DataCacheWriter.java */
/* loaded from: classes.dex */
class d<DataType> implements a.b {

    /* renamed from: a  reason: collision with root package name */
    private final d.b.a.q.d<DataType> f6604a;

    /* renamed from: b  reason: collision with root package name */
    private final DataType f6605b;

    /* renamed from: c  reason: collision with root package name */
    private final k f6606c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(d.b.a.q.d<DataType> dVar, DataType datatype, k kVar) {
        this.f6604a = dVar;
        this.f6605b = datatype;
        this.f6606c = kVar;
    }

    @Override // d.b.a.q.p.a0.a.b
    public boolean a(@g0 File file) {
        return this.f6604a.a(this.f6605b, file, this.f6606c);
    }
}
