package cn.jpush.android.p142b;

import android.content.Context;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p144d.C1354b;
import cn.jpush.android.p155o.C1398d;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.b.c */
/* loaded from: classes.dex */
public abstract class AbstractC1345c {

    /* renamed from: a */
    protected Context f6597a;

    public AbstractC1345c(Context context) {
        this.f6597a = context.getApplicationContext();
        C1398d.m18275a().m18269a(new C1398d.AbstractC1399a() { // from class: cn.jpush.android.b.c.1
            @Override // cn.jpush.android.p155o.C1398d.AbstractC1399a
            /* renamed from: a */
            public void mo18254a(C1344b bVar) {
                AbstractC1345c.this.mo18517a(bVar);
            }

            @Override // cn.jpush.android.p155o.C1398d.AbstractC1399a
            /* renamed from: a */
            public void mo18253a(C1344b bVar, C1344b bVar2) {
                AbstractC1345c.this.mo18516a(bVar, bVar2);
            }

            @Override // cn.jpush.android.p155o.C1398d.AbstractC1399a
            /* renamed from: a */
            public void mo18252a(boolean z) {
                if (z) {
                    AbstractC1345c.this.mo18520a();
                } else {
                    AbstractC1345c.this.mo18515b();
                }
            }

            @Override // cn.jpush.android.p155o.C1398d.AbstractC1399a
            /* renamed from: b */
            public void mo18251b(C1344b bVar) {
                AbstractC1345c.this.mo18514b(bVar);
            }
        });
    }

    /* renamed from: a */
    private void m18518a(Context context, C1344b bVar) {
        try {
            Logger.m18398d("GeofenceAction", "geofence report id=" + bVar.f6577a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("geofence_id", bVar.f6577a);
            if (JCoreManager.onEvent(null, null, 26, null, null, jSONObject, "geo_fence") instanceof JSONObject) {
                JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 15, null, null, jSONObject, new ReportCallBack() { // from class: cn.jpush.android.b.c.2
                    @Override // cn.jiguang.api.ReportCallBack
                    public void onFinish(int i) {
                        Logger.m18398d("GeofenceAction", "report with callback:" + i);
                    }
                });
            }
        } catch (Throwable th) {
            Logger.m18388w("GeofenceAction", "report geofence error:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo18520a() {
    }

    /* renamed from: a */
    public void mo18519a(long j) {
    }

    /* renamed from: a */
    protected abstract void mo18517a(C1344b bVar);

    /* renamed from: a */
    protected abstract void mo18516a(C1344b bVar, C1344b bVar2);

    /* renamed from: b */
    public void mo18515b() {
    }

    /* renamed from: b */
    protected abstract void mo18514b(C1344b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m18513c(C1344b bVar) {
        if (bVar != null) {
            try {
                if (bVar.f6585i == 2) {
                    m18518a(this.f6597a, bVar);
                } else if (bVar.f6596t != null) {
                    C1354b.m18441a(this.f6597a, bVar.f6596t);
                } else {
                    Logger.m18388w("GeofenceAction", "there is no push entity, won't show notification");
                }
            } catch (Throwable th) {
                Logger.m18387ww("GeofenceAction", "process geofence error:" + th);
            }
        }
    }
}
