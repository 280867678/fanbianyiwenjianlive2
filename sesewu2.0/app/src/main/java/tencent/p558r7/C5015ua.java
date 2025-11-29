package tencent.p558r7;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.ua */
/* loaded from: classes.dex */
public final class C5015ua {

    /* renamed from: a */
    public final C4866i5 f19471a;

    public C5015ua(C4866i5 i5Var) {
        this.f19471a = i5Var;
    }

    /* renamed from: a */
    public final void m3919a(String str, Bundle bundle) {
        String str2;
        this.f19471a.mo4177a().mo4266h();
        if (!this.f19471a.m4171g()) {
            if (bundle.isEmpty()) {
                str2 = null;
            } else {
                if (true == str.isEmpty()) {
                    str = "auto";
                }
                Uri.Builder builder = new Uri.Builder();
                builder.path(str);
                for (String str3 : bundle.keySet()) {
                    builder.appendQueryParameter(str3, bundle.getString(str3));
                }
                str2 = builder.build().toString();
            }
            if (!TextUtils.isEmpty(str2)) {
                this.f19471a.m4158t().f19229u.m4054b(str2);
                C4889k4 k4Var = this.f19471a.m4158t().f19230v;
                Objects.requireNonNull((C2384c) this.f19471a.f18962n);
                k4Var.m4118b(System.currentTimeMillis());
            }
        }
    }

    /* renamed from: b */
    public final boolean m3918b() {
        return this.f19471a.m4158t().f19230v.m4119a() > 0;
    }

    /* renamed from: c */
    public final boolean m3917c() {
        if (!m3918b()) {
            return false;
        }
        Objects.requireNonNull((C2384c) this.f19471a.f18962n);
        return System.currentTimeMillis() - this.f19471a.m4158t().f19230v.m4119a() > this.f19471a.f18955g.m4245r(null, C4924n3.f19149R);
    }
}
