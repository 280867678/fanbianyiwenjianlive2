package kotlin.reflect.jvm.internal.impl.descriptors;

public enum CallableMemberDescriptor$Kind {
    DECLARATION,
    FAKE_OVERRIDE,
    DELEGATION,
    SYNTHESIZED;

    public boolean isReal() {
        return this != FAKE_OVERRIDE;
    }
}
