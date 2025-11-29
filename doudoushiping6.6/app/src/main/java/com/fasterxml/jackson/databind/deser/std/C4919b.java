package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.CreatorProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;

/* renamed from: com.fasterxml.jackson.databind.deser.std.b */
/* loaded from: classes3.dex */
public class C4919b extends AbstractC4908m.C4909a {
    @Override // com.fasterxml.jackson.databind.deser.AbstractC4908m
    public boolean canCreateFromObjectWith() {
        return true;
    }

    public C4919b() {
        super(JsonLocation.class);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4908m
    public SettableBeanProperty[] getFromObjectArguments(DeserializationConfig deserializationConfig) {
        JavaType constructType = deserializationConfig.constructType(Integer.TYPE);
        JavaType constructType2 = deserializationConfig.constructType(Long.TYPE);
        return new SettableBeanProperty[]{m53587a("sourceRef", deserializationConfig.constructType(Object.class), 0), m53587a("byteOffset", constructType2, 1), m53587a("charOffset", constructType2, 2), m53587a("lineNr", constructType, 3), m53587a("columnNr", constructType, 4)};
    }

    /* renamed from: a */
    private static CreatorProperty m53587a(String str, JavaType javaType, int i) {
        return new CreatorProperty(PropertyName.construct(str), javaType, null, null, null, null, i, null, PropertyMetadata.STD_REQUIRED);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4908m
    public Object createFromObjectWith(DeserializationContext deserializationContext, Object[] objArr) {
        return new JsonLocation(objArr[0], m53588a(objArr[1]), m53588a(objArr[2]), m53586b(objArr[3]), m53586b(objArr[4]));
    }

    /* renamed from: a */
    private static final long m53588a(Object obj) {
        if (obj == null) {
            return 0L;
        }
        return ((Number) obj).longValue();
    }

    /* renamed from: b */
    private static final int m53586b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return ((Number) obj).intValue();
    }
}
