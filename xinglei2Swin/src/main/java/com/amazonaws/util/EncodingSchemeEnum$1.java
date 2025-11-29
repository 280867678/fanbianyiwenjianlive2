package com.amazonaws.util;

enum EncodingSchemeEnum$1 extends EncodingSchemeEnum {
    EncodingSchemeEnum$1(String str, int i) {
        super(str, i, null);
    }

    public String encodeAsString(byte[] bArr) {
        return Base16.encodeAsString(bArr);
    }

    public byte[] decode(String str) {
        return Base16.decode(str);
    }
}
