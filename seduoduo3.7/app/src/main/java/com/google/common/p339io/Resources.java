package com.google.common.p339io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.List;

@Beta
@GwtIncompatible
/* renamed from: com.google.common.io.Resources */
/* loaded from: classes2.dex */
public final class Resources {

    /* renamed from: com.google.common.io.Resources$1 */
    /* loaded from: classes2.dex */
    public final class C38291 implements LineProcessor<List<String>> {

        /* renamed from: a */
        public final List<String> f26043a = Lists.m18202a();
    }

    /* renamed from: com.google.common.io.Resources$UrlByteSource */
    /* loaded from: classes2.dex */
    private static final class UrlByteSource extends ByteSource {

        /* renamed from: a */
        public final URL f26044a;

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() throws IOException {
            return this.f26044a.openStream();
        }

        public String toString() {
            return "Resources.asByteSource(" + this.f26044a + ")";
        }
    }
}
