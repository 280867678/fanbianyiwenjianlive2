package com.amazonaws.util;

class Base32Codec extends AbstractBase32Codec {
    private static final int OFFSET = 26;
    private static final int OFFSET_OF_2 = 24;

    private static byte[] alphabets() {
        return CodecUtils.toBytesDirect("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
    }

    Base32Codec() {
        super(alphabets());
    }

    protected int pos(byte b) {
        byte b2 = Base32Codec$LazyHolder.access$000()[b];
        if (b2 > (byte) -1) {
            return b2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid base 32 character: '");
        stringBuilder.append((char) b);
        stringBuilder.append("'");
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
