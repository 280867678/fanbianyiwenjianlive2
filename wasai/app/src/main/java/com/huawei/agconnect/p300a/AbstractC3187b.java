package com.huawei.agconnect.p300a;

import android.content.Context;
import com.huawei.agconnect.p300a.p301a.C3186h;
import java.io.InputStream;

/* renamed from: com.huawei.agconnect.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC3187b {

    /* renamed from: a */
    private final Context f15258a;

    /* renamed from: b */
    private InputStream f15259b;

    public AbstractC3187b(Context context) {
        this.f15258a = context;
    }

    /* renamed from: a */
    public abstract InputStream mo9457a(Context context);

    /* renamed from: a */
    public final void m9458a() {
        C3186h.m9462a(this.f15259b);
    }

    /* renamed from: b */
    public InputStream m9456b() {
        if (this.f15259b == null) {
            this.f15259b = mo9457a(this.f15258a);
        }
        return this.f15259b;
    }
}
