package com.amazonaws.util;

enum EncodingSchemeEnum$3 extends EncodingSchemeEnum {
    EncodingSchemeEnum$3(String str, int i) {
        super(str, i, null);
    }

    public String encodeAsString(byte[] bArr) {
        return Base64.encodeAsString(bArr);
    }

    public byte[] decode(String str) {
        return Base64.decode(str);
    }
}
