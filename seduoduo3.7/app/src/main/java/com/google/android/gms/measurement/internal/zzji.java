package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzji implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f21817a;

    /* renamed from: b */
    public final /* synthetic */ boolean f21818b;

    /* renamed from: c */
    public final /* synthetic */ zzar f21819c;

    /* renamed from: d */
    public final /* synthetic */ zzn f21820d;

    /* renamed from: e */
    public final /* synthetic */ String f21821e;

    /* renamed from: f */
    public final /* synthetic */ zziv f21822f;

    public zzji(zziv zzivVar, boolean z, boolean z2, zzar zzarVar, zzn zznVar, String str) {
        this.f21822f = zzivVar;
        this.f21817a = z;
        this.f21818b = z2;
        this.f21819c = zzarVar;
        this.f21820d = zznVar;
        this.f21821e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21822f.f21771d;
        if (zzepVar == null) {
            this.f21822f.mo22086h().m22576s().m22567a("Discarding data. Failed to send event to service");
            return;
        }
        if (this.f21817a) {
            this.f21822f.m22218a(zzepVar, this.f21818b ? null : this.f21819c, this.f21820d);
        } else {
            try {
                if (TextUtils.isEmpty(this.f21821e)) {
                    zzepVar.mo22365a(this.f21819c, this.f21820d);
                } else {
                    zzepVar.mo22363a(this.f21819c, this.f21821e, this.f21822f.mo22086h().m22589B());
                }
            } catch (RemoteException e) {
                this.f21822f.mo22086h().m22576s().m22566a("Failed to send event to the service", e);
            }
        }
        this.f21822f.m22230J();
    }
}
