package com.tencent.cos.xml.common;

/* loaded from: classes2.dex */
public enum MetaDataDirective {
    COPY("Copy"),
    REPLACED("Replaced");
    
    public String directive;

    MetaDataDirective(String str) {
        this.directive = str;
    }

    public static MetaDataDirective fromValue(String str) {
        MetaDataDirective[] values;
        for (MetaDataDirective metaDataDirective : values()) {
            if (metaDataDirective.directive.equalsIgnoreCase(str)) {
                return metaDataDirective;
            }
        }
        return null;
    }

    public String getMetaDirective() {
        return this.directive;
    }
}
