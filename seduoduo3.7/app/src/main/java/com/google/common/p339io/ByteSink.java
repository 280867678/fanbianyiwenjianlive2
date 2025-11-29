package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import java.nio.charset.Charset;

@GwtIncompatible
/* renamed from: com.google.common.io.ByteSink */
/* loaded from: classes2.dex */
public abstract class ByteSink {

    /* renamed from: com.google.common.io.ByteSink$AsCharSink */
    /* loaded from: classes2.dex */
    private final class AsCharSink extends CharSink {

        /* renamed from: a */
        public final Charset f25977a;
        public final /* synthetic */ ByteSink this$0;

        public String toString() {
            return this.this$0.toString() + ".asCharSink(" + this.f25977a + ")";
        }
    }
}
