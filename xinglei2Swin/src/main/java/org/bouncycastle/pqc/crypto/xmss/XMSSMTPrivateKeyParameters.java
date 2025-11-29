package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Encodable;

public final class XMSSMTPrivateKeyParameters extends XMSSMTKeyParameters implements XMSSStoreableObjectInterface, Encodable {
    private volatile BDSStateMap bdsState;
    private volatile long index;
    private final XMSSMTParameters params;
    private final byte[] publicSeed;
    private final byte[] root;
    private final byte[] secretKeyPRF;
    private final byte[] secretKeySeed;
    private volatile boolean used;

    private XMSSMTPrivateKeyParameters(XMSSMTPrivateKeyParameters$Builder xMSSMTPrivateKeyParameters$Builder) {
        super(true, XMSSMTPrivateKeyParameters$Builder.access$000(xMSSMTPrivateKeyParameters$Builder).getTreeDigest());
        this.params = XMSSMTPrivateKeyParameters$Builder.access$000(xMSSMTPrivateKeyParameters$Builder);
        XMSSMTParameters xMSSMTParameters = this.params;
        if (xMSSMTParameters != null) {
            int treeDigestSize = xMSSMTParameters.getTreeDigestSize();
            byte[] access$100 = XMSSMTPrivateKeyParameters$Builder.access$100(xMSSMTPrivateKeyParameters$Builder);
            if (access$100 == null) {
                this.index = XMSSMTPrivateKeyParameters$Builder.access$300(xMSSMTPrivateKeyParameters$Builder);
                byte[] access$400 = XMSSMTPrivateKeyParameters$Builder.access$400(xMSSMTPrivateKeyParameters$Builder);
                if (access$400 == null) {
                    this.secretKeySeed = new byte[treeDigestSize];
                } else if (access$400.length == treeDigestSize) {
                    this.secretKeySeed = access$400;
                } else {
                    throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
                }
                access$100 = XMSSMTPrivateKeyParameters$Builder.access$500(xMSSMTPrivateKeyParameters$Builder);
                if (access$100 == null) {
                    this.secretKeyPRF = new byte[treeDigestSize];
                } else if (access$100.length == treeDigestSize) {
                    this.secretKeyPRF = access$100;
                } else {
                    throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
                }
                byte[] access$600 = XMSSMTPrivateKeyParameters$Builder.access$600(xMSSMTPrivateKeyParameters$Builder);
                if (access$600 == null) {
                    this.publicSeed = new byte[treeDigestSize];
                } else if (access$600.length == treeDigestSize) {
                    this.publicSeed = access$600;
                } else {
                    throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
                }
                access$100 = XMSSMTPrivateKeyParameters$Builder.access$700(xMSSMTPrivateKeyParameters$Builder);
                if (access$100 == null) {
                    this.root = new byte[treeDigestSize];
                } else if (access$100.length == treeDigestSize) {
                    this.root = access$100;
                } else {
                    throw new IllegalArgumentException("size of root needs to be equal size of digest");
                }
                BDSStateMap access$800 = XMSSMTPrivateKeyParameters$Builder.access$800(xMSSMTPrivateKeyParameters$Builder);
                if (access$800 == null) {
                    if (!XMSSUtil.isIndexValid(this.params.getHeight(), XMSSMTPrivateKeyParameters$Builder.access$300(xMSSMTPrivateKeyParameters$Builder)) || access$600 == null || access$400 == null) {
                        access$800 = new BDSStateMap(XMSSMTPrivateKeyParameters$Builder.access$900(xMSSMTPrivateKeyParameters$Builder) + 1);
                    } else {
                        BDSStateMap bDSStateMap = new BDSStateMap(this.params, XMSSMTPrivateKeyParameters$Builder.access$300(xMSSMTPrivateKeyParameters$Builder), access$600, access$400);
                    }
                }
                this.bdsState = access$800;
                if (XMSSMTPrivateKeyParameters$Builder.access$900(xMSSMTPrivateKeyParameters$Builder) < 0) {
                    return;
                }
                if (XMSSMTPrivateKeyParameters$Builder.access$900(xMSSMTPrivateKeyParameters$Builder) != this.bdsState.getMaxIndex()) {
                    throw new IllegalArgumentException("maxIndex set but not reflected in state");
                }
                return;
            } else if (XMSSMTPrivateKeyParameters$Builder.access$200(xMSSMTPrivateKeyParameters$Builder) != null) {
                int height = this.params.getHeight();
                int i = (height + 7) / 8;
                this.index = XMSSUtil.bytesToXBigEndian(access$100, 0, i);
                if (XMSSUtil.isIndexValid(height, this.index)) {
                    i += 0;
                    this.secretKeySeed = XMSSUtil.extractBytesAtOffset(access$100, i, treeDigestSize);
                    i += treeDigestSize;
                    this.secretKeyPRF = XMSSUtil.extractBytesAtOffset(access$100, i, treeDigestSize);
                    i += treeDigestSize;
                    this.publicSeed = XMSSUtil.extractBytesAtOffset(access$100, i, treeDigestSize);
                    i += treeDigestSize;
                    this.root = XMSSUtil.extractBytesAtOffset(access$100, i, treeDigestSize);
                    i += treeDigestSize;
                    try {
                        this.bdsState = ((BDSStateMap) XMSSUtil.deserialize(XMSSUtil.extractBytesAtOffset(access$100, i, access$100.length - i), BDSStateMap.class)).withWOTSDigest(XMSSMTPrivateKeyParameters$Builder.access$200(xMSSMTPrivateKeyParameters$Builder).getTreeDigestOID());
                        return;
                    } catch (Throwable e) {
                        throw new IllegalArgumentException(e.getMessage(), e);
                    } catch (Throwable e2) {
                        throw new IllegalArgumentException(e2.getMessage(), e2);
                    }
                }
                throw new IllegalArgumentException("index out of bounds");
            } else {
                throw new NullPointerException("xmss == null");
            }
        }
        throw new NullPointerException("params == null");
    }

    public XMSSMTPrivateKeyParameters extractKeyShard(int i) {
        if (i >= 1) {
            XMSSMTPrivateKeyParameters build;
            synchronized (this) {
                long j = (long) i;
                if (j <= getUsagesRemaining()) {
                    build = new XMSSMTPrivateKeyParameters$Builder(this.params).withSecretKeySeed(this.secretKeySeed).withSecretKeyPRF(this.secretKeyPRF).withPublicSeed(this.publicSeed).withRoot(this.root).withIndex(getIndex()).withBDSState(new BDSStateMap(this.bdsState, (getIndex() + j) - 1)).build();
                    for (int i2 = 0; i2 != i; i2++) {
                        rollKey();
                    }
                } else {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
            }
            return build;
        }
        throw new IllegalArgumentException("cannot ask for a shard with 0 keys");
    }

    BDSStateMap getBDSState() {
        return this.bdsState;
    }

    public byte[] getEncoded() throws IOException {
        byte[] toByteArray;
        synchronized (this) {
            toByteArray = toByteArray();
        }
        return toByteArray;
    }

    public long getIndex() {
        return this.index;
    }

    public XMSSMTPrivateKeyParameters getNextKey() {
        XMSSMTPrivateKeyParameters extractKeyShard;
        synchronized (this) {
            extractKeyShard = extractKeyShard(1);
        }
        return extractKeyShard;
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

    public byte[] getSecretKeyPRF() {
        return XMSSUtil.cloneArray(this.secretKeyPRF);
    }

    public byte[] getSecretKeySeed() {
        return XMSSUtil.cloneArray(this.secretKeySeed);
    }

    public long getUsagesRemaining() {
        long maxIndex;
        synchronized (this) {
            maxIndex = (this.bdsState.getMaxIndex() - getIndex()) + 1;
        }
        return maxIndex;
    }

    XMSSMTPrivateKeyParameters rollKey() {
        synchronized (this) {
            if (getIndex() < this.bdsState.getMaxIndex()) {
                this.bdsState.updateState(this.params, this.index, this.publicSeed, this.secretKeySeed);
                this.index++;
            } else {
                this.index = this.bdsState.getMaxIndex() + 1;
                this.bdsState = new BDSStateMap(this.bdsState.getMaxIndex());
            }
            this.used = false;
        }
        return this;
    }

    public byte[] toByteArray() {
        byte[] concatenate;
        synchronized (this) {
            int treeDigestSize = this.params.getTreeDigestSize();
            int height = (this.params.getHeight() + 7) / 8;
            byte[] bArr = new byte[((((height + treeDigestSize) + treeDigestSize) + treeDigestSize) + treeDigestSize)];
            XMSSUtil.copyBytesAtOffset(bArr, XMSSUtil.toBytesBigEndian(this.index, height), 0);
            height += 0;
            XMSSUtil.copyBytesAtOffset(bArr, this.secretKeySeed, height);
            height += treeDigestSize;
            XMSSUtil.copyBytesAtOffset(bArr, this.secretKeyPRF, height);
            height += treeDigestSize;
            XMSSUtil.copyBytesAtOffset(bArr, this.publicSeed, height);
            XMSSUtil.copyBytesAtOffset(bArr, this.root, height + treeDigestSize);
            try {
                concatenate = Arrays.concatenate(bArr, XMSSUtil.serialize(this.bdsState));
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("error serializing bds state: ");
                stringBuilder.append(e.getMessage());
                throw new IllegalStateException(stringBuilder.toString(), e);
            }
        }
        return concatenate;
    }
}
