package com.gen.p172mh.webapp_extensions.unity;

import com.gen.p172mh.webapp_extensions.utils.C5462i;
import com.gen.p172mh.webapps.unity.Function;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.SoftKeyBoardListener;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.unity.KeyboardManager */
/* loaded from: classes4.dex */
public class KeyboardManager extends Unity implements SoftKeyBoardListener.OnSoftKeyBoardChangeListener {
    Function onChange;
    Unity.Method onComplete;
    Unity.Method onFail;
    Unity.Method onSuccess;
    Unity.Method onKeyboardHeightChange = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.KeyboardManager.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            KeyboardManager.this.onChange = (Function) ((List) objArr[0]).get(0);
            methodCallback.run(null);
        }
    };
    Unity.Method hideKeyboard = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.KeyboardManager.2
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            C5462i.m52077a(KeyboardManager.this.getWebViewFragment().getActivity());
            KeyboardManager.this.onSuccess = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.KeyboardManager.2.1
                @Override // com.gen.p172mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback methodCallback2, Object... objArr2) {
                    Logger.m51441i("onSuccess");
                    methodCallback2.run(null);
                }
            };
            KeyboardManager.this.onComplete = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.KeyboardManager.2.2
                @Override // com.gen.p172mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback methodCallback2, Object... objArr2) {
                    Logger.m51441i("onComplete");
                    methodCallback2.run(null);
                }
            };
            KeyboardManager.this.onFail = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.KeyboardManager.2.3
                @Override // com.gen.p172mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback methodCallback2, Object... objArr2) {
                    Logger.m51441i("onFail");
                    methodCallback2.run(null);
                }
            };
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, KeyboardManager.this.onSuccess);
            hashMap.put("complete", KeyboardManager.this.onComplete);
            hashMap.put(C16398a.f51288V, KeyboardManager.this.onFail);
            methodCallback.run(hashMap);
        }
    };

    public KeyboardManager() {
        registerMethod("onKeyboardHeightChange", this.onKeyboardHeightChange);
        registerMethod("hideKeyboard", this.hideKeyboard);
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        getWebViewFragment().getSoftKeyboardController().addListener(this);
    }

    @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int i) {
        if (this.onChange != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("height", Integer.valueOf(i));
            this.onChange.invoke(null, hashMap);
        }
    }

    @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int i) {
        if (this.onChange != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("height", 0);
            this.onChange.invoke(null, hashMap);
        }
    }
}
