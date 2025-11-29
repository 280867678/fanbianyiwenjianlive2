package com.gen.p172mh.webapp_extensions.unity;

import com.gen.p172mh.webapp_extensions.unity.ModalView;
import com.gen.p172mh.webapp_extensions.views.p178a.DialogC5512a;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.unity.ModalView */
/* loaded from: classes4.dex */
public class ModalView extends Unity {
    DialogC5512a dialog;
    private Object params;
    Unity.Method destroy = new C53911();
    Unity.Method postMessage = new C53922();

    public ModalView() {
        registerMethod("postMessage", this.postMessage);
        registerMethod("destroy", this.destroy);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.ModalView$1 */
    /* loaded from: classes4.dex */
    public class C53911 implements Unity.Method {
        C53911() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            ModalView.this.getWebViewFragment().getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$ModalView$1$R8p2ooz0q_FN34YtDRV4I-LqASU
                @Override // java.lang.Runnable
                public final void run() {
                    ModalView.C53911.this.m52124a();
                }
            });
            methodCallback.run(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m52124a() {
            if (ModalView.this.dialog != null) {
                ModalView.this.dialog.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.unity.ModalView$2 */
    /* loaded from: classes4.dex */
    public class C53922 implements Unity.Method {
        C53922() {
        }

        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m51443e(objArr[0].toString());
            ModalView.this.params = ((List) objArr[0]).get(0);
            Logger.m51443e("xxx postMessage =" + new Gson().toJson(ModalView.this.params));
            if (ModalView.this.dialog != null) {
                ModalView.this.getWebViewFragment().getHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.-$$Lambda$ModalView$2$9z_NcmXoHbJ3Lm3vCvpx2mor4pw
                    @Override // java.lang.Runnable
                    public final void run() {
                        ModalView.C53922.this.m52123a();
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            methodCallback.run(hashMap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m52123a() {
            ModalView.this.dialog.m51995a(ModalView.this.params);
        }
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        final String str = (String) ((List) obj).get(0);
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.unity.ModalView.3
            @Override // java.lang.Runnable
            public void run() {
                if (ModalView.this.dialog == null) {
                    ModalView modalView = ModalView.this;
                    modalView.dialog = new DialogC5512a(modalView.getWebViewFragment().getContext(), new DialogC5512a.AbstractC5516b() { // from class: com.gen.mh.webapp_extensions.unity.ModalView.3.1
                        @Override // com.gen.p172mh.webapp_extensions.views.p178a.DialogC5512a.AbstractC5516b
                        /* renamed from: a */
                        public void mo51992a(String str2, Object obj2) {
                            ModalView.this.event(str2, null, obj2);
                        }
                    });
                }
                ModalView.this.dialog.show();
                ModalView.this.dialog.m51994a("http://" + ResourcesLoader.WORK_HOST + str);
                if (ModalView.this.params != null) {
                    ModalView.this.dialog.m51995a(ModalView.this.params);
                }
            }
        });
    }
}
