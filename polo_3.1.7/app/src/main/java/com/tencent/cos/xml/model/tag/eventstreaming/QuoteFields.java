package com.tencent.cos.xml.model.tag.eventstreaming;

/* loaded from: classes2.dex */
public enum QuoteFields {
    ALWAYS("ALWAYS"),
    ASNEEDED("ASNEEDED");
    
    public final String value;

    QuoteFields(String str) {
        this.value = str;
    }

    public static QuoteFields fromValue(String str) {
        QuoteFields[] values;
        if (str == null || "".equals(str)) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        for (QuoteFields quoteFields : values()) {
            if (quoteFields.toString().equals(str)) {
                return quoteFields;
            }
        }
        throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
