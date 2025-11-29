package com.idehub.GoogleAnalyticsBridge;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.List;
import java.util.Map;

public class ConvertToWritable {
    public static WritableMap map(Map<String, Object> map) {
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                createMap.putNull(key);
            } else if (value instanceof Integer) {
                createMap.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                createMap.putDouble(key, ((Double) value).doubleValue());
            } else if (value instanceof Double) {
                createMap.putDouble(key, ((Double) value).doubleValue());
            } else if (value instanceof List) {
                createMap.putArray(key, array((List) value));
            } else if (value instanceof Map) {
                createMap.putMap(key, map((Map) value));
            } else if (value instanceof String) {
                createMap.putString(key, (String) value);
            } else {
                createMap.putString(key, value.toString());
            }
        }
        return createMap;
    }

    public static WritableArray array(List<Object> list) {
        WritableArray createArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj == null) {
                createArray.pushNull();
            } else if (obj instanceof Integer) {
                createArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                createArray.pushDouble(((Double) obj).doubleValue());
            } else if (obj instanceof Double) {
                createArray.pushDouble(((Double) obj).doubleValue());
            } else if (obj instanceof List) {
                createArray.pushArray(array((List) obj));
            } else if (obj instanceof Map) {
                createArray.pushMap(map((Map) obj));
            } else if (obj instanceof String) {
                createArray.pushString((String) obj);
            } else {
                createArray.pushString(obj.toString());
            }
        }
        return createArray;
    }
}
