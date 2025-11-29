package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.Pack;

public final class XMSSSignature extends XMSSReducedSignature implements XMSSStoreableObjectInterface, Encodable {
    private final int index;
    private final byte[] random;

    private XMSSSignature(XMSSSignature$Builder xMSSSignature$Builder) {
        super(xMSSSignature$Builder);
        this.index = XMSSSignature$Builder.access$000(xMSSSignature$Builder);
        int treeDigestSize = getParams().getTreeDigestSize();
        byte[] access$100 = XMSSSignature$Builder.access$100(xMSSSignature$Builder);
        if (access$100 == null) {
            this.random = new byte[treeDigestSize];
        } else if (access$100.length == treeDigestSize) {
            this.random = access$100;
        } else {
            throw new IllegalArgumentException("size of random needs to be equal to size of digest");
        }
    }

    public byte[] getEncoded() throws IOException {
        return toByteArray();
    }

    public int getIndex() {
        return this.index;
    }

    public byte[] getRandom() {
        return XMSSUtil.cloneArray(this.random);
    }

    public byte[] toByteArray() {
        int treeDigestSize = getParams().getTreeDigestSize();
        byte[] bArr = new byte[(((treeDigestSize + 4) + (getParams().getWOTSPlus().getParams().getLen() * treeDigestSize)) + (getParams().getHeight() * treeDigestSize))];
        int i = 0;
        Pack.intToBigEndian(this.index, bArr, 0);
        XMSSUtil.copyBytesAtOffset(bArr, this.random, 4);
        int i2 = 4 + treeDigestSize;
        byte[][] toByteArray = getWOTSPlusSignature().toByteArray();
        int i3 = i2;
        for (byte[] copyBytesAtOffset : toByteArray) {
            XMSSUtil.copyBytesAtOffset(bArr, copyBytesAtOffset, i3);
            i3 += treeDigestSize;
        }
        while (i < getAuthPath().size()) {
            XMSSUtil.copyBytesAtOffset(bArr, ((XMSSNode) getAuthPath().get(i)).getValue(), i3);
            i3 += treeDigestSize;
            i++;
        }
        return bArr;
    }
}
