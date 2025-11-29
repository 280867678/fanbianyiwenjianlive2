package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes.dex */
public abstract class LongSerializationPolicy extends Enum<LongSerializationPolicy> {
    public static final LongSerializationPolicy DEFAULT = new a("DEFAULT", 0);
    public static final LongSerializationPolicy STRING = new LongSerializationPolicy("STRING", 1) { // from class: com.google.gson.LongSerializationPolicy.b
        @Override // com.google.gson.LongSerializationPolicy
        public k serialize(Long l) {
            return new o(String.valueOf(l));
        }
    };
    private static final /* synthetic */ LongSerializationPolicy[] o0 = {DEFAULT, STRING};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes.dex */
    static class a extends LongSerializationPolicy {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.LongSerializationPolicy
        public k serialize(Long l) {
            return new o((Number) l);
        }
    }

    private LongSerializationPolicy(String str, int i) {
    }

    public static LongSerializationPolicy valueOf(String str) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, str);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) o0.clone();
    }

    public abstract k serialize(Long l);

    /* synthetic */ LongSerializationPolicy(String str, int i, a aVar) {
        this(str, i);
    }
}
