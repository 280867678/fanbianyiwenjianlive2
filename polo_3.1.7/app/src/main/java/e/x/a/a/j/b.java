package e.x.a.a.j;

import android.content.Context;
import com.youdao.sdk.app.HttpErrorCode;
import e.x.a.a.a;
import e.x.a.a.c;
import e.x.a.b.f;

/* loaded from: classes2.dex */
public final class b implements c.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f14223a;

    public b(Context context) {
        this.f14223a = context;
    }

    @Override // e.x.a.a.c.a
    public void onError(HttpErrorCode httpErrorCode) {
        f.c("check auth error:" + httpErrorCode.name());
    }

    @Override // e.x.a.a.c.a
    public void onResult(String str) {
        a.b(str, this.f14223a);
    }
}
