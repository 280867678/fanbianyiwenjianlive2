package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.Pack;

public final class XMSSMTPublicKeyParameters extends XMSSMTKeyParameters implements XMSSStoreableObjectInterface, Encodable {
    private final int oid;
    private final XMSSMTParameters params;
    private final byte[] publicSeed;
    private final byte[] root;

    private XMSSMTPublicKeyParameters(XMSSMTPublicKeyParameters$Builder xMSSMTPublicKeyParameters$Builder) {
        int i = 0;
        super(false, XMSSMTPublicKeyParameters$Builder.access$000(xMSSMTPublicKeyParameters$Builder).getTreeDigest());
        this.params = XMSSMTPublicKeyParameters$Builder.access$000(xMSSMTPublicKeyParameters$Builder);
        XMSSMTParameters xMSSMTParameters = this.params;
        if (xMSSMTParameters != null) {
            int treeDigestSize = xMSSMTParameters.getTreeDigestSize();
            byte[] access$100 = XMSSMTPublicKeyParameters$Builder.access$100(xMSSMTPublicKeyParameters$Builder);
            if (access$100 == null) {
                if (this.params.getOid() != null) {
                    i = this.params.getOid().getOid();
                }
                this.oid = i;
                byte[] access$200 = XMSSMTPublicKeyParameters$Builder.access$200(xMSSMTPublicKeyParameters$Builder);
                if (access$200 == null) {
                    this.root = new byte[treeDigestSize];
                } else if (access$200.length == treeDigestSize) {
                    this.root = access$200;
                } else {
                    throw new IllegalArgumentException("length of root must be equal to length of digest");
                }
                byte[] access$300 = XMSSMTPublicKeyParameters$Builder.access$300(xMSSMTPublicKeyParameters$Builder);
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

    public XMSSMTParameters getParameters() {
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
