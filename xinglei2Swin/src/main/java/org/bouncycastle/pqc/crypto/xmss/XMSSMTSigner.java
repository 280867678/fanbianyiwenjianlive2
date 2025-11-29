package org.bouncycastle.pqc.crypto.xmss;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.StateAwareMessageSigner;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSignature.Builder;
import org.bouncycastle.util.Arrays;

public class XMSSMTSigner implements StateAwareMessageSigner {
    private boolean hasGenerated;
    private boolean initSign;
    private XMSSMTParameters params;
    private XMSSMTPrivateKeyParameters privateKey;
    private XMSSMTPublicKeyParameters publicKey;
    private WOTSPlus wotsPlus;
    private XMSSParameters xmssParams;

    private WOTSPlusSignature wotsSign(byte[] bArr, OTSHashAddress oTSHashAddress) {
        if (bArr.length != this.params.getTreeDigestSize()) {
            throw new IllegalArgumentException("size of messageDigest needs to be equal to size of digest");
        } else if (oTSHashAddress != null) {
            WOTSPlus wOTSPlus = this.wotsPlus;
            wOTSPlus.importKeys(wOTSPlus.getWOTSPlusSecretKey(this.privateKey.getSecretKeySeed(), oTSHashAddress), this.privateKey.getPublicSeed());
            return this.wotsPlus.sign(bArr, oTSHashAddress);
        } else {
            throw new NullPointerException("otsHashAddress == null");
        }
    }

    public byte[] generateSignature(byte[] bArr) {
        XMSSMTSigner xMSSMTSigner = this;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            throw new NullPointerException("message == null");
        } else if (xMSSMTSigner.initSign) {
            XMSSMTPrivateKeyParameters xMSSMTPrivateKeyParameters = xMSSMTSigner.privateKey;
            if (xMSSMTPrivateKeyParameters != null) {
                synchronized (xMSSMTPrivateKeyParameters) {
                    if (xMSSMTSigner.privateKey.getUsagesRemaining() <= 0) {
                        throw new IllegalStateException("no usages of private key remaining");
                    } else if (xMSSMTSigner.privateKey.getBDSState().isEmpty()) {
                        throw new IllegalStateException("not initialized");
                    } else {
                        try {
                            BDSStateMap bDSState = xMSSMTSigner.privateKey.getBDSState();
                            long index = xMSSMTSigner.privateKey.getIndex();
                            xMSSMTSigner.params.getHeight();
                            int height = xMSSMTSigner.xmssParams.getHeight();
                            if (xMSSMTSigner.privateKey.getUsagesRemaining() > 0) {
                                byte[] PRF = xMSSMTSigner.wotsPlus.getKhf().PRF(xMSSMTSigner.privateKey.getSecretKeyPRF(), XMSSUtil.toBytesBigEndian(index, 32));
                                bArr2 = xMSSMTSigner.wotsPlus.getKhf().HMsg(Arrays.concatenate(PRF, xMSSMTSigner.privateKey.getRoot(), XMSSUtil.toBytesBigEndian(index, xMSSMTSigner.params.getTreeDigestSize())), bArr2);
                                xMSSMTSigner.hasGenerated = true;
                                XMSSMTSignature build = new Builder(xMSSMTSigner.params).withIndex(index).withRandom(PRF).build();
                                long treeIndex = XMSSUtil.getTreeIndex(index, height);
                                int leafIndex = XMSSUtil.getLeafIndex(index, height);
                                xMSSMTSigner.wotsPlus.importKeys(new byte[xMSSMTSigner.params.getTreeDigestSize()], xMSSMTSigner.privateKey.getPublicSeed());
                                OTSHashAddress oTSHashAddress = (OTSHashAddress) ((OTSHashAddress.Builder) new OTSHashAddress.Builder().withTreeAddress(treeIndex)).withOTSAddress(leafIndex).build();
                                if (bDSState.get(0) == null || leafIndex == 0) {
                                    bDSState.put(0, new BDS(xMSSMTSigner.xmssParams, xMSSMTSigner.privateKey.getPublicSeed(), xMSSMTSigner.privateKey.getSecretKeySeed(), oTSHashAddress));
                                }
                                build.getReducedSignatures().add(new XMSSReducedSignature.Builder(xMSSMTSigner.xmssParams).withWOTSPlusSignature(wotsSign(bArr2, oTSHashAddress)).withAuthPath(bDSState.get(0).getAuthenticationPath()).build());
                                int i = 1;
                                while (i < xMSSMTSigner.params.getLayers()) {
                                    XMSSNode root = bDSState.get(i - 1).getRoot();
                                    leafIndex = XMSSUtil.getLeafIndex(treeIndex, height);
                                    treeIndex = XMSSUtil.getTreeIndex(treeIndex, height);
                                    OTSHashAddress oTSHashAddress2 = (OTSHashAddress) ((OTSHashAddress.Builder) ((OTSHashAddress.Builder) new OTSHashAddress.Builder().withLayerAddress(i)).withTreeAddress(treeIndex)).withOTSAddress(leafIndex).build();
                                    WOTSPlusSignature wotsSign = wotsSign(root.getValue(), oTSHashAddress2);
                                    if (bDSState.get(i) == null || XMSSUtil.isNewBDSInitNeeded(index, height, i)) {
                                        bDSState.put(i, new BDS(xMSSMTSigner.xmssParams, xMSSMTSigner.privateKey.getPublicSeed(), xMSSMTSigner.privateKey.getSecretKeySeed(), oTSHashAddress2));
                                    }
                                    build.getReducedSignatures().add(new XMSSReducedSignature.Builder(xMSSMTSigner.xmssParams).withWOTSPlusSignature(wotsSign).withAuthPath(bDSState.get(i).getAuthenticationPath()).build());
                                    i++;
                                }
                                bArr2 = build.toByteArray();
                            } else {
                                throw new IllegalStateException("index out of bounds");
                            }
                        } finally {
                            xMSSMTSigner.privateKey.rollKey();
                        }
                    }
                }
                return bArr2;
            }
            throw new IllegalStateException("signing key no longer usable");
        } else {
            throw new IllegalStateException("signer not initialized for signature generation");
        }
    }

    public AsymmetricKeyParameter getUpdatedPrivateKey() {
        if (this.hasGenerated) {
            AsymmetricKeyParameter asymmetricKeyParameter = this.privateKey;
            this.privateKey = null;
            return asymmetricKeyParameter;
        }
        asymmetricKeyParameter = this.privateKey;
        if (asymmetricKeyParameter != null) {
            this.privateKey = asymmetricKeyParameter.getNextKey();
        }
        return asymmetricKeyParameter;
    }

    public long getUsagesRemaining() {
        return this.privateKey.getUsagesRemaining();
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        XMSSMTParameters parameters;
        if (z) {
            this.initSign = true;
            this.hasGenerated = false;
            this.privateKey = (XMSSMTPrivateKeyParameters) cipherParameters;
            parameters = this.privateKey.getParameters();
        } else {
            this.initSign = false;
            this.publicKey = (XMSSMTPublicKeyParameters) cipherParameters;
            parameters = this.publicKey.getParameters();
        }
        this.params = parameters;
        this.xmssParams = this.params.getXMSSParameters();
        this.wotsPlus = this.params.getWOTSPlus();
    }

    public boolean verifySignature(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("message == null");
        } else if (bArr2 == null) {
            throw new NullPointerException("signature == null");
        } else if (this.publicKey != null) {
            XMSSMTSignature build = new Builder(this.params).withSignature(bArr2).build();
            byte[] HMsg = this.wotsPlus.getKhf().HMsg(Arrays.concatenate(build.getRandom(), this.publicKey.getRoot(), XMSSUtil.toBytesBigEndian(build.getIndex(), this.params.getTreeDigestSize())), bArr);
            long index = build.getIndex();
            int height = this.xmssParams.getHeight();
            long treeIndex = XMSSUtil.getTreeIndex(index, height);
            int leafIndex = XMSSUtil.getLeafIndex(index, height);
            this.wotsPlus.importKeys(new byte[this.params.getTreeDigestSize()], this.publicKey.getPublicSeed());
            XMSSReducedSignature xMSSReducedSignature = (XMSSReducedSignature) build.getReducedSignatures().get(0);
            XMSSNode rootNodeFromSignature = XMSSVerifierUtil.getRootNodeFromSignature(this.wotsPlus, height, HMsg, xMSSReducedSignature, (OTSHashAddress) ((OTSHashAddress.Builder) new OTSHashAddress.Builder().withTreeAddress(treeIndex)).withOTSAddress(leafIndex).build(), leafIndex);
            int i = 1;
            while (i < this.params.getLayers()) {
                XMSSReducedSignature xMSSReducedSignature2 = (XMSSReducedSignature) build.getReducedSignatures().get(i);
                int leafIndex2 = XMSSUtil.getLeafIndex(treeIndex, height);
                long treeIndex2 = XMSSUtil.getTreeIndex(treeIndex, height);
                int i2 = height;
                rootNodeFromSignature = XMSSVerifierUtil.getRootNodeFromSignature(this.wotsPlus, i2, rootNodeFromSignature.getValue(), xMSSReducedSignature2, (OTSHashAddress) ((OTSHashAddress.Builder) ((OTSHashAddress.Builder) new OTSHashAddress.Builder().withLayerAddress(i)).withTreeAddress(treeIndex2)).withOTSAddress(leafIndex2).build(), leafIndex2);
                i++;
                treeIndex = treeIndex2;
            }
            return Arrays.constantTimeAreEqual(rootNodeFromSignature.getValue(), this.publicKey.getRoot());
        } else {
            throw new NullPointerException("publicKey == null");
        }
    }
}
