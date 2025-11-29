package com.google.gson.internal.bind;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    private final ReflectionAccessor accessor = ReflectionAccessor.getInstance();
    private final ConstructorConstructor constructorConstructor;
    private final Excluder excluder;
    private final FieldNamingStrategy fieldNamingPolicy;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;

    public static final class Adapter<T> extends TypeAdapter<T> {
        private final Map<String, ReflectiveTypeAdapterFactory$BoundField> boundFields;
        private final ObjectConstructor<T> constructor;

        Adapter(ObjectConstructor<T> objectConstructor, Map<String, ReflectiveTypeAdapterFactory$BoundField> map) {
            this.constructor = objectConstructor;
            this.boundFields = map;
        }

        public T read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            T construct = this.constructor.construct();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField = (ReflectiveTypeAdapterFactory$BoundField) this.boundFields.get(jsonReader.nextName());
                    if (reflectiveTypeAdapterFactory$BoundField != null) {
                        if (reflectiveTypeAdapterFactory$BoundField.deserialized) {
                            reflectiveTypeAdapterFactory$BoundField.read(jsonReader, construct);
                        }
                    }
                    jsonReader.skipValue();
                }
                jsonReader.endObject();
                return construct;
            } catch (Throwable e) {
                throw new JsonSyntaxException(e);
            } catch (JsonReader jsonReader2) {
                throw new AssertionError(jsonReader2);
            }
        }

        public void write(JsonWriter jsonWriter, T t) throws IOException {
            if (t == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                for (ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField : this.boundFields.values()) {
                    if (reflectiveTypeAdapterFactory$BoundField.writeField(t)) {
                        jsonWriter.name(reflectiveTypeAdapterFactory$BoundField.name);
                        reflectiveTypeAdapterFactory$BoundField.write(jsonWriter, t);
                    }
                }
                jsonWriter.endObject();
            } catch (JsonWriter jsonWriter2) {
                throw new AssertionError(jsonWriter2);
            }
        }
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingStrategy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.constructorConstructor = constructorConstructor;
        this.fieldNamingPolicy = fieldNamingStrategy;
        this.excluder = excluder;
        this.jsonAdapterFactory = jsonAdapterAnnotationTypeAdapterFactory;
    }

    public boolean excludeField(Field field, boolean z) {
        return excludeField(field, z, this.excluder);
    }

    static boolean excludeField(Field field, boolean z, Excluder excluder) {
        return (excluder.excludeClass(field.getType(), z) || excluder.excludeField(field, z) != null) ? null : true;
    }

    private List<String> getFieldNames(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.fieldNamingPolicy.translateName(field));
        }
        field = serializedName.value();
        String[] alternate = serializedName.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(field);
        }
        List<String> arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(field);
        for (Object add : alternate) {
            arrayList.add(add);
        }
        return arrayList;
    }

    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class rawType = typeToken.getRawType();
        if (Object.class.isAssignableFrom(rawType)) {
            return new Adapter(this.constructorConstructor.get(typeToken), getBoundFields(gson, typeToken, rawType));
        }
        return null;
    }

    private ReflectiveTypeAdapterFactory$BoundField createBoundField(Gson gson, Field field, String str, TypeToken<?> typeToken, boolean z, boolean z2) {
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        Gson gson2 = gson;
        TypeToken<?> typeToken2 = typeToken;
        final boolean isPrimitive = Primitives.isPrimitive(typeToken.getRawType());
        Field field2 = field;
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        TypeAdapter typeAdapter = jsonAdapter != null ? reflectiveTypeAdapterFactory.jsonAdapterFactory.getTypeAdapter(reflectiveTypeAdapterFactory.constructorConstructor, gson, typeToken2, jsonAdapter) : null;
        final boolean z3 = typeAdapter != null;
        if (typeAdapter == null) {
            typeAdapter = gson.getAdapter(typeToken2);
        }
        final TypeAdapter typeAdapter2 = typeAdapter;
        field2 = field;
        gson2 = gson;
        typeToken2 = typeToken;
        return new ReflectiveTypeAdapterFactory$BoundField(str, z, z2) {
            void write(JsonWriter jsonWriter, Object obj) throws IOException, IllegalAccessException {
                TypeAdapter typeAdapter;
                obj = field2.get(obj);
                if (z3) {
                    typeAdapter = typeAdapter2;
                } else {
                    typeAdapter = new TypeAdapterRuntimeTypeWrapper(gson2, typeAdapter2, typeToken2.getType());
                }
                typeAdapter.write(jsonWriter, obj);
            }

            void read(JsonReader jsonReader, Object obj) throws IOException, IllegalAccessException {
                jsonReader = typeAdapter2.read(jsonReader);
                if (jsonReader != null || !isPrimitive) {
                    field2.set(obj, jsonReader);
                }
            }

            public boolean writeField(Object obj) throws IOException, IllegalAccessException {
                boolean z = false;
                if (!this.serialized) {
                    return false;
                }
                if (field2.get(obj) != obj) {
                    z = true;
                }
                return z;
            }
        };
    }

    private Map<String, ReflectiveTypeAdapterFactory$BoundField> getBoundFields(Gson gson, TypeToken<?> typeToken, Class<?> cls) {
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        Map<String, ReflectiveTypeAdapterFactory$BoundField> linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type = typeToken.getType();
        TypeToken typeToken2 = typeToken;
        Class cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                AccessibleObject accessibleObject = declaredFields[i];
                boolean excludeField = excludeField(accessibleObject, true);
                boolean excludeField2 = excludeField(accessibleObject, z);
                if (excludeField || excludeField2) {
                    ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField;
                    reflectiveTypeAdapterFactory.accessor.makeAccessible(accessibleObject);
                    Type resolve = C$Gson$Types.resolve(typeToken2.getType(), cls2, accessibleObject.getGenericType());
                    List fieldNames = getFieldNames(accessibleObject);
                    int size = fieldNames.size();
                    ReflectiveTypeAdapterFactory$BoundField reflectiveTypeAdapterFactory$BoundField2 = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = (String) fieldNames.get(i2);
                        boolean z2 = i2 != 0 ? false : excludeField;
                        String str2 = str;
                        reflectiveTypeAdapterFactory$BoundField = reflectiveTypeAdapterFactory$BoundField2;
                        int i3 = i2;
                        int i4 = size;
                        List list = fieldNames;
                        AccessibleObject accessibleObject2 = accessibleObject;
                        reflectiveTypeAdapterFactory$BoundField2 = reflectiveTypeAdapterFactory$BoundField == null ? (ReflectiveTypeAdapterFactory$BoundField) linkedHashMap.put(str2, createBoundField(gson, accessibleObject, str2, TypeToken.get(resolve), z2, excludeField2)) : reflectiveTypeAdapterFactory$BoundField;
                        i2 = i3 + 1;
                        excludeField = z2;
                        fieldNames = list;
                        size = i4;
                        accessibleObject = accessibleObject2;
                    }
                    reflectiveTypeAdapterFactory$BoundField = reflectiveTypeAdapterFactory$BoundField2;
                    if (reflectiveTypeAdapterFactory$BoundField != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(type);
                        stringBuilder.append(" declares multiple JSON fields named ");
                        stringBuilder.append(reflectiveTypeAdapterFactory$BoundField.name);
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                i++;
                z = false;
            }
            typeToken2 = TypeToken.get(C$Gson$Types.resolve(typeToken2.getType(), cls2, cls2.getGenericSuperclass()));
            cls2 = typeToken2.getRawType();
        }
        return linkedHashMap;
    }
}
