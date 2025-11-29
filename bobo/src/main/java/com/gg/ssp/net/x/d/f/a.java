package com.gg.ssp.net.x.d.f;

import android.content.Context;
import com.gg.ssp.net.x.d.m;
import com.microsoft.codepush.react.CodePushConstants;
import java.io.InputStream;
import java.lang.reflect.Type;

/* compiled from: AssetsRequest */
public class a extends d {
    public a(m mVar, Type type) {
        super(mVar, type);
    }

    @Override // com.gg.ssp.net.x.d.f.e, com.gg.ssp.net.x.d.f.d
    public InputStream a() {
        if (this.b == null) {
            Context m = this.d.m();
            this.b = m.getResources().getAssets().open(this.c.replace(CodePushConstants.ASSETS_BUNDLE_PREFIX, ""));
            this.a = (long) this.b.available();
        }
        return this.b;
    }
}
