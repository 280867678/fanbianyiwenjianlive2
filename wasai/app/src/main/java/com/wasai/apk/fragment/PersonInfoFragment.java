package com.wasai.apk.fragment;

import android.os.Bundle;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class PersonInfoFragment extends PersonInfoOneFragment {
    private int mActorId;

    @Override // com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mActorId = getActivity().getIntent().getIntExtra("actor_id", 0);
        getActorInfo(this.mActorId);
    }

    private void getActorInfo(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", AppManager.m4489h().m4491f().t_id + "");
        hashMap.put("coverUserId", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21951p).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>>>() { // from class: com.wasai.apk.fragment.PersonInfoFragment.1
            /* renamed from: a */
            public void onResponse(BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>> baseResponse, int i2) {
                if (PersonInfoFragment.this.isAdded() && baseResponse != null && baseResponse.m_istatus == 1) {
                    PersonInfoFragment.this.loadData(baseResponse.m_object);
                }
            }
        });
    }
}
