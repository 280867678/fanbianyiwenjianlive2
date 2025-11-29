package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapp_extensions.utils.SoftKeyboardUtils;
import com.gen.mh.webapps.unity.Function;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.List;

public class KeyboardManager extends Unity implements OnSoftKeyBoardChangeListener {
    Method hideKeyboard = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            SoftKeyboardUtils.hideSoftInput(KeyboardManager.this.getWebViewFragment().getActivity());
            KeyboardManager.this.onSuccess = new Method() {
                public void call(MethodCallback methodCallback, Object... objArr) {
                    Logger.i("onSuccess");
                    methodCallback.run(null);
                }
            };
            KeyboardManager.this.onComplete = new Method() {
                public void call(MethodCallback methodCallback, Object... objArr) {
                    Logger.i("onComplete");
                    methodCallback.run(null);
                }
            };
            KeyboardManager.this.onFail = new Method() {
                public void call(MethodCallback methodCallback, Object... objArr) {
                    Logger.i("onFail");
                    methodCallback.run(null);
                }
            };
            objArr = new HashMap();
            objArr.put("success", KeyboardManager.this.onSuccess);
            objArr.put(PlayRecord.FLOW_TAG_COMPLETE, KeyboardManager.this.onComplete);
            objArr.put("fail", KeyboardManager.this.onFail);
            methodCallback.run(objArr);
        }
    };
    Function onChange;
    Method onComplete;
    Method onFail;
    Method onKeyboardHeightChange = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            KeyboardManager.this.onChange = (Function) ((List) objArr[0]).get(0);
            methodCallback.run(null);
        }
    };
    Method onSuccess;

    public KeyboardManager() {
        registerMethod("onKeyboardHeightChange", this.onKeyboardHeightChange);
        registerMethod("hideKeyboard", this.hideKeyboard);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
        getWebViewFragment().getSoftKeyboardController().addListener(this);
    }

    public void keyBoardShow(int i) {
        if (this.onChange != null) {
            new HashMap().put("height", Integer.valueOf(i));
            this.onChange.invoke(null, r0);
        }
    }

    public void keyBoardHide(int i) {
        if (this.onChange != 0) {
            new HashMap().put("height", Integer.valueOf(0));
            this.onChange.invoke(null, i);
        }
    }
}
