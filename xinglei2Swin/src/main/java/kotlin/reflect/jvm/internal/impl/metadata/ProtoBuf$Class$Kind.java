package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap;

public enum ProtoBuf$Class$Kind implements EnumLite {
    CLASS(0, 0),
    INTERFACE(1, 1),
    ENUM_CLASS(2, 2),
    ENUM_ENTRY(3, 3),
    ANNOTATION_CLASS(4, 4),
    OBJECT(5, 5),
    COMPANION_OBJECT(6, 6);
    
    private static EnumLiteMap<ProtoBuf$Class$Kind> internalValueMap;
    private final int value;

    static {
        internalValueMap = new EnumLiteMap<ProtoBuf$Class$Kind>() {
            public ProtoBuf$Class$Kind findValueByNumber(int i) {
                return ProtoBuf$Class$Kind.valueOf(i);
            }
        };
    }

    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf$Class$Kind valueOf(int i) {
        switch (i) {
            case 0:
                return CLASS;
            case 1:
                return INTERFACE;
            case 2:
                return ENUM_CLASS;
            case 3:
                return ENUM_ENTRY;
            case 4:
                return ANNOTATION_CLASS;
            case 5:
                return OBJECT;
            case 6:
                return COMPANION_OBJECT;
            default:
                return 0;
        }
    }

    private ProtoBuf$Class$Kind(int i, int i2) {
        this.value = i2;
    }
}
