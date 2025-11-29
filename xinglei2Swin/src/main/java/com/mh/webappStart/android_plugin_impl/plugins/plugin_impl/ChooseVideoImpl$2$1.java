package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.widget.Toast;
import io.reactivex.functions.Consumer;

class ChooseVideoImpl$2$1 implements Consumer<Boolean> {
    final /* synthetic */ ChooseVideoImpl$2 this$1;

    ChooseVideoImpl$2$1(ChooseVideoImpl$2 chooseVideoImpl$2) {
        this.this$1 = chooseVideoImpl$2;
    }

    public void accept(Boolean bool) throws Exception {
        if (bool.booleanValue() != null) {
            Toast.makeText(this.this$1.val$webViewFragment.getContext(), "允许了权限!", 0).show();
            bool = this.this$1;
            bool.this$0.doRecordVideoWork(bool.val$webViewFragment, bool.val$chooseVideoParamsBean, bool.val$pluginCallback);
            return;
        }
        Toast.makeText(this.this$1.val$webViewFragment.getContext(), "未授权权限，部分功能不能使用", 0).show();
    }
}
