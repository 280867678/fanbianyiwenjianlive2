package kotlin.reflect.jvm.internal.calls;

import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes2.dex */
final class AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2 extends Lambda implements Function0<Integer> {
    final /* synthetic */ Map $values;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2(Map map) {
        super(0);
        this.$values = map;
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer invoke() {
        /*
            r5 = this;
            java.util.Map r0 = r5.$values
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x000b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0092
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            boolean r4 = r2 instanceof boolean[]
            if (r4 == 0) goto L_0x002c
            boolean[] r2 = (boolean[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x002c:
            boolean r4 = r2 instanceof char[]
            if (r4 == 0) goto L_0x0037
            char[] r2 = (char[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x0037:
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L_0x0042
            byte[] r2 = (byte[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x0042:
            boolean r4 = r2 instanceof short[]
            if (r4 == 0) goto L_0x004d
            short[] r2 = (short[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x004d:
            boolean r4 = r2 instanceof int[]
            if (r4 == 0) goto L_0x0058
            int[] r2 = (int[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x0058:
            boolean r4 = r2 instanceof float[]
            if (r4 == 0) goto L_0x0063
            float[] r2 = (float[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x0063:
            boolean r4 = r2 instanceof long[]
            if (r4 == 0) goto L_0x006e
            long[] r2 = (long[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x006e:
            boolean r4 = r2 instanceof double[]
            if (r4 == 0) goto L_0x0079
            double[] r2 = (double[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x0079:
            boolean r4 = r2 instanceof java.lang.Object[]
            if (r4 == 0) goto L_0x0084
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r2 = java.util.Arrays.hashCode(r2)
            goto L_0x0088
        L_0x0084:
            int r2 = r2.hashCode()
        L_0x0088:
            int r3 = r3.hashCode()
            int r3 = r3 * 127
            r2 = r2 ^ r3
            int r1 = r1 + r2
            goto L_0x000b
        L_0x0092:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2.invoke():int");
    }
}
