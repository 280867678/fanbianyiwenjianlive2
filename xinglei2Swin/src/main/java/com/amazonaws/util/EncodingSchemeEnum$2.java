package com.amazonaws.util;

enum EncodingSchemeEnum$2 extends EncodingSchemeEnum {
    EncodingSchemeEnum$2(String str, int i) {
        super(str, i, null);
    }

    public String encodeAsString(byte[] bArr) {
        return Base32.encodeAsString(bArr);
    }

    public byte[] decode(String str) {
        return Base32.decode(str);
    }
}
