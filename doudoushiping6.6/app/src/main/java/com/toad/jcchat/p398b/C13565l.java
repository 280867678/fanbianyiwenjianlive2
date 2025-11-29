package com.toad.jcchat.p398b;

import android.content.Context;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.view.AbstractC13958m;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.b.l */
/* loaded from: classes5.dex */
public class C13565l implements AbstractC13508af {

    /* renamed from: a */
    AbstractC13958m f47250a;

    /* renamed from: b */
    private boolean f47251b = false;

    public C13565l(Context context, AbstractC13958m mVar) {
        new C18767b();
        this.f47250a = mVar;
    }

    @Override // com.toad.jcchat.p398b.AbstractC13508af
    /* renamed from: a */
    public void mo25965a(String str, final HashMap<String, Object> hashMap) {
        if (hashMap.containsKey("nickname")) {
            if (JCCoreHttpInterface.isNull("" + hashMap.get("nickname"))) {
                JCCoreApplication.showJcToast("昵称不能为空");
                return;
            }
        }
        this.f47250a.mo25569a();
        new C18767b().uploadFile(str, new RequestCallback() { // from class: com.toad.jcchat.b.l.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str2, ResponseBean responseBean) {
                C13565l.this.f47250a.mo25568b();
                JCCoreApplication.showJcToast("" + str2);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                hashMap.put("logo", responseBean.getData());
                C13565l.this.mo25964a(hashMap);
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13508af
    /* renamed from: a */
    public void mo25964a(final HashMap<String, Object> hashMap) {
        int sex;
        if (hashMap.isEmpty()) {
            this.f47250a.mo25568b();
            JCCoreApplication.showJcToast("更新字段不能为空");
            return;
        }
        if (hashMap.containsKey("nickname")) {
            if (JCCoreHttpInterface.isNull("" + hashMap.get("nickname"))) {
                JCCoreApplication.showJcToast("昵称不能为空");
                return;
            }
        }
        if (!hashMap.containsKey("logo")) {
            String logo = JCCoreInterface.getInstance().getJcCoreUserData().getLogo();
            if (!JCCoreHttpInterface.isNull(logo)) {
                hashMap.put("logo", logo);
            }
        }
        if (!hashMap.containsKey(C16398a.f51275I) && (sex = JCCoreInterface.getInstance().getJcCoreUserData().getSex()) >= 1 && sex <= 3) {
            hashMap.put(C16398a.f51275I, Integer.valueOf(sex));
        }
        if (!hashMap.containsKey("nickname")) {
            String nickname = JCCoreInterface.getInstance().getJcCoreUserData().getNickname();
            if (!JCCoreHttpInterface.isNull(nickname)) {
                hashMap.put("nickname", nickname);
            }
        }
        if (!hashMap.containsKey("birthday")) {
            String birthday = JCCoreInterface.getInstance().getJcCoreUserData().getBirthday();
            if (!JCCoreHttpInterface.isNull(birthday)) {
                hashMap.put("birthday", birthday);
            }
        }
        this.f47250a.mo25569a();
        new C18767b().mo14688a(hashMap, new RequestCallback() { // from class: com.toad.jcchat.b.l.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                JCCoreApplication.showJcToast(str);
                C13565l.this.f47250a.mo25568b();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCCoreApplication.showJcToast("保存成功");
                if (hashMap.containsKey("logo")) {
                    JCCoreUserData jcCoreUserData = JCCoreInterface.getInstance().getJcCoreUserData();
                    jcCoreUserData.setLogo("" + hashMap.get("logo"));
                }
                if (hashMap.containsKey(C16398a.f51275I)) {
                    JCCoreUserData jcCoreUserData2 = JCCoreInterface.getInstance().getJcCoreUserData();
                    jcCoreUserData2.setSex(Integer.parseInt("" + hashMap.get(C16398a.f51275I)));
                }
                if (hashMap.containsKey("nickname")) {
                    JCCoreUserData jcCoreUserData3 = JCCoreInterface.getInstance().getJcCoreUserData();
                    jcCoreUserData3.setNickname("" + hashMap.get("nickname"));
                }
                if (hashMap.containsKey("birthday")) {
                    JCCoreUserData jcCoreUserData4 = JCCoreInterface.getInstance().getJcCoreUserData();
                    jcCoreUserData4.setBirthday("" + hashMap.get("birthday"));
                }
                C13565l.this.f47251b = true;
                C13565l.this.f47250a.mo25568b();
                C13565l.this.f47250a.mo25567c();
            }
        });
    }

    @Override // com.toad.jcchat.p398b.AbstractC13508af
    /* renamed from: a */
    public boolean mo25967a() {
        return this.f47251b;
    }
}
