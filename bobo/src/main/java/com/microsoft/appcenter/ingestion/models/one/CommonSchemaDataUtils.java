package com.microsoft.appcenter.ingestion.models.one;

import android.support.annotation.VisibleForTesting;
import com.microsoft.appcenter.ingestion.models.json.JSONDateUtils;
import com.microsoft.appcenter.ingestion.models.properties.BooleanTypedProperty;
import com.microsoft.appcenter.ingestion.models.properties.DateTimeTypedProperty;
import com.microsoft.appcenter.ingestion.models.properties.DoubleTypedProperty;
import com.microsoft.appcenter.ingestion.models.properties.LongTypedProperty;
import com.microsoft.appcenter.ingestion.models.properties.StringTypedProperty;
import com.microsoft.appcenter.ingestion.models.properties.TypedProperty;
import com.microsoft.appcenter.utils.AppCenterLog;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class CommonSchemaDataUtils {
    @VisibleForTesting
    static final int DATA_TYPE_DATETIME = 9;
    @VisibleForTesting
    static final int DATA_TYPE_DOUBLE = 6;
    @VisibleForTesting
    static final int DATA_TYPE_INT64 = 4;
    @VisibleForTesting
    static final String METADATA_FIELDS = "f";

    public static void addCommonSchemaData(List<TypedProperty> list, CommonSchemaLog commonSchemaLog) {
        Iterator<TypedProperty> it2;
        if (list != null) {
            try {
                Data data = new Data();
                commonSchemaLog.setData(data);
                MetadataExtension metadataExtension = new MetadataExtension();
                Iterator<TypedProperty> it3 = list.iterator();
                while (it3.hasNext()) {
                    TypedProperty next = it3.next();
                    try {
                        Object validateProperty = validateProperty(next);
                        Integer metadataType = getMetadataType(next);
                        String[] split = next.getName().split("\\.", -1);
                        int length = split.length - 1;
                        JSONObject properties = data.getProperties();
                        JSONObject metadata = metadataExtension.getMetadata();
                        int i = 0;
                        while (i < length) {
                            String str = split[i];
                            JSONObject optJSONObject = properties.optJSONObject(str);
                            if (optJSONObject == null) {
                                if (properties.has(str)) {
                                    AppCenterLog.warn("AppCenter", "Property key '" + str + "' already has a value, the old value will be overridden.");
                                }
                                JSONObject jSONObject = new JSONObject();
                                properties.put(str, jSONObject);
                                properties = jSONObject;
                            } else {
                                properties = optJSONObject;
                            }
                            metadata = addIntermediateMetadata(metadata, str);
                            i++;
                            it3 = it3;
                        }
                        it2 = it3;
                        String str2 = split[length];
                        if (properties.has(str2)) {
                            AppCenterLog.warn("AppCenter", "Property key '" + str2 + "' already has a value, the old value will be overridden.");
                        }
                        properties.put(str2, validateProperty);
                        addLeafMetadata(metadataType, metadata, str2);
                    } catch (IllegalArgumentException e) {
                        it2 = it3;
                        AppCenterLog.warn("AppCenter", e.getMessage());
                    }
                    it3 = it2;
                }
                JSONObject properties2 = data.getProperties();
                String optString = properties2.optString("baseType", null);
                JSONObject optJSONObject2 = properties2.optJSONObject("baseData");
                if (optString == null && optJSONObject2 != null) {
                    AppCenterLog.warn("AppCenter", "baseData was set but baseType is missing.");
                    properties2.remove("baseData");
                    metadataExtension.getMetadata().optJSONObject("f").remove("baseData");
                }
                if (optString != null && optJSONObject2 == null) {
                    AppCenterLog.warn("AppCenter", "baseType was set but baseData is missing.");
                    properties2.remove("baseType");
                }
                if (!cleanUpEmptyObjectsInMetadata(metadataExtension.getMetadata())) {
                    if (commonSchemaLog.getExt() == null) {
                        commonSchemaLog.setExt(new Extensions());
                    }
                    commonSchemaLog.getExt().setMetadata(metadataExtension);
                }
            } catch (JSONException unused) {
            }
        }
    }

    private static Object validateProperty(TypedProperty typedProperty) throws IllegalArgumentException, JSONException {
        Object obj;
        String name = typedProperty.getName();
        if (name == null) {
            throw new IllegalArgumentException("Property key cannot be null.");
        } else if (name.equals("baseType") && !(typedProperty instanceof StringTypedProperty)) {
            throw new IllegalArgumentException("baseType must be a string.");
        } else if (name.startsWith("baseType.")) {
            throw new IllegalArgumentException("baseType must be a string.");
        } else if (!name.equals("baseData")) {
            if (typedProperty instanceof StringTypedProperty) {
                obj = ((StringTypedProperty) typedProperty).getValue();
            } else if (typedProperty instanceof LongTypedProperty) {
                obj = Long.valueOf(((LongTypedProperty) typedProperty).getValue());
            } else if (typedProperty instanceof DoubleTypedProperty) {
                obj = Double.valueOf(((DoubleTypedProperty) typedProperty).getValue());
            } else if (typedProperty instanceof DateTimeTypedProperty) {
                obj = JSONDateUtils.toString(((DateTimeTypedProperty) typedProperty).getValue());
            } else if (typedProperty instanceof BooleanTypedProperty) {
                obj = Boolean.valueOf(((BooleanTypedProperty) typedProperty).getValue());
            } else {
                throw new IllegalArgumentException("Unsupported property type: " + typedProperty.getType());
            }
            if (obj != null) {
                return obj;
            }
            throw new IllegalArgumentException("Value of property with key '" + name + "' cannot be null.");
        } else {
            throw new IllegalArgumentException("baseData must be an object.");
        }
    }

    private static Integer getMetadataType(TypedProperty typedProperty) {
        if (typedProperty instanceof LongTypedProperty) {
            return 4;
        }
        if (typedProperty instanceof DoubleTypedProperty) {
            return 6;
        }
        return typedProperty instanceof DateTimeTypedProperty ? 9 : null;
    }

    private static void addLeafMetadata(Integer num, JSONObject jSONObject, String str) throws JSONException {
        JSONObject optJSONObject = jSONObject.optJSONObject("f");
        if (num != null) {
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
                jSONObject.put("f", optJSONObject);
            }
            optJSONObject.put(str, num);
        } else if (optJSONObject != null) {
            optJSONObject.remove(str);
        }
    }

    private static JSONObject addIntermediateMetadata(JSONObject jSONObject, String str) throws JSONException {
        JSONObject optJSONObject = jSONObject.optJSONObject("f");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            jSONObject.put("f", optJSONObject);
        }
        JSONObject optJSONObject2 = optJSONObject.optJSONObject(str);
        if (optJSONObject2 != null) {
            return optJSONObject2;
        }
        JSONObject jSONObject2 = new JSONObject();
        optJSONObject.put(str, jSONObject2);
        return jSONObject2;
    }

    private static boolean cleanUpEmptyObjectsInMetadata(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            JSONObject optJSONObject = jSONObject.optJSONObject(keys.next());
            if (optJSONObject != null && cleanUpEmptyObjectsInMetadata(optJSONObject)) {
                keys.remove();
            }
        }
        return jSONObject.length() == 0;
    }
}
