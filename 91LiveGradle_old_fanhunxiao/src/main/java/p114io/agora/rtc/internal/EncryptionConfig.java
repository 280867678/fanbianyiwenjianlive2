package p114io.agora.rtc.internal;

/* renamed from: io.agora.rtc.internal.EncryptionConfig */
public class EncryptionConfig {
    public String encryptionKey = null;
    public EncryptionMode encryptionMode = EncryptionMode.AES_128_XTS;

    /* renamed from: io.agora.rtc.internal.EncryptionConfig$EncryptionMode */
    public enum EncryptionMode {
        AES_128_XTS(1),
        AES_128_ECB(2),
        AES_256_XTS(3),
        SM4_128_ECB(4),
        MODE_END(5);
        
        private int value;

        private EncryptionMode(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }
}
