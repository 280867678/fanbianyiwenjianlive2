package com.alexii.j2v8debugger;

import com.eclipsesource.p029v8.C1745V8;
import com.eclipsesource.p029v8.inspector.V8Inspector;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m104d2 = {"<anonymous>", "Lcom/eclipsesource/v8/inspector/V8Inspector;", "kotlin.jvm.PlatformType", "invoke"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class V8Messenger$v8Inspector$2 extends Lambda implements Function0<V8Inspector> {
    final /* synthetic */ C1745V8 $v8;
    final /* synthetic */ V8Messenger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V8Messenger$v8Inspector$2(V8Messenger v8Messenger, C1745V8 v8) {
        super(0);
        this.this$0 = v8Messenger;
        this.$v8 = v8;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final V8Inspector invoke() {
        return V8Inspector.createV8Inspector(this.$v8, this.this$0, V8Messenger.TAG);
    }
}
