package com.seven.movie.hotfix.pack.signing;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"findStringPool", "", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes12.dex */
final class AXML$findAndPatch$1 extends Lambda implements Function0<Integer> {
    final /* synthetic */ ByteBuffer $buffer;
    final /* synthetic */ AXML this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXML$findAndPatch$1(AXML axml, ByteBuffer byteBuffer) {
        super(0);
        this.this$0 = axml;
        this.$buffer = byteBuffer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer invoke() {
        ?? r0 = 8;
        while (r0 < this.this$0.getBytes().length) {
            if (this.$buffer.getInt(r0) == 1835009) {
                return r0;
            }
            r0 += this.$buffer.getInt(r0 + 4);
        }
        return -1;
    }
}
