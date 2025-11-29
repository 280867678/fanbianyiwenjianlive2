package com.lxj.xpopup.util;

import com.lxj.xpopup.util.XPermission.OnRationaleListener.ShouldRequest;

class XPermission$1 implements ShouldRequest {
    final /* synthetic */ XPermission this$0;

    XPermission$1(XPermission xPermission) {
        this.this$0 = xPermission;
    }

    public void again(boolean z) {
        if (z) {
            XPermission.access$000(this.this$0);
        } else {
            XPermission.access$100(this.this$0);
        }
    }
}
