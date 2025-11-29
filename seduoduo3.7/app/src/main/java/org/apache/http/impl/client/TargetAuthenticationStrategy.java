package org.apache.http.impl.client;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Collection;
import org.apache.http.client.config.RequestConfig;

/* loaded from: classes3.dex */
public class TargetAuthenticationStrategy extends AuthenticationStrategyImpl {

    /* renamed from: e */
    public static final TargetAuthenticationStrategy f43406e = new TargetAuthenticationStrategy();

    public TargetAuthenticationStrategy() {
        super(TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER, "WWW-Authenticate");
    }

    @Override // org.apache.http.impl.client.AuthenticationStrategyImpl
    /* renamed from: a */
    public Collection<String> mo1418a(RequestConfig requestConfig) {
        return requestConfig.m2049k();
    }
}
