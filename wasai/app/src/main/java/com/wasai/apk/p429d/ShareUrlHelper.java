package com.wasai.apk.p429d;

import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ErWeiBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* renamed from: com.wasai.apk.d.o */
/* loaded from: classes2.dex */
public class ShareUrlHelper {

    /* renamed from: a */
    private static String f22122a;

    /* renamed from: a */
    public static String m4358a(boolean z) {
        if (TextUtils.isEmpty(f22122a)) {
            if (z) {
                ToastUtil.m3820a("分享失败，请重试");
            }
            m4360a((OnCommonListener<ErWeiBean>) null);
        }
        return f22122a;
    }

    /* renamed from: a */
    public static void m4360a(final OnCommonListener<ErWeiBean> aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21919ci).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m349c(BaseConstants.DEFAULT_MSG_TIMEOUT).m354a(BaseConstants.DEFAULT_MSG_TIMEOUT).m351b(BaseConstants.DEFAULT_MSG_TIMEOUT).m350b(new AjaxCallback<BaseResponse<ErWeiBean>>() { // from class: com.wasai.apk.d.o.1
            /* renamed from: a */
            public void onResponse(BaseResponse<ErWeiBean> baseResponse, int i) {
                ErWeiBean erWeiBean;
                if (baseResponse != null && baseResponse.m_istatus == 1 && (erWeiBean = baseResponse.m_object) != null) {
                    SharedPreferenceHelper.m4326g(AppManager.m4489h(), erWeiBean.shareUrl);
                    String unused = ShareUrlHelper.f22122a = erWeiBean.shareUrl;
                    OnCommonListener aVar2 = OnCommonListener.this;
                    if (aVar2 != null) {
                        aVar2.mo3663a(erWeiBean);
                    }
                }
            }
        });
    }
}
