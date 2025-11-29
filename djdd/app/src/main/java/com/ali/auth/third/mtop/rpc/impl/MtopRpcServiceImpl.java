package com.ali.auth.third.mtop.rpc.impl;

import com.ali.auth.third.core.MemberSDK;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.config.Environment;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.device.DeviceInfo;
import com.ali.auth.third.core.model.RpcRequest;
import com.ali.auth.third.core.model.RpcRequestCallbackWithCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.service.RpcService;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.mtop.rpc.MtopRemoteLoginImpl;
import com.pgl.sys.ces.out.ISdkLite;
import com.taobao.tao.remotebusiness.RemoteBusiness;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import f.b.c.e;
import f.c.d.d;
import f.c.g.a;

/* loaded from: classes.dex */
public class MtopRpcServiceImpl implements RpcService {

    /* renamed from: a  reason: collision with root package name */
    a f1102a;

    public MtopRpcServiceImpl() {
        a aVar;
        d dVar;
        if (ConfigManager.DEBUG) {
            e.b(false);
            e.a(true);
        }
        int i2 = ConfigManager.APP_KEY_INDEX;
        int i3 = ConfigManager.DAILY_APP_KEY_INDEX;
        String intern = m336("鴅聯㭡ﾱ").intern();
        f.c.g.e.a(intern, i2, i3);
        f.c.g.e.b(intern, CommonUtils.getAppVersion());
        this.f1102a = a.a(intern, KernelContext.context);
        if (KernelContext.getEnvironment() == Environment.TEST) {
            aVar = this.f1102a;
            dVar = d.TEST;
        } else if (KernelContext.getEnvironment() == Environment.PRE) {
            aVar = this.f1102a;
            dVar = d.PREPARE;
        } else {
            aVar = this.f1102a;
            dVar = d.ONLINE;
        }
        aVar.a(dVar);
        RemoteLogin.setLoginImpl(this.f1102a, new MtopRemoteLoginImpl());
    }

    /* renamed from: ًًًٌٍٍَََُُُُُِِِّْْٜٕٖٜٕٖٟٟٕٓٔٔٝٝ٘ٔٔٔٛٝ  reason: not valid java name and contains not printable characters */
    private static String m336(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40266));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63943));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15140));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍٍُِِّّّْْٕٕٖٜٟٟٕٟٖٕٟٖٟٕٖٝٝٝٔٝٛٞٗٚٞ٘ٚٗ  reason: not valid java name and contains not printable characters */
    private static int m337(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1054862558;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public String getDeviceId() {
        return DeviceInfo.deviceId;
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public <T> RpcResponse<T> invoke(RpcRequest rpcRequest, Class<T> cls) {
        return com.ali.auth.third.mtop.rpc.a.a().a(rpcRequest, cls);
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public String invoke(RpcRequest rpcRequest) {
        return com.ali.auth.third.mtop.rpc.a.a().a(rpcRequest);
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public void logout() {
        this.f1102a.l();
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public void registerSessionInfo(String str, String str2) {
        this.f1102a.a(str, str2);
    }

    @Override // com.ali.auth.third.core.service.RpcService
    public <T> void remoteBusiness(RpcRequest rpcRequest, Class<T> cls, RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        RemoteBusiness.init(KernelContext.getApplicationContext(), MemberSDK.ttid);
        com.ali.auth.third.mtop.rpc.a.a().a(rpcRequest, cls, rpcRequestCallbackWithCode);
    }
}
