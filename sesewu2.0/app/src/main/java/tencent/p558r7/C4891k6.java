package tencent.p558r7;

import android.content.Context;
import android.os.Bundle;
import java.util.Objects;
import tencent.p465o7.C3788i1;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.k6 */
/* loaded from: classes.dex */
public final class C4891k6 {

    /* renamed from: a */
    public final Context f19023a;

    /* renamed from: b */
    public String f19024b;

    /* renamed from: c */
    public String f19025c;

    /* renamed from: d */
    public String f19026d;

    /* renamed from: e */
    public Boolean f19027e;

    /* renamed from: f */
    public long f19028f;

    /* renamed from: g */
    public C3788i1 f19029g;

    /* renamed from: h */
    public boolean f19030h;

    /* renamed from: i */
    public final Long f19031i;

    /* renamed from: j */
    public String f19032j;

    public C4891k6(Context context, C3788i1 i1Var, Long l) {
        this.f19030h = true;
        Context applicationContext = context.getApplicationContext();
        Objects.requireNonNull(applicationContext, "null reference");
        this.f19023a = applicationContext;
        this.f19031i = l;
        if (i1Var != null) {
            this.f19029g = i1Var;
            this.f19024b = i1Var.f15702f;
            this.f19025c = i1Var.f15701e;
            this.f19026d = i1Var.f15700d;
            this.f19030h = i1Var.f15699c;
            this.f19028f = i1Var.f15698b;
            this.f19032j = i1Var.f15704h;
            Bundle bundle = i1Var.f15703g;
            if (bundle != null) {
                this.f19027e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
