package com.tencent.connect;

import android.content.Context;
import android.os.Bundle;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.open.SocialOperation;
import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.HttpUtils;
import com.tencent.tauth.IUiListener;

/* renamed from: com.tencent.connect.UnionInfo */
/* loaded from: classes.dex */
public class ProGuard extends BaseApi {
    public static final String URL_GET_UNION_ID = "https://graph.qq.com/oauth2.0/me";

    public ProGuard(Context context, QQToken qQToken) {
        super(qQToken);
    }

    public void getUnionId(IUiListener iUiListener) {
        Bundle a = m5724a();
        a.putString(SocialOperation.GAME_UNION_ID, "1");
        HttpUtils.requestAsync(this.f18733b, C4234e.m5503a(), URL_GET_UNION_ID, a, "GET", new BaseApi.TempRequestListener(iUiListener));
    }
}
