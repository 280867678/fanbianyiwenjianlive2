package org.apache.http.impl.client;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Collection;
import org.apache.http.client.config.RequestConfig;

/* loaded from: classes3.dex */
public class ProxyAuthenticationStrategy extends AuthenticationStrategyImpl {

    /* renamed from: e */
    public static final ProxyAuthenticationStrategy f43383e = new ProxyAuthenticationStrategy();

    public ProxyAuthenticationStrategy() {
        super(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5, "Proxy-Authenticate");
    }

    @Override // org.apache.http.impl.client.AuthenticationStrategyImpl
    /* renamed from: a */
    public Collection<String> mo1418a(RequestConfig requestConfig) {
        return requestConfig.m2051i();
    }
}
