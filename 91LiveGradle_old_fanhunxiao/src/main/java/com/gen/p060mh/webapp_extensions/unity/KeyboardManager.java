package com.gen.p060mh.webapp_extensions.unity;

import com.gen.p060mh.webapp_extensions.utils.SoftKeyboardUtils;
import com.gen.p060mh.webapps.unity.Function;
import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.SoftKeyBoardListener;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.unity.KeyboardManager */
public class KeyboardManager extends Unity implements SoftKeyBoardListener.OnSoftKeyBoardChangeListener {
    Unity.Method hideKeyboard = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.KeyboardManager.C15602 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            SoftKeyboardUtils.hideSoftInput(KeyboardManager.this.getWebViewFragment().getActivity());
            KeyboardManager.this.onSuccess = new Unity.Method(this) {
                /* class com.gen.p060mh.webapp_extensions.unity.KeyboardManager.C15602.C15611 */

                @Override // com.gen.p060mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback methodCallback, Object... objArr) {
                    Logger.m1711i("onSuccess");
                    methodCallback.run(null);
                }
            };
            KeyboardManager.this.onComplete = new Unity.Method(this) {
                /* class com.gen.p060mh.webapp_extensions.unity.KeyboardManager.C15602.C15622 */

                @Override // com.gen.p060mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback methodCallback, Object... objArr) {
                    Logger.m1711i("onComplete");
                    methodCallback.run(null);
                }
            };
            KeyboardManager.this.onFail = new Unity.Method(this) {
                /* class com.gen.p060mh.webapp_extensions.unity.KeyboardManager.C15602.C15633 */

                @Override // com.gen.p060mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback methodCallback, Object... objArr) {
                    Logger.m1711i("onFail");
                    methodCallback.run(null);
                }
            };
            HashMap hashMap = new HashMap();
            hashMap.put("success", KeyboardManager.this.onSuccess);
            hashMap.put("complete", KeyboardManager.this.onComplete);
            hashMap.put("fail", KeyboardManager.this.onFail);
            methodCallback.run(hashMap);
        }
    };
    Function onChange;
    Unity.Method onComplete;
    Unity.Method onFail;
    Unity.Method onKeyboardHeightChange = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.KeyboardManager.C15591 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            KeyboardManager.this.onChange = (Function) ((List) objArr[0]).get(0);
            methodCallback.run(null);
        }
    };
    Unity.Method onSuccess;

    public KeyboardManager() {
        registerMethod("onKeyboardHeightChange", this.onKeyboardHeightChange);
        registerMethod("hideKeyboard", this.hideKeyboard);
    }

    @Override // com.gen.p060mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        getWebViewFragment().getSoftKeyboardController().addListener(this);
    }

    @Override // com.gen.p060mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int i) {
        if (this.onChange != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("height", Integer.valueOf(i));
            this.onChange.invoke(null, hashMap);
        }
    }

    @Override // com.gen.p060mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int i) {
        if (this.onChange != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("height", 0);
            this.onChange.invoke(null, hashMap);
        }
    }
}
