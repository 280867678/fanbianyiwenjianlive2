package com.tencent.cos.xml.common;

/* loaded from: classes.dex */
public enum COSStorageClass {
    STANDARD("Standard"),
    STANDARD_IA("Standard_IA"),
    NEARLINE("Nearline");
    
    private String cosStorageClass;

    COSStorageClass(String str) {
        this.cosStorageClass = str;
    }

    public String getStorageClass() {
        return this.cosStorageClass;
    }

    public static COSStorageClass fromString(String str) {
        COSStorageClass[] values;
        for (COSStorageClass cOSStorageClass : values()) {
            if (cOSStorageClass.cosStorageClass.equalsIgnoreCase(str)) {
                return cOSStorageClass;
            }
        }
        return null;
    }
}
