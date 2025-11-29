package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzv;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.ge */
/* loaded from: classes.dex */
public final class C4015ge {

    /* renamed from: a */
    final Context f23071a;

    /* renamed from: b */
    String f23072b;

    /* renamed from: c */
    String f23073c;

    /* renamed from: d */
    String f23074d;

    /* renamed from: e */
    Boolean f23075e;

    /* renamed from: f */
    long f23076f;

    /* renamed from: g */
    zzv f23077g;

    /* renamed from: h */
    boolean f23078h;

    @VisibleForTesting
    public C4015ge(Context context, zzv zzvVar) {
        this.f23078h = true;
        C3156aa.m21635a(context);
        Context applicationContext = context.getApplicationContext();
        C3156aa.m21635a(applicationContext);
        this.f23071a = applicationContext;
        if (zzvVar != null) {
            this.f23077g = zzvVar;
            this.f23072b = zzvVar.f22629f;
            this.f23073c = zzvVar.f22628e;
            this.f23074d = zzvVar.f22627d;
            this.f23078h = zzvVar.f22626c;
            this.f23076f = zzvVar.f22625b;
            if (zzvVar.f22630g != null) {
                this.f23075e = Boolean.valueOf(zzvVar.f22630g.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
