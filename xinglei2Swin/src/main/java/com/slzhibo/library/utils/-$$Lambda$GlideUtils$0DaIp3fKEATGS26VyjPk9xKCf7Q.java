package com.slzhibo.library.utils;

import io.reactivex.functions.Function;
import java.io.File;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$GlideUtils$0DaIp3fKEATGS26VyjPk9xKCf7Q implements Function {
    private final /* synthetic */ File f$0;
    private final /* synthetic */ String f$1;

    public /* synthetic */ -$$Lambda$GlideUtils$0DaIp3fKEATGS26VyjPk9xKCf7Q(File file, String str) {
        this.f$0 = file;
        this.f$1 = str;
    }

    public final Object apply(Object obj) {
        return GlideUtils.formatDecodeImage2File(this.f$0, this.f$1);
    }
}
