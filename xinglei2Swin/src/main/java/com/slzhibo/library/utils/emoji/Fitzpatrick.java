package com.slzhibo.library.utils.emoji;

public enum Fitzpatrick {
    TYPE_1_2("🏻"),
    TYPE_3("🏼"),
    TYPE_4("🏽"),
    TYPE_5("🏾"),
    TYPE_6("🏿");
    
    public final String unicode;

    private Fitzpatrick(String str) {
        this.unicode = str;
    }

    public static Fitzpatrick fitzpatrickFromUnicode(String str) {
        for (Fitzpatrick fitzpatrick : values()) {
            if (fitzpatrick.unicode.equals(str)) {
                return fitzpatrick;
            }
        }
        return null;
    }

    public static com.slzhibo.library.utils.emoji.Fitzpatrick fitzpatrickFromType(java.lang.String r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r0.toUpperCase();	 Catch:{ IllegalArgumentException -> 0x0009 }
        r0 = valueOf(r0);	 Catch:{ IllegalArgumentException -> 0x0009 }
        return r0;
    L_0x0009:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.emoji.Fitzpatrick.fitzpatrickFromType(java.lang.String):com.slzhibo.library.utils.emoji.Fitzpatrick");
    }
}
