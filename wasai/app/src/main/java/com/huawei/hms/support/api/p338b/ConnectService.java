package com.huawei.hms.support.api.p338b;

import android.text.TextUtils;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolvePendingResult;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.p337a.ApiClient;
import com.huawei.hms.support.api.p337a.PendingResult;
import com.huawei.hms.support.api.p337a.Status;
import com.huawei.hms.support.api.p339c.p340a.ConnectInfo;
import com.huawei.hms.support.api.p339c.p340a.ConnectResp;
import com.huawei.hms.support.api.p339c.p340a.DisconnectInfo;
import com.huawei.hms.support.api.p339c.p340a.DisconnectResp;
import com.huawei.hms.support.api.p339c.p340a.JosGetNoticeReq;
import com.huawei.hms.support.api.p339c.p340a.JosGetNoticeResp;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.support.api.b.a */
/* loaded from: classes.dex */
public final class ConnectService {
    /* renamed from: a */
    public static PendingResult<ResolveResult<ConnectResp>> m8031a(ApiClient bVar, ConnectInfo aVar) {
        return new PendingResultImpl<ResolveResult<ConnectResp>, ConnectResp>(bVar, "core.connect", aVar) { // from class: com.huawei.hms.support.api.b.a.1
            @Override // com.huawei.hms.support.api.PendingResultImpl
            /* renamed from: a */
            protected boolean mo8029a(ApiClient bVar2) {
                return bVar2 != null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public ResolveResult<ConnectResp> mo8027a(ConnectResp bVar2) {
                ResolveResult<ConnectResp> cVar = new ResolveResult<>(bVar2);
                cVar.m8045a(Status.f16237a);
                HMSLog.m7979a("connectservice", "connect - onComplete: success");
                return cVar;
            }
        };
    }

    /* renamed from: a */
    public static ResolvePendingResult<DisconnectResp> m8030a(ApiClient bVar, DisconnectInfo cVar) {
        return ResolvePendingResult.m8034a(bVar, "core.disconnect", cVar, DisconnectResp.class);
    }

    /* renamed from: a */
    public static PendingResult<ResolveResult<JosGetNoticeResp>> m8032a(ApiClient bVar, int i, String str) {
        JosGetNoticeReq gVar = new JosGetNoticeReq();
        gVar.m8021a(i);
        gVar.m8024a(str);
        if (!TextUtils.isEmpty(bVar.mo8050e())) {
            gVar.m8023b(bVar.mo8050e());
        }
        return new PendingResultImpl<ResolveResult<JosGetNoticeResp>, JosGetNoticeResp>(bVar, "core.getNoticeIntent", gVar) { // from class: com.huawei.hms.support.api.b.a.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public ResolveResult<JosGetNoticeResp> mo8027a(JosGetNoticeResp hVar) {
                if (hVar == null) {
                    HMSLog.m7975d("connectservice", "JosNoticeResp is null");
                    return null;
                }
                HMSLog.m7977b("connectservice", "josNoticeResp status code :" + hVar.m8022a());
                ResolveResult<JosGetNoticeResp> cVar = new ResolveResult<>(hVar);
                cVar.m8045a(Status.f16237a);
                return cVar;
            }
        };
    }
}
