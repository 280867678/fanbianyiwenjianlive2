package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap;

public enum ProtoBuf$TypeParameter$Variance implements EnumLite {
    IN(0, 0),
    OUT(1, 1),
    INV(2, 2);
    
    private static EnumLiteMap<ProtoBuf$TypeParameter$Variance> internalValueMap;
    private final int value;

    static {
        internalValueMap = new EnumLiteMap<ProtoBuf$TypeParameter$Variance>() {
            public ProtoBuf$TypeParameter$Variance findValueByNumber(int i) {
                return ProtoBuf$TypeParameter$Variance.valueOf(i);
            }
        };
    }

    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf$TypeParameter$Variance valueOf(int i) {
        if (i == 0) {
            return IN;
        }
        if (i != 1) {
            return i != 2 ? 0 : INV;
        } else {
            return OUT;
        }
    }

    private ProtoBuf$TypeParameter$Variance(int i, int i2) {
        this.value = i2;
    }
}
