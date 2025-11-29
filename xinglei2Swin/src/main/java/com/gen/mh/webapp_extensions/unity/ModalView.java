package com.gen.mh.webapp_extensions.unity;

import android.app.Dialog;
import com.gen.mh.webapp_extensions.views.dialog.ModalDialog;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.List;

public class ModalView extends Unity {
    Method destroy = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            ModalView.this.getWebViewFragment().getHandler().post(new -$$Lambda$ModalView$1$ftJfKoQ3f98KJR59Ovo2mM-D6_A(this));
            methodCallback.run(null);
        }

        public /* synthetic */ void lambda$call$0$ModalView$1() {
            Dialog dialog = ModalView.this.dialog;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    };
    ModalDialog dialog;
    private Object params;
    Method postMessage = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.e(objArr[0].toString());
            ModalView.this.params = ((List) objArr[0]).get(0);
            objArr = new StringBuilder();
            objArr.append("xxx postMessage =");
            objArr.append(new Gson().toJson(ModalView.this.params));
            Logger.e(objArr.toString());
            objArr = ModalView.this;
            if (objArr.dialog != null) {
                objArr.getWebViewFragment().getHandler().post(new -$$Lambda$ModalView$2$d9P3_KThSjvzSUnEQA5rEAiuJDc(this));
            }
            objArr = new HashMap();
            objArr.put("success", Boolean.valueOf(true));
            methodCallback.run(objArr);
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

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        getWebViewFragment().getActivity().runOnUiThread(new ModalView$3(this, (String) ((List) obj).get(0)));
    }
}
