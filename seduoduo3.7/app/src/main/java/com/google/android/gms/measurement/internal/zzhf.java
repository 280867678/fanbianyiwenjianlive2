package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzae;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzhf {

    /* renamed from: a */
    public final Context f21633a;

    /* renamed from: b */
    public String f21634b;

    /* renamed from: c */
    public String f21635c;

    /* renamed from: d */
    public String f21636d;

    /* renamed from: e */
    public Boolean f21637e;

    /* renamed from: f */
    public long f21638f;

    /* renamed from: g */
    public zzae f21639g;

    /* renamed from: h */
    public boolean f21640h;

    /* renamed from: i */
    public Long f21641i;

    @VisibleForTesting
    public zzhf(Context context, zzae zzaeVar, Long l) {
        this.f21640h = true;
        Preconditions.m24858a(context);
        Context applicationContext = context.getApplicationContext();
        Preconditions.m24858a(applicationContext);
        this.f21633a = applicationContext;
        this.f21641i = l;
        if (zzaeVar != null) {
            this.f21639g = zzaeVar;
            this.f21634b = zzaeVar.f20175f;
            this.f21635c = zzaeVar.f20174e;
            this.f21636d = zzaeVar.f20173d;
            this.f21640h = zzaeVar.f20172c;
            this.f21638f = zzaeVar.f20171b;
            Bundle bundle = zzaeVar.f20176g;
            if (bundle != null) {
                this.f21637e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
