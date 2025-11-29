package com.yanzhenjie.permission.runtime;

import com.yanzhenjie.permission.runtime.Runtime.PermissionRequestFactory;
import com.yanzhenjie.permission.source.Source;

public class LRequestFactory implements PermissionRequestFactory {
    public PermissionRequest create(Source source) {
        return new LRequest(source);
    }
}
