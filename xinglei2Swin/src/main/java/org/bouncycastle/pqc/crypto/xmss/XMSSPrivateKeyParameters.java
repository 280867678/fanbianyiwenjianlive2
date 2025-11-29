package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.pqc.crypto.xmss.OTSHashAddress.Builder;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.Pack;

public final class XMSSPrivateKeyParameters extends XMSSKeyParameters implements XMSSStoreableObjectInterface, Encodable {
    private volatile BDS bdsState;
    private final XMSSParameters params;
    private final byte[] publicSeed;
    private final byte[] root;
    private final byte[] secretKeyPRF;
    private final byte[] secretKeySeed;

    private XMSSPrivateKeyParameters(XMSSPrivateKeyParameters$Builder xMSSPrivateKeyParameters$Builder) {
        super(true, XMSSPrivateKeyParameters$Builder.access$000(xMSSPrivateKeyParameters$Builder).getTreeDigest());
        this.params = XMSSPrivateKeyParameters$Builder.access$000(xMSSPrivateKeyParameters$Builder);
        XMSSParameters xMSSParameters = this.params;
        if (xMSSParameters != null) {
            int treeDigestSize = xMSSParameters.getTreeDigestSize();
            byte[] access$100 = XMSSPrivateKeyParameters$Builder.access$100(xMSSPrivateKeyParameters$Builder);
            BDS bds;
            if (access$100 != null) {
                int height = this.params.getHeight();
                int bigEndianToInt = Pack.bigEndianToInt(access$100, 0);
                if (XMSSUtil.isIndexValid(height, (long) bigEndianToInt)) {
                    this.secretKeySeed = XMSSUtil.extractBytesAtOffset(access$100, 4, treeDigestSize);
                    height = 4 + treeDigestSize;
                    this.secretKeyPRF = XMSSUtil.extractBytesAtOffset(access$100, height, treeDigestSize);
                    height += treeDigestSize;
                    this.publicSeed = XMSSUtil.extractBytesAtOffset(access$100, height, treeDigestSize);
                    height += treeDigestSize;
                    this.root = XMSSUtil.extractBytesAtOffset(access$100, height, treeDigestSize);
                    height += treeDigestSize;
                    try {
                        bds = (BDS) XMSSUtil.deserialize(XMSSUtil.extractBytesAtOffset(access$100, height, access$100.length - height), BDS.class);
                        if (bds.getIndex() == bigEndianToInt) {
                            this.bdsState = bds.withWOTSDigest(XMSSPrivateKeyParameters$Builder.access$000(xMSSPrivateKeyParameters$Builder).getTreeDigestOID());
                            return;
                        }
                        throw new IllegalStateException("serialized BDS has wrong index");
                    } catch (Throwable e) {
                        throw new IllegalArgumentException(e.getMessage(), e);
                    } catch (Throwable e2) {
                        throw new IllegalArgumentException(e2.getMessage(), e2);
                    }
                }
                throw new IllegalArgumentException("index out of bounds");
            }
            byte[] access$200 = XMSSPrivateKeyParameters$Builder.access$200(xMSSPrivateKeyParameters$Builder);
            if (access$200 == null) {
                this.secretKeySeed = new byte[treeDigestSize];
            } else if (access$200.length == treeDigestSize) {
                this.secretKeySeed = access$200;
            } else {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            access$100 = XMSSPrivateKeyParameters$Builder.access$300(xMSSPrivateKeyParameters$Builder);
            if (access$100 == null) {
                this.secretKeyPRF = new byte[treeDigestSize];
            } else if (access$100.length == treeDigestSize) {
                this.secretKeyPRF = access$100;
            } else {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            byte[] access$400 = XMSSPrivateKeyParameters$Builder.access$400(xMSSPrivateKeyParameters$Builder);
            if (access$400 == null) {
                this.publicSeed = new byte[treeDigestSize];
            } else if (access$400.length == treeDigestSize) {
                this.publicSeed = access$400;
            } else {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            access$100 = XMSSPrivateKeyParameters$Builder.access$500(xMSSPrivateKeyParameters$Builder);
            if (access$100 == null) {
                this.root = new byte[treeDigestSize];
            } else if (access$100.length == treeDigestSize) {
                this.root = access$100;
            } else {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            bds = XMSSPrivateKeyParameters$Builder.access$600(xMSSPrivateKeyParameters$Builder);
            if (bds == null) {
                if (XMSSPrivateKeyParameters$Builder.access$700(xMSSPrivateKeyParameters$Builder) >= (1 << this.params.getHeight()) - 2 || access$400 == null || access$200 == null) {
                    XMSSParameters xMSSParameters2 = this.params;
                    bds = new BDS(xMSSParameters2, (1 << xMSSParameters2.getHeight()) - 1, XMSSPrivateKeyParameters$Builder.access$700(xMSSPrivateKeyParameters$Builder));
                } else {
                    BDS bds2 = new BDS(this.params, access$400, access$200, (OTSHashAddress) new Builder().build(), XMSSPrivateKeyParameters$Builder.access$700(xMSSPrivateKeyParameters$Builder));
                }
            }
            this.bdsState = bds;
            if (XMSSPrivateKeyParameters$Builder.access$800(xMSSPrivateKeyParameters$Builder) < 0) {
                return;
            }
            if (XMSSPrivateKeyParameters$Builder.access$800(xMSSPrivateKeyParameters$Builder) != this.bdsState.getMaxIndex()) {
                throw new IllegalArgumentException("maxIndex set but not reflected in state");
            }
            return;
        }
        throw new NullPointerException("params == null");
    }

    public XMSSPrivateKeyParameters extractKeyShard(int i) {
        if (i >= 1) {
            XMSSPrivateKeyParameters build;
            synchronized (this) {
                long j = (long) i;
                if (j <= getUsagesRemaining()) {
                    build = new XMSSPrivateKeyParameters$Builder(this.params).withSecretKeySeed(this.secretKeySeed).withSecretKeyPRF(this.secretKeyPRF).withPublicSeed(this.publicSeed).withRoot(this.root).withIndex(getIndex()).withBDSState(this.bdsState.withMaxIndex((this.bdsState.getIndex() + i) - 1, this.params.getTreeDigestOID())).build();
                    if (j == getUsagesRemaining()) {
                        this.bdsState = new BDS(this.params, this.bdsState.getMaxIndex(), getIndex() + i);
                    } else {
                        OTSHashAddress oTSHashAddress = (OTSHashAddress) new Builder().build();
                        for (int i2 = 0; i2 != i; i2++) {
                            this.bdsState = this.bdsState.getNextState(this.publicSeed, this.secretKeySeed, oTSHashAddress);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
            }
            return build;
        }
        throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
    }

    BDS getBDSState() {
        return this.bdsState;
    }

    public byte[] getEncoded() throws IOException {
        byte[] toByteArray;
        synchronized (this) {
            toByteArray = toByteArray();
        }
        return toByteArray;
    }

    public int getIndex() {
        return this.bdsState.getIndex();
    }

    public XMSSPrivateKeyParameters getNextKey() {
        XMSSPrivateKeyParameters extractKeyShard;
        synchronized (this) {
            extractKeyShard = extractKeyShard(1);
        }
        return extractKeyShard;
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

    public byte[] getSecretKeyPRF() {
        return XMSSUtil.cloneArray(this.secretKeyPRF);
    }

    public byte[] getSecretKeySeed() {
        return XMSSUtil.cloneArray(this.secretKeySeed);
    }

    public long getUsagesRemaining() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (long) ((this.bdsState.getMaxIndex() - getIndex()) + 1);
        }
        return maxIndex;
    }

    XMSSPrivateKeyParameters rollKey() {
        synchronized (this) {
            this.bdsState = this.bdsState.getIndex() < this.bdsState.getMaxIndex() ? this.bdsState.getNextState(this.publicSeed, this.secretKeySeed, (OTSHashAddress) new Builder().build()) : new BDS(this.params, this.bdsState.getMaxIndex(), this.bdsState.getMaxIndex() + 1);
        }
        return this;
    }

    public byte[] toByteArray() {
        byte[] concatenate;
        synchronized (this) {
            int treeDigestSize = this.params.getTreeDigestSize();
            byte[] bArr = new byte[((((treeDigestSize + 4) + treeDigestSize) + treeDigestSize) + treeDigestSize)];
            Pack.intToBigEndian(this.bdsState.getIndex(), bArr, 0);
            XMSSUtil.copyBytesAtOffset(bArr, this.secretKeySeed, 4);
            int i = 4 + treeDigestSize;
            XMSSUtil.copyBytesAtOffset(bArr, this.secretKeyPRF, i);
            i += treeDigestSize;
            XMSSUtil.copyBytesAtOffset(bArr, this.publicSeed, i);
            XMSSUtil.copyBytesAtOffset(bArr, this.root, i + treeDigestSize);
            try {
                concatenate = Arrays.concatenate(bArr, XMSSUtil.serialize(this.bdsState));
            } catch (IOException e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("error serializing bds state: ");
                stringBuilder.append(e.getMessage());
                throw new RuntimeException(stringBuilder.toString());
            }
        }
        return concatenate;
    }
}
