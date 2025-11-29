package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {

    /* renamed from: a */
    public static final TypeAdapterFactory f27791a = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Object.class) {
                return new ObjectTypeAdapter(gson);
            }
            return null;
        }
    };

    /* renamed from: b */
    public final Gson f27792b;

    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$2 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C41272 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27793a = new int[JsonToken.values().length];

        static {
            try {
                f27793a[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27793a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27793a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27793a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27793a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27793a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ObjectTypeAdapter(Gson gson) {
        this.f27792b = gson;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public Object mo15235a(JsonReader jsonReader) throws IOException {
        switch (C41272.f27793a[jsonReader.mo15209aa().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                jsonReader.mo15214a();
                while (jsonReader.mo15191h()) {
                    arrayList.add(mo15235a(jsonReader));
                }
                jsonReader.mo15195f();
                return arrayList;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                jsonReader.mo15208b();
                while (jsonReader.mo15191h()) {
                    linkedTreeMap.put(jsonReader.mo15218W(), mo15235a(jsonReader));
                }
                jsonReader.mo15193g();
                return linkedTreeMap;
            case 3:
                return jsonReader.mo15216Y();
            case 4:
                return Double.valueOf(jsonReader.mo15221T());
            case 5:
                return Boolean.valueOf(jsonReader.mo15222S());
            case 6:
                jsonReader.mo15217X();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public void mo15233a(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.mo15187S();
            return;
        }
        TypeAdapter a = this.f27792b.m15438a((Class) obj.getClass());
        if (a instanceof ObjectTypeAdapter) {
            jsonWriter.mo15171d();
            jsonWriter.mo15166f();
            return;
        }
        a.mo15233a(jsonWriter, obj);
    }
}
