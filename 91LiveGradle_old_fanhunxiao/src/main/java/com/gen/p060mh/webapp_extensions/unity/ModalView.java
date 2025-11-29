package com.gen.p060mh.webapp_extensions.unity;

import com.gen.p060mh.webapp_extensions.unity.ModalView;
import com.gen.p060mh.webapp_extensions.views.dialog.ModalDialog;
import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.ResourcesLoader;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.unity.ModalView */
public class ModalView extends Unity {
    Unity.Method destroy = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.ModalView.C15641 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            ModalView.this.getWebViewFragment().getHandler().post(new Runnable() {
                /* class com.gen.p060mh.webapp_extensions.unity.$$Lambda$ModalView$1$ftJfKoQ3f98KJR59Ovo2mMD6_A */

                public final void run() {
                    ModalView.C15641.this.lambda$call$0$ModalView$1();
                }
            });
            methodCallback.run(null);
        }

        public /* synthetic */ void lambda$call$0$ModalView$1() {
            ModalDialog modalDialog = ModalView.this.dialog;
            if (modalDialog != null) {
                modalDialog.dismiss();
            }
        }
    };
    ModalDialog dialog;
    private Object params;
    Unity.Method postMessage = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.ModalView.C15652 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1709e(objArr[0].toString());
            ModalView.this.params = ((List) objArr[0]).get(0);
            Logger.m1709e("xxx postMessage =" + new Gson().toJson(ModalView.this.params));
            ModalView modalView = ModalView.this;
            if (modalView.dialog != null) {
                modalView.getWebViewFragment().getHandler().post(new Runnable() {
                    /* class com.gen.p060mh.webapp_extensions.unity.$$Lambda$ModalView$2$d9P3_KThSjvzSUnEQA5rEAiuJDc */

                    public final void run() {
                        ModalView.C15652.this.lambda$call$0$ModalView$2();
                    }
                });
            }
            HashMap hashMap = new HashMap();
            hashMap.put("success", true);
            methodCallback.run(hashMap);
        }

        public /* synthetic */ void lambda$call$0$ModalView$2() {
            ModalView modalView = ModalView.this;
            modalView.dialog.postData(modalView.params);
        }
    };

    public ModalView() {
        registerMethod("postMessage", this.postMessage);
        registerMethod("destroy", this.destroy);
    }

    @Override // com.gen.p060mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        final String str = (String) ((List) obj).get(0);
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() {
            /* class com.gen.p060mh.webapp_extensions.unity.ModalView.RunnableC15663 */

            public void run() {
                ModalView modalView = ModalView.this;
                if (modalView.dialog == null) {
                    modalView.dialog = new ModalDialog(modalView.getWebViewFragment().getContext(), new ModalDialog.ModalCallBack() {
                        /* class com.gen.p060mh.webapp_extensions.unity.ModalView.RunnableC15663.C15671 */

                        @Override // com.gen.p060mh.webapp_extensions.views.dialog.ModalDialog.ModalCallBack
                        public void onEvent(String str, Object obj) {
                            ModalView.this.event(str, null, obj);
                        }
                    });
                }
                ModalView.this.dialog.show();
                ModalView.this.dialog.loadUrl("http://" + ResourcesLoader.WORK_HOST + str);
                if (ModalView.this.params != null) {
                    ModalView modalView2 = ModalView.this;
                    modalView2.dialog.postData(modalView2.params);
                }
            }
        });
    }
}
