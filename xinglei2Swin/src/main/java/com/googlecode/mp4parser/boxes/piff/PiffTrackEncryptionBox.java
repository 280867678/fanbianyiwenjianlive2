package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.boxes.UserBox;
import com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox;
import org.apache.commons.compress.archivers.tar.TarConstants;

public class PiffTrackEncryptionBox extends AbstractTrackEncryptionBox {
    public int getFlags() {
        return 0;
    }

    public PiffTrackEncryptionBox() {
        super(UserBox.TYPE);
    }

    public byte[] getUserType() {
        return new byte[]{(byte) -119, (byte) 116, (byte) -37, (byte) -50, (byte) 123, (byte) -25, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 81, (byte) -124, (byte) -7, (byte) 113, (byte) 72, (byte) -7, (byte) -120, (byte) 37, (byte) 84};
    }
}
