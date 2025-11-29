package tencent.p593sb;

import android.app.PendingIntent;
import android.content.Intent;
import com.qq.ssw6.R;
import tencent.p147e0.C1684g;
import tencent.p438nb.DownInfo;
import tencent.p500pb.HttpProgressOnNextListener;

/* compiled from: NotificationHelper.java */
/* renamed from: tencent.sb.c */
/* loaded from: classes.dex */
public class C5269c extends HttpProgressOnNextListener<DownInfo> {

    /* renamed from: a */
    public final /* synthetic */ DownInfo f20202a;
    public final /* synthetic */ C5270d this$0;

    public C5269c(C5270d dVar, DownInfo aVar) {
        this.this$0 = dVar;
        this.f20202a = aVar;
    }

    @Override // tencent.p500pb.HttpProgressOnNextListener
    /* renamed from: a */
    public void mo3532a() {
        C5270d.AbstractC5271a aVar = this.this$0.f20209f;
        if (aVar != null) {
            aVar.mo3523n(this.f20202a, Boolean.FALSE);
        }
    }

    @Override // tencent.p500pb.HttpProgressOnNextListener
    /* renamed from: b */
    public void mo3531b(Throwable th) {
        C5270d.AbstractC5271a aVar = this.this$0.f20209f;
        if (aVar != null) {
            aVar.mo3524i(this.f20202a);
        }
        this.this$0.m3528a();
    }

    @Override // tencent.p500pb.HttpProgressOnNextListener
    /* renamed from: c */
    public void mo3530c(DownInfo aVar) {
    }

    @Override // tencent.p500pb.HttpProgressOnNextListener
    /* renamed from: d */
    public void mo3529d(long j, long j2) {
        int i = j2 == 0 ? 0 : (int) ((j * 100) / j2);
        if (i != this.this$0.f20205b) {
            C5270d dVar = C5270d.f20203h;
            String str = this.f20202a.f14761h;
            String string = dVar.f20207d.getString(R.string.android_auto_update_download_progress, Integer.valueOf(i));
            PendingIntent activity = PendingIntent.getActivity(dVar.f20207d, 0, new Intent(), 134217728);
            C1684g b = dVar.m3527b(string, str, false);
            b.f8140j = 100;
            b.f8141k = i;
            b.f8142l = false;
            b.f8137g = activity;
            dVar.m3526c().notify(0, b.m8981a());
            C5270d dVar2 = this.this$0;
            C5270d.AbstractC5271a aVar = dVar2.f20209f;
            if (aVar != null) {
                aVar.mo3522u(dVar2.f20205b, this.f20202a);
            }
        }
        this.this$0.f20205b = i;
    }
}
