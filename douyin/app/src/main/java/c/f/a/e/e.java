package c.f.a.e;

import c.f.a.f.d;
import okhttp3.d0;

/* compiled from: StringCallback.java */
/* loaded from: classes2.dex */
public abstract class e extends a<String> {
    private d convert = new d();

    @Override // c.f.a.f.b
    public String convertResponse(d0 d0Var) throws Throwable {
        String convertResponse = this.convert.convertResponse(d0Var);
        d0Var.close();
        return convertResponse;
    }
}
