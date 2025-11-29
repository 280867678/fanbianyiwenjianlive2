package io.agora.rtc.internal;

/* loaded from: classes2.dex */
public class EncryptionConfig {
    public EncryptionMode encryptionMode = EncryptionMode.AES_128_XTS;
    public String encryptionKey = null;

    /* loaded from: classes2.dex */
    public enum EncryptionMode {
        AES_128_XTS(1),
        AES_128_ECB(2),
        AES_256_XTS(3),
        SM4_128_ECB(4),
        MODE_END(5);
        
        public int value;

        EncryptionMode(int i2) {
            this.value = i2;
        }

        public int getValue() {
            return this.value;
        }
    }
}
