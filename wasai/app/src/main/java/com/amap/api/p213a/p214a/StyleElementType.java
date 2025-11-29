package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.dh */
/* loaded from: classes.dex */
public enum StyleElementType {
    STYLE_ELEMENT_LABELFILL_OLD("labels.text.fill", 0),
    STYLE_ELEMENT_LABELSTROKE_OLD("labels.text.stroke", 1),
    STYLE_ELEMENT_GEOMETRYSTROKE_OLD("geometry.stroke", 2),
    STYLE_ELEMENT_GEOMETRYFILL_OLD("geometry.fill", 3),
    STYLE_ELEMENT_LABELFILL("textFillColor", 0),
    STYLE_ELEMENT_LABELSTROKE("textStrokeColor", 1),
    STYLE_ELEMENT_GEOMETRYSTROKE("strokeColor", 2),
    STYLE_ELEMENT_GEOMETRYFILL("fillColor", 3),
    STYLE_ELEMENT_GEOMETRYFILL1("color", 3),
    STYLE_ELEMENT_GEOMETRYFILL2("textureName", 3),
    STYLE_ELEMENT_BACKGROUNDFILL("backgroundColor", 4),
    STYLE_ELEMENT_VISIBLE("visible", 5);
    

    /* renamed from: m */
    private String f9297m;

    /* renamed from: n */
    private int f9298n;

    StyleElementType(String str, int i) {
        this.f9297m = str;
        this.f9298n = i;
    }

    /* renamed from: a */
    public String m15627a() {
        return this.f9297m;
    }

    /* renamed from: a */
    public static int m15626a(String str) {
        StyleElementType[] values;
        for (StyleElementType dhVar : values()) {
            if (dhVar.m15627a().equals(str)) {
                return dhVar.f9298n;
            }
        }
        return -1;
    }
}
