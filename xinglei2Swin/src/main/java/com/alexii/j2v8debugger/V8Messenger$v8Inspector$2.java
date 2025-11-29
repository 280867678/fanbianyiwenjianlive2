package com.alexii.j2v8debugger;

import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.inspector.V8Inspector;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/eclipsesource/v8/inspector/V8Inspector;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
final class V8Messenger$v8Inspector$2 extends Lambda implements Function0<V8Inspector> {
    final /* synthetic */ V8 $v8;
    final /* synthetic */ V8Messenger this$0;

    V8Messenger$v8Inspector$2(V8Messenger v8Messenger, V8 v8) {
        this.this$0 = v8Messenger;
        this.$v8 = v8;
        super(0);
    }

    public final V8Inspector invoke() {
        return V8Inspector.createV8Inspector(this.$v8, this.this$0, V8Messenger.TAG);
    }
}
