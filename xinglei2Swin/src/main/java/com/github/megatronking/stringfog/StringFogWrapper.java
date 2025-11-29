package com.github.megatronking.stringfog;

public final class StringFogWrapper implements IStringFog {
    private IStringFog mStringFogImpl;

    public StringFogWrapper(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = java.lang.Class.forName(r4);	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x002c, IllegalAccessException -> 0x0010 }
        r0 = r0.newInstance();	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x002c, IllegalAccessException -> 0x0010 }
        r0 = (com.github.megatronking.stringfog.IStringFog) r0;	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x002c, IllegalAccessException -> 0x0010 }
        r3.mStringFogImpl = r0;	 Catch:{ ClassNotFoundException -> 0x0048, InstantiationException -> 0x002c, IllegalAccessException -> 0x0010 }
        return;
    L_0x0010:
        r4 = move-exception;
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Stringfog implementation class access failed: ";
        r1.append(r2);
        r4 = r4.getMessage();
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
    L_0x002c:
        r4 = move-exception;
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Stringfog implementation class new instance failed: ";
        r1.append(r2);
        r4 = r4.getMessage();
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
    L_0x0048:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Stringfog implementation class not found: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.megatronking.stringfog.StringFogWrapper.<init>(java.lang.String):void");
    }

    public String encrypt(String str, String str2) {
        IStringFog iStringFog = this.mStringFogImpl;
        return iStringFog == null ? str : iStringFog.encrypt(str, str2);
    }

    public String decrypt(String str, String str2) {
        IStringFog iStringFog = this.mStringFogImpl;
        return iStringFog == null ? str : iStringFog.decrypt(str, str2);
    }

    public boolean overflow(String str, String str2) {
        IStringFog iStringFog = this.mStringFogImpl;
        return (iStringFog == null || iStringFog.overflow(str, str2) == null) ? null : true;
    }
}
