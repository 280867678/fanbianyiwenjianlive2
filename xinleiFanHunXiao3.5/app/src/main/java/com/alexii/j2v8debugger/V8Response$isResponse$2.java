package com.alexii.j2v8debugger;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "invoke"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
final class V8Response$isResponse$2 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ V8Response this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V8Response$isResponse$2(V8Response v8Response) {
        super(0);
        this.this$0 = v8Response;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final Boolean invoke2() {
        return this.this$0.f87id != null ? 1 : null;
    }
}
