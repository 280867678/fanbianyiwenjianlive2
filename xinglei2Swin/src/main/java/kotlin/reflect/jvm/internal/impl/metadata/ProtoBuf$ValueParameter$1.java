package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

class ProtoBuf$ValueParameter$1 extends AbstractParser<ProtoBuf$ValueParameter> {
    ProtoBuf$ValueParameter$1() {
    }

    public ProtoBuf$ValueParameter parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return new ProtoBuf$ValueParameter(codedInputStream, extensionRegistryLite, null);
    }
}
