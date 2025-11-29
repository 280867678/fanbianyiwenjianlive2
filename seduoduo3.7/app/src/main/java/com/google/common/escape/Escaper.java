package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class Escaper {

    /* renamed from: a */
    public final Function<String, String> f25692a = new Function<String, String>() { // from class: com.google.common.escape.Escaper.1
        /* renamed from: a */
        public String apply(String str) {
            return Escaper.this.mo17203a(str);
        }
    };

    /* renamed from: a */
    public abstract String mo17203a(String str);
}
