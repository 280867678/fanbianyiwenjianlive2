package org.java_websocket.extensions;

import com.alipay.sdk.util.i;
import java.util.LinkedHashMap;
import java.util.Map;

public class ExtensionRequestData {
    public static String EMPTY_VALUE = "";
    private String extensionName;
    private Map<String, String> extensionParameters = new LinkedHashMap();

    private ExtensionRequestData() {
    }

    public static ExtensionRequestData parseExtensionRequest(String str) {
        ExtensionRequestData extensionRequestData = new ExtensionRequestData();
        str = str.split(i.b);
        extensionRequestData.extensionName = str[0].trim();
        for (int i = 1; i < str.length; i++) {
            String[] split = str[i].split("=");
            Object obj = EMPTY_VALUE;
            if (split.length > 1) {
                obj = split[1].trim();
                String str2 = "\"";
                if (!(obj.startsWith(str2) && obj.endsWith(str2))) {
                    str2 = "'";
                    if (obj.startsWith(str2)) {
                        if (obj.endsWith(str2)) {
                            if (obj.length() <= 2) {
                            }
                        }
                    }
                }
                obj = obj.substring(1, obj.length() - 1);
            }
            extensionRequestData.extensionParameters.put(split[0].trim(), obj);
        }
        return extensionRequestData;
    }

    public String getExtensionName() {
        return this.extensionName;
    }

    public Map<String, String> getExtensionParameters() {
        return this.extensionParameters;
    }
}
