package c.f.a.e;

import c.f.a.f.c;
import java.io.File;
import okhttp3.d0;

/* compiled from: FileCallback.java */
/* loaded from: classes2.dex */
public abstract class d extends a<File> {

    /* renamed from: a  reason: collision with root package name */
    private c f2795a;

    public d() {
        this(null);
    }

    public d(String str) {
        this(null, str);
    }

    @Override // c.f.a.f.b
    public File convertResponse(d0 d0Var) throws Throwable {
        File convertResponse = this.f2795a.convertResponse(d0Var);
        d0Var.close();
        return convertResponse;
    }

    public d(String str, String str2) {
        this.f2795a = new c(str, str2);
        this.f2795a.a(this);
    }
}
