package com.yanzhenjie.permission.install;

import com.yanzhenjie.permission.Options.InstallRequestFactory;
import com.yanzhenjie.permission.source.Source;

public class NRequestFactory implements InstallRequestFactory {
    public InstallRequest create(Source source) {
        return new NRequest(source);
    }
}
