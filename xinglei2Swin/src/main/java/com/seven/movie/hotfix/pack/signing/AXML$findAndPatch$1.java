package com.seven.movie.hotfix.pack.signing;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"findStringPool", "", "invoke"}, k = 3, mv = {1, 4, 0})
final class AXML$findAndPatch$1 extends Lambda implements Function0<Integer> {
    final /* synthetic */ ByteBuffer $buffer;
    final /* synthetic */ AXML this$0;

    AXML$findAndPatch$1(AXML axml, ByteBuffer byteBuffer) {
        this.this$0 = axml;
        this.$buffer = byteBuffer;
        super(0);
    }

    public final int invoke() {
        int i = 8;
        while (i < this.this$0.getBytes().length) {
            if (this.$buffer.getInt(i) == 1835009) {
                return i;
            }
            i += this.$buffer.getInt(i + 4);
        }
        return -1;
    }
}
