package com.yanzhenjie.permission.runtime;

import com.yanzhenjie.permission.runtime.Runtime.PermissionRequestFactory;
import com.yanzhenjie.permission.source.Source;

public class MRequestFactory implements PermissionRequestFactory {
    public PermissionRequest create(Source source) {
        return new MRequest(source);
    }
}
