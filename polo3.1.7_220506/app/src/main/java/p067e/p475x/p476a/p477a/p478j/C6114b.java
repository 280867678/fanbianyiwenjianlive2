package p067e.p475x.p476a.p477a.p478j;

import android.content.Context;
import com.youdao.sdk.app.HttpErrorCode;
import p067e.p475x.p476a.p477a.C6102a;
import p067e.p475x.p476a.p477a.C6104c;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: e.x.a.a.j.b */
/* loaded from: classes2.dex */
public final class C6114b implements C6104c.AbstractC6105a {

    /* renamed from: a */
    public final /* synthetic */ Context f20486a;

    public C6114b(Context context) {
        this.f20486a = context;
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onError(HttpErrorCode httpErrorCode) {
        C6137f.m724c("check auth error:" + httpErrorCode.name());
    }

    @Override // p067e.p475x.p476a.p477a.C6104c.AbstractC6105a
    public void onResult(String str) {
        C6102a.m833b(str, this.f20486a);
    }
}
