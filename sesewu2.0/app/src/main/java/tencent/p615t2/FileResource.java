package tencent.p615t2;

import java.io.File;
import java.util.Objects;
import tencent.p305j2.Resource;

/* JADX WARN: Incorrect class signature, class is equals to this class: Ltencent/t2/b<Ljava/io/File;>; */
/* renamed from: tencent.t2.b */
/* loaded from: classes.dex */
public class FileResource implements Resource {

    /* renamed from: a */
    public final T f20451a;

    /* JADX WARN: Multi-variable type inference failed */
    public FileResource(File file) {
        Objects.requireNonNull(file, "Argument must not be null");
        this.f20451a = file;
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class mo3144b() {
        return this.f20451a.getClass();
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public void mo3143c() {
    }

    @Override // tencent.p305j2.Resource
    public final Object get() {
        return this.f20451a;
    }

    @Override // tencent.p305j2.Resource
    public final /* bridge */ /* synthetic */ int getSize() {
        return 1;
    }
}
