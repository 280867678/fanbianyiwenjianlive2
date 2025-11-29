package com.gen.mh.webapp_extensions.rxpermission;

import io.reactivex.functions.BiConsumer;

class Permission$1 implements BiConsumer<StringBuilder, String> {
    final /* synthetic */ Permission this$0;

    Permission$1(Permission permission) {
        this.this$0 = permission;
    }

    public void accept(StringBuilder stringBuilder, String str) throws Exception {
        if (stringBuilder.length() == 0) {
            stringBuilder.append(str);
            return;
        }
        stringBuilder.append(", ");
        stringBuilder.append(str);
    }
}
