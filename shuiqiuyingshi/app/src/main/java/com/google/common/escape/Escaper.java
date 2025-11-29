package com.google.common.escape;

import com.google.common.base.Function;

/* loaded from: classes6.dex */
public abstract class Escaper {
    private final Function<String, String> asFunction = new Function<String, String>() { // from class: com.google.common.escape.Escaper.1
        @Override // com.google.common.base.Function
        /* renamed from: apply  reason: avoid collision after fix types in other method */
        public String mo1174apply(String str) {
            return Escaper.this.escape(str);
        }
    };

    public abstract String escape(String str);

    public final Function<String, String> asFunction() {
        return this.asFunction;
    }
}
