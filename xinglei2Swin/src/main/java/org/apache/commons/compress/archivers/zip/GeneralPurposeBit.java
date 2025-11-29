package org.apache.commons.compress.archivers.zip;

public final class GeneralPurposeBit {
    private static final int DATA_DESCRIPTOR_FLAG = 8;
    private static final int ENCRYPTION_FLAG = 1;
    private static final int NUMBER_OF_SHANNON_FANO_TREES_FLAG = 4;
    private static final int SLIDING_DICTIONARY_SIZE_FLAG = 2;
    private static final int STRONG_ENCRYPTION_FLAG = 64;
    public static final int UFT8_NAMES_FLAG = 2048;
    private boolean dataDescriptorFlag = false;
    private boolean encryptionFlag = false;
    private boolean languageEncodingFlag = false;
    private int numberOfShannonFanoTrees;
    private int slidingDictionarySize;
    private boolean strongEncryptionFlag = false;

    public boolean usesUTF8ForNames() {
        return this.languageEncodingFlag;
    }

    public void useUTF8ForNames(boolean z) {
        this.languageEncodingFlag = z;
    }

    public boolean usesDataDescriptor() {
        return this.dataDescriptorFlag;
    }

    public void useDataDescriptor(boolean z) {
        this.dataDescriptorFlag = z;
    }

    public boolean usesEncryption() {
        return this.encryptionFlag;
    }

    public void useEncryption(boolean z) {
        this.encryptionFlag = z;
    }

    public boolean usesStrongEncryption() {
        return this.encryptionFlag && this.strongEncryptionFlag;
    }

    public void useStrongEncryption(boolean z) {
        this.strongEncryptionFlag = z;
        if (z) {
            useEncryption(true);
        }
    }

    int getSlidingDictionarySize() {
        return this.slidingDictionarySize;
    }

    int getNumberOfShannonFanoTrees() {
        return this.numberOfShannonFanoTrees;
    }

    public byte[] encode() {
        int i = 0;
        int i2 = ((this.dataDescriptorFlag ? 8 : 0) | (this.languageEncodingFlag ? 2048 : 0)) | this.encryptionFlag;
        if (this.strongEncryptionFlag) {
            i = 64;
        }
        return ZipShort.getBytes(i2 | i);
    }

    public static GeneralPurposeBit parse(byte[] bArr, int i) {
        bArr = ZipShort.getValue(bArr, i);
        i = new GeneralPurposeBit();
        boolean z = false;
        i.useDataDescriptor((bArr & 8) != 0);
        i.useUTF8ForNames((bArr & 2048) != 0);
        i.useStrongEncryption((bArr & 64) != 0);
        if ((bArr & 1) != 0) {
            z = true;
        }
        i.useEncryption(z);
        i.slidingDictionarySize = (bArr & 2) != 0 ? 8192 : 4096;
        i.numberOfShannonFanoTrees = (bArr & 4) != null ? 3 : 2;
        return i;
    }

    public int hashCode() {
        return ((((((this.encryptionFlag * 17) + this.strongEncryptionFlag) * 13) + this.languageEncodingFlag) * 7) + this.dataDescriptorFlag) * 3;
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof GeneralPurposeBit)) {
            return false;
        }
        GeneralPurposeBit generalPurposeBit = (GeneralPurposeBit) obj;
        if (generalPurposeBit.encryptionFlag == this.encryptionFlag && generalPurposeBit.strongEncryptionFlag == this.strongEncryptionFlag && generalPurposeBit.languageEncodingFlag == this.languageEncodingFlag && generalPurposeBit.dataDescriptorFlag == this.dataDescriptorFlag) {
            z = true;
        }
        return z;
    }
}
