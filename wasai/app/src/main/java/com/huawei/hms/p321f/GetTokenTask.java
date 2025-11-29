package com.huawei.hms.p321f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hmf.tasks.C3211f;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.huawei.hms.aaid.p308b.TokenResp;
import com.huawei.hms.aaid.p308b.TokenResult;
import com.huawei.hms.aaid.p311e.ReportAaidToken;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.p331i.JsonUtil;
import com.huawei.hms.support.api.p337a.Status;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.f.j */
/* loaded from: classes.dex */
public class GetTokenTask extends TaskApiCall<PushClient, TokenResult> {

    /* renamed from: a */
    private Context f15645a;

    @Override // com.huawei.hms.common.internal.TaskApiCall
    /* renamed from: g */
    public int mo8988g() {
        return 30000000;
    }

    public GetTokenTask(String str, String str2, Context context, String str3) {
        super(str, str2, str3);
        this.f15645a = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo8990a(PushClient kVar, ResponseErrorCode kVar2, String str, C3211f<TokenResult> fVar) {
        if (kVar2.mo9069b() != 0) {
            String str2 = HmsInstanceIdEx.f15351a;
            HMSLog.m7975d(str2, "TokenTask failed, ErrorCode: " + kVar2.mo9069b());
            ErrorEnum a = ErrorEnum.m9009a(kVar2.mo9069b());
            if (a != ErrorEnum.ERROR_UNKNOWN) {
                fVar.m9418a(ErrorEnum.m9008a(a));
            } else {
                fVar.m9418a(new ApiException(new Status(kVar2.mo9069b(), kVar2.mo9066c())));
            }
        } else {
            TokenResp cVar = (TokenResp) JsonUtil.m8266a(str, new TokenResp());
            ErrorEnum a2 = ErrorEnum.m9009a(cVar.m9315b());
            if (a2 != ErrorEnum.SUCCESS) {
                fVar.m9418a(ErrorEnum.m9008a(a2));
                String str3 = HmsInstanceIdEx.f15351a;
                HMSLog.m7975d(str3, "TokenTask failed, StatusCode:" + a2.m9010a());
            } else {
                TokenResult dVar = new TokenResult();
                dVar.m9311a(cVar.m9316a());
                dVar.m9310b(cVar.m9314c());
                dVar.m9312a(ErrorEnum.m9009a(cVar.m9315b()).m9010a());
                fVar.m9417a((C3211f<TokenResult>) dVar);
                String a3 = cVar.m9316a();
                if (TextUtils.isEmpty(a3)) {
                    HMSLog.m7977b(HmsInstanceId.f15345a, "GetTokenTask receive a empty token, please check HmsMessageService.onNewToken receive result.");
                    PushBiUtil.m8973a(kVar.mo8053b(), m9051b(), kVar2);
                    return;
                }
                if (!PushDataEncrypterManager.m9005a(this.f15645a, "push_client_self_info").equals(a3)) {
                    HMSLog.m7977b(HmsInstanceId.f15345a, "receive a token, refresh the local token");
                    PushDataEncrypterManager.m9004a(this.f15645a, "push_client_self_info", a3);
                }
                ReportAaidToken.m9301a(this.f15645a, a3);
            }
        }
        PushBiUtil.m8973a(kVar.mo8053b(), m9051b(), kVar2);
    }
}
