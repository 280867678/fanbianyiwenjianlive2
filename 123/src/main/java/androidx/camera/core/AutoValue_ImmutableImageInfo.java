package androidx.camera.core;

import androidx.annotation.Nullable;
import com.alipay.sdk.util.i;

final class AutoValue_ImmutableImageInfo extends ImmutableImageInfo {
    private final int rotationDegrees;
    private final Object tag;
    private final long timestamp;

    AutoValue_ImmutableImageInfo(@Nullable Object obj, long j, int i) {
        this.tag = obj;
        this.timestamp = j;
        this.rotationDegrees = i;
    }

    @Nullable
    public Object getTag() {
        return this.tag;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getRotationDegrees() {
        return this.rotationDegrees;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImmutableImageInfo{tag=");
        stringBuilder.append(this.tag);
        stringBuilder.append(", timestamp=");
        stringBuilder.append(this.timestamp);
        stringBuilder.append(", rotationDegrees=");
        stringBuilder.append(this.rotationDegrees);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r8) {
        /*
        r7 = this;
        r0 = 1;
        if (r8 != r7) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r8 instanceof androidx.camera.core.ImmutableImageInfo;
        r2 = 0;
        if (r1 == 0) goto L_0x0035;
    L_0x0009:
        r8 = (androidx.camera.core.ImmutableImageInfo) r8;
        r1 = r7.tag;
        if (r1 != 0) goto L_0x0016;
    L_0x000f:
        r1 = r8.getTag();
        if (r1 != 0) goto L_0x0033;
    L_0x0015:
        goto L_0x0020;
    L_0x0016:
        r3 = r8.getTag();
        r1 = r1.equals(r3);
        if (r1 == 0) goto L_0x0033;
    L_0x0020:
        r3 = r7.timestamp;
        r5 = r8.getTimestamp();
        r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1));
        if (r1 != 0) goto L_0x0033;
    L_0x002a:
        r1 = r7.rotationDegrees;
        r8 = r8.getRotationDegrees();
        if (r1 != r8) goto L_0x0033;
    L_0x0032:
        goto L_0x0034;
    L_0x0033:
        r0 = 0;
    L_0x0034:
        return r0;
    L_0x0035:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.AutoValue_ImmutableImageInfo.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        Object obj = this.tag;
        int hashCode = ((obj == null ? 0 : obj.hashCode()) ^ 1000003) * 1000003;
        long j = this.timestamp;
        return ((hashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.rotationDegrees;
    }
}
