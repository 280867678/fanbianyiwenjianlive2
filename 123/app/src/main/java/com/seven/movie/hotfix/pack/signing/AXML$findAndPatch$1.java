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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer invoke() {
        /*
            r3 = this;
            r0 = 8
        L_0x0002:
            com.seven.movie.hotfix.pack.signing.AXML r1 = r3.this$0
            byte[] r1 = r1.getBytes()
            int r1 = r1.length
            if (r0 >= r1) goto L_0x0021
            java.nio.ByteBuffer r1 = r3.$buffer
            int r1 = r1.getInt(r0)
            r2 = 1835009(0x1c0001, float:2.571395E-39)
            if (r1 != r2) goto L_0x0017
            return r0
        L_0x0017:
            java.nio.ByteBuffer r1 = r3.$buffer
            int r2 = r0 + 4
            int r1 = r1.getInt(r2)
            int r0 = r0 + r1
            goto L_0x0002
        L_0x0021:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.pack.signing.AXML$findAndPatch$1.invoke():int");
    }
}
