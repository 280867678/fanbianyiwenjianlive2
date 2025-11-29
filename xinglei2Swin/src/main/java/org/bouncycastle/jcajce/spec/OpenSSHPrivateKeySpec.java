package org.bouncycastle.jcajce.spec;

import java.security.spec.EncodedKeySpec;
import org.apache.commons.compress.archivers.tar.TarConstants;

public class OpenSSHPrivateKeySpec extends EncodedKeySpec {
    private final String format;

    public OpenSSHPrivateKeySpec(byte[] bArr) {
        String str;
        super(bArr);
        if (bArr[0] == TarConstants.LF_NORMAL) {
            str = "ASN.1";
        } else if (bArr[0] == (byte) 111) {
            str = "OpenSSH";
        } else {
            throw new IllegalArgumentException("unknown byte encoding");
        }
        this.format = str;
    }

    public String getFormat() {
        return this.format;
    }
}
