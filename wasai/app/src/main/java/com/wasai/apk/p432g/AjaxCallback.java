package com.wasai.apk.p432g;

import com.p168a.p169a.JSON;
import com.p168a.p169a.p172c.Feature;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p436j.C6047k;
import com.zhy.p455a.p456a.p458b.AbstractC6804a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import p054c.Call;
import p054c.Response;

/* renamed from: com.wasai.apk.g.a */
/* loaded from: classes2.dex */
public abstract class AjaxCallback<T> extends AbstractC6804a<T> {
    private Type[] types = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments();

    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
    public T parseNetworkResponse(Response acVar, int i) throws Exception {
        Type[] typeArr;
        if (!acVar.m21171c() || (typeArr = this.types) == null || typeArr.length <= 0) {
            return null;
        }
        String f = acVar.m21167g().m21142f();
        C6047k.m3849b("==--http", acVar.m21175a().m21196a().toString() + ": " + f);
        try {
            BaseResponse baseResponse = (BaseResponse) JSON.m17440a(f, BaseResponse.class);
            if (baseResponse != null && baseResponse.m_istatus == -1020) {
                AppManager.m4489h().m4501a(AppManager.m4489h().getString(R.string.token_invalid), true);
            }
            if (baseResponse != null && baseResponse.m_istatus == -1010) {
                AppManager.m4489h().m4501a(baseResponse.m_strMessage, true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            return (T) JSON.m17436a(f, this.types[0], new Feature[0]);
        } catch (Exception e2) {
            e2.printStackTrace();
            C6047k.m3849b("==--http", "数据解析失败- " + acVar.m21175a().m21196a() + "  message:  " + e2.getMessage());
            return null;
        }
    }

    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
    public void onError(Call eVar, Exception exc, int i) {
        C6047k.m3849b("==--http 请求数据失败==--", eVar.mo20906a().m21196a().toString() + "   Exception:  " + exc.getMessage());
    }
}
