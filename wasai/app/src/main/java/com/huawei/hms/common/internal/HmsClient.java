package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.p304a.BaseAdapter;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.common.internal.f */
/* loaded from: classes.dex */
public abstract class HmsClient extends BaseHmsClient implements AnyClient {
    public HmsClient(Context context, ClientSettings dVar, BaseHmsClient.AbstractC3254b bVar, BaseHmsClient.AbstractC3253a aVar) {
        super(context, dVar, bVar, aVar);
    }

    @Override // com.huawei.hms.common.internal.AnyClient
    /* renamed from: a */
    public void mo9128a(IMessageEntity bVar, String str, AnyClient.AbstractC3250a aVar) {
        if (aVar == null) {
            HMSLog.m7975d("HmsClient", "callback is invalid, discard.");
        } else if (!(bVar instanceof RequestHeader) || str == null) {
            HMSLog.m7975d("HmsClient", "arguments is invalid.");
            aVar.mo9098a(new ResponseHeader(1, 907135000, "Args is invalid"), new JSONObject().toString());
        } else if (!m9153g_()) {
            HMSLog.m7975d("HmsClient", "post failed for no connected.");
            aVar.mo9098a(new ResponseHeader(1, 907135001, "Not Connected"), new JSONObject().toString());
        } else {
            RequestHeader jVar = (RequestHeader) bVar;
            HMSLog.m7977b("HmsClient", "post msg " + jVar);
            Activity e = m9147n().m9131e();
            (e == null ? new BaseAdapter(this) : new BaseAdapter(this, e)).m9382a(jVar.m9074i(), str, jVar.m9075h(), new C3255a(this, aVar));
        }
    }

    /* renamed from: a */
    public void m9127a(String str) {
        if (TextUtils.isEmpty(this.f15482a)) {
            this.f15482a = str;
        }
    }

    /* compiled from: HmsClient.java */
    /* renamed from: com.huawei.hms.common.internal.f$a */
    /* loaded from: classes.dex */
    private static class C3255a implements BaseAdapter.AbstractC3220a {

        /* renamed from: a */
        private final AnyClient.AbstractC3250a f15510a;

        /* renamed from: b */
        private final WeakReference<HmsClient> f15511b;

        C3255a(HmsClient fVar, AnyClient.AbstractC3250a aVar) {
            this.f15510a = aVar;
            this.f15511b = new WeakReference<>(fVar);
        }

        /* renamed from: b */
        private void m9123b(String str) {
            HmsClient fVar = this.f15511b.get();
            if (fVar != null) {
                fVar.m9127a(str);
            }
        }

        /* renamed from: a */
        private void m9125a(String str, String str2) {
            ResponseHeader lVar = new ResponseHeader();
            if (lVar.m9057g(str)) {
                HMSLog.m7977b("HmsClient", "receive msg " + lVar);
                m9123b(lVar.m9055i());
                this.f15510a.mo9098a(lVar, str2);
                return;
            }
            this.f15510a.mo9098a(new ResponseHeader(1, 907135000, "response header json error"), new JSONObject().toString());
        }

        /* renamed from: b */
        private void m9122b(String str, String str2, Parcelable parcelable) {
            ResponseHeader lVar = new ResponseHeader();
            if (lVar.m9057g(str)) {
                lVar.m9071a(parcelable);
                HMSLog.m7977b("HmsClient", "receive msg " + lVar);
                m9123b(lVar.m9055i());
                this.f15510a.mo9098a(lVar, str2);
                return;
            }
            this.f15510a.mo9098a(new ResponseHeader(1, 907135000, "response header json error"), new JSONObject().toString());
        }

        @Override // com.huawei.hms.p304a.BaseAdapter.AbstractC3220a
        /* renamed from: a */
        public void mo9124a(String str, String str2, Parcelable parcelable) {
            if (parcelable == null) {
                m9125a(str, str2);
            } else {
                m9122b(str, str2, parcelable);
            }
        }

        @Override // com.huawei.hms.p304a.BaseAdapter.AbstractC3220a
        /* renamed from: a */
        public void mo9126a(String str) {
            ResponseHeader lVar = new ResponseHeader();
            if (lVar.m9057g(str)) {
                HMSLog.m7977b("HmsClient", "receive msg " + lVar);
                m9123b(lVar.m9055i());
                this.f15510a.mo9098a(lVar, new JSONObject().toString());
                return;
            }
            this.f15510a.mo9098a(new ResponseHeader(1, 907135000, "response header json error"), new JSONObject().toString());
        }
    }
}
