package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.Pack;

public final class XMSSPublicKeyParameters extends XMSSKeyParameters implements XMSSStoreableObjectInterface, Encodable {
    private final int oid;
    private final XMSSParameters params;
    private final byte[] publicSeed;
    private final byte[] root;

    private XMSSPublicKeyParameters(XMSSPublicKeyParameters$Builder xMSSPublicKeyParameters$Builder) {
        int i = 0;
        super(false, XMSSPublicKeyParameters$Builder.access$000(xMSSPublicKeyParameters$Builder).getTreeDigest());
        this.params = XMSSPublicKeyParameters$Builder.access$000(xMSSPublicKeyParameters$Builder);
        XMSSParameters xMSSParameters = this.params;
        if (xMSSParameters != null) {
            int treeDigestSize = xMSSParameters.getTreeDigestSize();
            byte[] access$100 = XMSSPublicKeyParameters$Builder.access$100(xMSSPublicKeyParameters$Builder);
            if (access$100 == null) {
                if (this.params.getOid() != null) {
                    i = this.params.getOid().getOid();
                }
                this.oid = i;
                byte[] access$200 = XMSSPublicKeyParameters$Builder.access$200(xMSSPublicKeyParameters$Builder);
                if (access$200 == null) {
                    this.root = new byte[treeDigestSize];
                } else if (access$200.length == treeDigestSize) {
                    this.root = access$200;
                } else {
                    throw new IllegalArgumentException("length of root must be equal to length of digest");
                }
                byte[] access$300 = XMSSPublicKeyParameters$Builder.access$300(xMSSPublicKeyParameters$Builder);
                if (access$300 == null) {
                    this.publicSeed = new byte[treeDigestSize];
                    return;
                } else if (access$300.length == treeDigestSize) {
                    this.publicSeed = access$300;
                    return;
                } else {
                    throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
                }
            } else if (access$100.length == treeDigestSize + treeDigestSize) {
                this.oid = 0;
                this.root = XMSSUtil.extractBytesAtOffset(access$100, 0, treeDigestSize);
                this.publicSeed = XMSSUtil.extractBytesAtOffset(access$100, treeDigestSize + 0, treeDigestSize);
                return;
            } else if (access$100.length == (treeDigestSize + 4) + treeDigestSize) {
                this.oid = Pack.bigEndianToInt(access$100, 0);
                this.root = XMSSUtil.extractBytesAtOffset(access$100, 4, treeDigestSize);
                this.publicSeed = XMSSUtil.extractBytesAtOffset(access$100, 4 + treeDigestSize, treeDigestSize);
                return;
            } else {
                throw new IllegalArgumentException("public key has wrong size");
            }
        }
        throw new NullPointerException("params == null");
    }

    public byte[] getEncoded() throws IOException {
        return toByteArray();
    }

    public XMSSParameters getParameters() {
        return this.params;
    }

    public byte[] getPublicSeed() {
        return XMSSUtil.cloneArray(this.publicSeed);
    }

    public byte[] getRoot() {
        return XMSSUtil.cloneArray(this.root);
    }

    public byte[] toByteArray() {
        byte[] bArr;
        int treeDigestSize = this.params.getTreeDigestSize();
        int i = this.oid;
        int i2 = 0;
        if (i != 0) {
            bArr = new byte[((treeDigestSize + 4) + treeDigestSize)];
            Pack.intToBigEndian(i, bArr, 0);
            i2 = 4;
        } else {
            bArr = new byte[(treeDigestSize + treeDigestSize)];
        }
        XMSSUtil.copyBytesAtOffset(bArr, this.root, i2);
        XMSSUtil.copyBytesAtOffset(bArr, this.publicSeed, i2 + treeDigestSize);
        return bArr;
    }
}
