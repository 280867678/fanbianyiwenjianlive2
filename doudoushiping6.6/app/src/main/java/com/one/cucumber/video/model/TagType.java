package com.one.cucumber.video.model;

/* loaded from: classes4.dex */
public enum TagType {
    LATEST(0),
    MOST_HOT(1);
    
    private final int type;

    TagType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }

    public static TagType from(int i) {
        TagType[] values;
        for (TagType tagType : values()) {
            if (i == tagType.getType()) {
                return tagType;
            }
        }
        return LATEST;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "TagType{type=" + this.type + '}';
    }
}
