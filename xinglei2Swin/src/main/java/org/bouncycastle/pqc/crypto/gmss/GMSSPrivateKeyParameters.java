package org.bouncycastle.pqc.crypto.gmss;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Vector;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.pqc.crypto.gmss.util.WinternitzOTSignature;
import org.bouncycastle.util.Arrays;

public class GMSSPrivateKeyParameters extends GMSSKeyParameters {
    private int[] K;
    private byte[][][] currentAuthPaths;
    private Vector[][] currentRetain;
    private byte[][] currentRootSig;
    private byte[][] currentSeeds;
    private Vector[] currentStack;
    private Treehash[][] currentTreehash;
    private GMSSDigestProvider digestProvider;
    private GMSSParameters gmssPS;
    private GMSSRandom gmssRandom;
    private int[] heightOfTrees;
    private int[] index;
    private byte[][][] keep;
    private int mdLength;
    private Digest messDigestTrees;
    private int[] minTreehash;
    private byte[][][] nextAuthPaths;
    private GMSSLeaf[] nextNextLeaf;
    private GMSSRootCalc[] nextNextRoot;
    private byte[][] nextNextSeeds;
    private Vector[][] nextRetain;
    private byte[][] nextRoot;
    private GMSSRootSig[] nextRootSig;
    private Vector[] nextStack;
    private Treehash[][] nextTreehash;
    private int numLayer;
    private int[] numLeafs;
    private int[] otsIndex;
    private GMSSLeaf[] upperLeaf;
    private GMSSLeaf[] upperTreehashLeaf;
    private boolean used;

    private GMSSPrivateKeyParameters(GMSSPrivateKeyParameters gMSSPrivateKeyParameters) {
        super(true, gMSSPrivateKeyParameters.getParameters());
        this.used = false;
        this.index = Arrays.clone(gMSSPrivateKeyParameters.index);
        this.currentSeeds = Arrays.clone(gMSSPrivateKeyParameters.currentSeeds);
        this.nextNextSeeds = Arrays.clone(gMSSPrivateKeyParameters.nextNextSeeds);
        this.currentAuthPaths = Arrays.clone(gMSSPrivateKeyParameters.currentAuthPaths);
        this.nextAuthPaths = Arrays.clone(gMSSPrivateKeyParameters.nextAuthPaths);
        this.currentTreehash = gMSSPrivateKeyParameters.currentTreehash;
        this.nextTreehash = gMSSPrivateKeyParameters.nextTreehash;
        this.currentStack = gMSSPrivateKeyParameters.currentStack;
        this.nextStack = gMSSPrivateKeyParameters.nextStack;
        this.currentRetain = gMSSPrivateKeyParameters.currentRetain;
        this.nextRetain = gMSSPrivateKeyParameters.nextRetain;
        this.keep = Arrays.clone(gMSSPrivateKeyParameters.keep);
        this.nextNextLeaf = gMSSPrivateKeyParameters.nextNextLeaf;
        this.upperLeaf = gMSSPrivateKeyParameters.upperLeaf;
        this.upperTreehashLeaf = gMSSPrivateKeyParameters.upperTreehashLeaf;
        this.minTreehash = gMSSPrivateKeyParameters.minTreehash;
        this.gmssPS = gMSSPrivateKeyParameters.gmssPS;
        this.nextRoot = Arrays.clone(gMSSPrivateKeyParameters.nextRoot);
        this.nextNextRoot = gMSSPrivateKeyParameters.nextNextRoot;
        this.currentRootSig = gMSSPrivateKeyParameters.currentRootSig;
        this.nextRootSig = gMSSPrivateKeyParameters.nextRootSig;
        this.digestProvider = gMSSPrivateKeyParameters.digestProvider;
        this.heightOfTrees = gMSSPrivateKeyParameters.heightOfTrees;
        this.otsIndex = gMSSPrivateKeyParameters.otsIndex;
        this.K = gMSSPrivateKeyParameters.K;
        this.numLayer = gMSSPrivateKeyParameters.numLayer;
        this.messDigestTrees = gMSSPrivateKeyParameters.messDigestTrees;
        this.mdLength = gMSSPrivateKeyParameters.mdLength;
        this.gmssRandom = gMSSPrivateKeyParameters.gmssRandom;
        this.numLeafs = gMSSPrivateKeyParameters.numLeafs;
    }

    public GMSSPrivateKeyParameters(int[] iArr, byte[][] bArr, byte[][] bArr2, byte[][][] bArr3, byte[][][] bArr4, byte[][][] bArr5, Treehash[][] treehashArr, Treehash[][] treehashArr2, Vector[] vectorArr, Vector[] vectorArr2, Vector[][] vectorArr3, Vector[][] vectorArr4, GMSSLeaf[] gMSSLeafArr, GMSSLeaf[] gMSSLeafArr2, GMSSLeaf[] gMSSLeafArr3, int[] iArr2, byte[][] bArr6, GMSSRootCalc[] gMSSRootCalcArr, byte[][] bArr7, GMSSRootSig[] gMSSRootSigArr, GMSSParameters gMSSParameters, GMSSDigestProvider gMSSDigestProvider) {
        int i;
        int i2;
        int i3;
        int[] iArr3 = iArr;
        byte[][] bArr8 = bArr;
        byte[][][] bArr9 = bArr5;
        Vector[] vectorArr5 = vectorArr;
        Vector[] vectorArr6 = vectorArr2;
        GMSSLeaf[] gMSSLeafArr4 = gMSSLeafArr;
        GMSSLeaf[] gMSSLeafArr5 = gMSSLeafArr2;
        GMSSLeaf[] gMSSLeafArr6 = gMSSLeafArr3;
        int[] iArr4 = iArr2;
        byte[][] bArr10 = bArr6;
        GMSSRootCalc[] gMSSRootCalcArr2 = gMSSRootCalcArr;
        GMSSRootSig[] gMSSRootSigArr2 = gMSSRootSigArr;
        GMSSParameters gMSSParameters2 = gMSSParameters;
        super(true, gMSSParameters2);
        this.used = false;
        this.messDigestTrees = gMSSDigestProvider.get();
        this.mdLength = this.messDigestTrees.getDigestSize();
        this.gmssPS = gMSSParameters2;
        this.otsIndex = gMSSParameters.getWinternitzParameter();
        this.K = gMSSParameters.getK();
        this.heightOfTrees = gMSSParameters.getHeightOfTrees();
        this.numLayer = this.gmssPS.getNumOfLayers();
        if (iArr3 == null) {
            r0.index = new int[r0.numLayer];
            for (i = 0; i < r0.numLayer; i++) {
                r0.index[i] = 0;
            }
        } else {
            r0.index = iArr3;
        }
        r0.currentSeeds = bArr8;
        r0.nextNextSeeds = bArr2;
        r0.currentAuthPaths = Arrays.clone(bArr3);
        r0.nextAuthPaths = bArr4;
        if (bArr9 == null) {
            r0.keep = new byte[r0.numLayer][][];
            for (i = 0; i < r0.numLayer; i++) {
                r0.keep[i] = (byte[][]) Array.newInstance(byte.class, new int[]{(int) Math.floor((double) (r0.heightOfTrees[i] / 2)), r0.mdLength});
            }
        } else {
            r0.keep = bArr9;
        }
        if (vectorArr5 == null) {
            r0.currentStack = new Vector[r0.numLayer];
            for (i = 0; i < r0.numLayer; i++) {
                r0.currentStack[i] = new Vector();
            }
        } else {
            r0.currentStack = vectorArr5;
        }
        if (vectorArr6 == null) {
            i2 = 1;
            r0.nextStack = new Vector[(r0.numLayer - 1)];
            i = 0;
            while (i < r0.numLayer - i2) {
                r0.nextStack[i] = new Vector();
                i++;
                i2 = 1;
            }
        } else {
            r0.nextStack = vectorArr6;
        }
        r0.currentTreehash = treehashArr;
        r0.nextTreehash = treehashArr2;
        r0.currentRetain = vectorArr3;
        r0.nextRetain = vectorArr4;
        r0.nextRoot = bArr10;
        r0.digestProvider = gMSSDigestProvider;
        if (gMSSRootCalcArr2 == null) {
            i3 = 1;
            r0.nextNextRoot = new GMSSRootCalc[(r0.numLayer - 1)];
            i2 = 0;
            while (i2 < r0.numLayer - i3) {
                int i4 = i2 + 1;
                r0.nextNextRoot[i2] = new GMSSRootCalc(r0.heightOfTrees[i4], r0.K[i4], r0.digestProvider);
                i2 = i4;
                i3 = 1;
            }
        } else {
            r0.nextNextRoot = gMSSRootCalcArr2;
        }
        r0.currentRootSig = bArr7;
        r0.numLeafs = new int[r0.numLayer];
        for (i2 = 0; i2 < r0.numLayer; i2++) {
            r0.numLeafs[i2] = 1 << r0.heightOfTrees[i2];
        }
        r0.gmssRandom = new GMSSRandom(r0.messDigestTrees);
        i2 = r0.numLayer;
        if (i2 <= 1) {
            r0.nextNextLeaf = new GMSSLeaf[0];
        } else if (gMSSLeafArr4 == null) {
            r0.nextNextLeaf = new GMSSLeaf[(i2 - 2)];
            i2 = 0;
            while (i2 < r0.numLayer - 2) {
                i4 = i2 + 1;
                r0.nextNextLeaf[i2] = new GMSSLeaf(gMSSDigestProvider.get(), r0.otsIndex[i4], r0.numLeafs[i2 + 2], r0.nextNextSeeds[i2]);
                i2 = i4;
            }
        } else {
            r0.nextNextLeaf = gMSSLeafArr4;
        }
        if (gMSSLeafArr5 == null) {
            i3 = 1;
            r0.upperLeaf = new GMSSLeaf[(r0.numLayer - 1)];
            i2 = 0;
            while (i2 < r0.numLayer - i3) {
                i4 = i2 + 1;
                r0.upperLeaf[i2] = new GMSSLeaf(gMSSDigestProvider.get(), r0.otsIndex[i2], r0.numLeafs[i4], r0.currentSeeds[i2]);
                i2 = i4;
                i3 = 1;
            }
        } else {
            r0.upperLeaf = gMSSLeafArr5;
        }
        if (gMSSLeafArr6 == null) {
            i3 = 1;
            r0.upperTreehashLeaf = new GMSSLeaf[(r0.numLayer - 1)];
            i2 = 0;
            while (i2 < r0.numLayer - i3) {
                int i5 = i2 + 1;
                r0.upperTreehashLeaf[i2] = new GMSSLeaf(gMSSDigestProvider.get(), r0.otsIndex[i2], r0.numLeafs[i5]);
                i2 = i5;
                i3 = 1;
            }
        } else {
            r0.upperTreehashLeaf = gMSSLeafArr6;
        }
        if (iArr4 == null) {
            i3 = 1;
            r0.minTreehash = new int[(r0.numLayer - 1)];
            i2 = 0;
            while (i2 < r0.numLayer - i3) {
                r0.minTreehash[i2] = -1;
                i2++;
                i3 = 1;
            }
        } else {
            r0.minTreehash = iArr4;
        }
        i2 = r0.mdLength;
        Object obj = new byte[i2];
        byte[] bArr11 = new byte[i2];
        if (gMSSRootSigArr2 == null) {
            r0.nextRootSig = new GMSSRootSig[(r0.numLayer - 1)];
            i2 = 0;
            while (i2 < r0.numLayer - 1) {
                System.arraycopy(bArr8[i2], 0, obj, 0, r0.mdLength);
                r0.gmssRandom.nextSeed(obj);
                byte[] nextSeed = r0.gmssRandom.nextSeed(obj);
                int i6 = i2 + 1;
                r0.nextRootSig[i2] = new GMSSRootSig(gMSSDigestProvider.get(), r0.otsIndex[i2], r0.heightOfTrees[i6]);
                r0.nextRootSig[i2].initSign(nextSeed, bArr10[i2]);
                i2 = i6;
            }
            return;
        }
        r0.nextRootSig = gMSSRootSigArr2;
    }

    public GMSSPrivateKeyParameters(byte[][] bArr, byte[][] bArr2, byte[][][] bArr3, byte[][][] bArr4, Treehash[][] treehashArr, Treehash[][] treehashArr2, Vector[] vectorArr, Vector[] vectorArr2, Vector[][] vectorArr3, Vector[][] vectorArr4, byte[][] bArr5, byte[][] bArr6, GMSSParameters gMSSParameters, GMSSDigestProvider gMSSDigestProvider) {
        this(null, bArr, bArr2, bArr3, bArr4, null, treehashArr, treehashArr2, vectorArr, vectorArr2, vectorArr3, vectorArr4, null, null, null, null, bArr5, null, bArr6, null, gMSSParameters, gMSSDigestProvider);
    }

    private void computeAuthPaths(int i) {
        int i2 = this.index[i];
        int i3 = this.heightOfTrees[i];
        int i4 = this.K[i];
        int i5 = 0;
        while (true) {
            int i6 = i3 - i4;
            if (i5 >= i6) {
                break;
            }
            this.currentTreehash[i][i5].updateNextSeed(this.gmssRandom);
            i5++;
        }
        i4 = heightOfPhi(i2);
        byte[] bArr = new byte[this.mdLength];
        bArr = this.gmssRandom.nextSeed(this.currentSeeds[i]);
        int i7 = 1;
        int i8 = (i2 >>> (i4 + 1)) & 1;
        int i9 = this.mdLength;
        Object obj = new byte[i9];
        i3--;
        if (i4 < i3 && i8 == 0) {
            System.arraycopy(this.currentAuthPaths[i][i4], 0, obj, 0, i9);
        }
        i9 = this.mdLength;
        byte[] bArr2 = new byte[i9];
        Object leaf;
        if (i4 == 0) {
            Object publicKey;
            if (i == this.numLayer - 1) {
                publicKey = new WinternitzOTSignature(bArr, this.digestProvider.get(), this.otsIndex[i]).getPublicKey();
            } else {
                publicKey = new byte[i9];
                System.arraycopy(this.currentSeeds[i], 0, publicKey, 0, i9);
                this.gmssRandom.nextSeed(publicKey);
                leaf = this.upperLeaf[i].getLeaf();
                this.upperLeaf[i].initLeafCalc(publicKey);
                publicKey = leaf;
            }
            System.arraycopy(publicKey, 0, this.currentAuthPaths[i][0], 0, this.mdLength);
        } else {
            leaf = new byte[(i9 << 1)];
            int i10 = i4 - 1;
            System.arraycopy(this.currentAuthPaths[i][i10], 0, leaf, 0, i9);
            Object obj2 = this.keep[i][(int) Math.floor((double) (i10 / 2))];
            int i11 = this.mdLength;
            System.arraycopy(obj2, 0, leaf, i11, i11);
            this.messDigestTrees.update(leaf, 0, leaf.length);
            this.currentAuthPaths[i][i4] = new byte[this.messDigestTrees.getDigestSize()];
            this.messDigestTrees.doFinal(this.currentAuthPaths[i][i4], 0);
            i5 = 0;
            while (i5 < i4) {
                if (i5 < i6) {
                    if (this.currentTreehash[i][i5].wasFinished()) {
                        System.arraycopy(this.currentTreehash[i][i5].getFirstNode(), 0, this.currentAuthPaths[i][i5], 0, this.mdLength);
                        this.currentTreehash[i][i5].destroy();
                    } else {
                        PrintStream printStream = System.err;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Treehash (");
                        stringBuilder.append(i);
                        stringBuilder.append(",");
                        stringBuilder.append(i5);
                        stringBuilder.append(") not finished when needed in AuthPathComputation");
                        printStream.println(stringBuilder.toString());
                    }
                }
                if (i5 < i3 && i5 >= i6) {
                    i11 = i5 - i6;
                    if (this.currentRetain[i][i11].size() > 0) {
                        System.arraycopy(this.currentRetain[i][i11].lastElement(), 0, this.currentAuthPaths[i][i5], 0, this.mdLength);
                        Vector[][] vectorArr = this.currentRetain;
                        vectorArr[i][i11].removeElementAt(vectorArr[i][i11].size() - 1);
                    }
                }
                if (i5 < i6 && ((1 << i5) * 3) + i2 < this.numLeafs[i]) {
                    this.currentTreehash[i][i5].initialize();
                }
                i5++;
            }
        }
        if (i4 < i3 && i8 == 0) {
            System.arraycopy(obj, 0, this.keep[i][(int) Math.floor((double) (i4 / 2))], 0, this.mdLength);
        }
        if (i == this.numLayer - 1) {
            while (i7 <= i6 / 2) {
                i2 = getMinTreehashIndex(i);
                if (i2 >= 0) {
                    try {
                        Object obj3 = new byte[this.mdLength];
                        System.arraycopy(this.currentTreehash[i][i2].getSeedActive(), 0, obj3, 0, this.mdLength);
                        this.currentTreehash[i][i2].update(this.gmssRandom, new WinternitzOTSignature(this.gmssRandom.nextSeed(obj3), this.digestProvider.get(), this.otsIndex[i]).getPublicKey());
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
                i7++;
            }
            return;
        }
        this.minTreehash[i] = getMinTreehashIndex(i);
    }

    private int getMinTreehashIndex(int i) {
        int i2 = 0;
        int i3 = -1;
        while (i2 < this.heightOfTrees[i] - this.K[i]) {
            if (this.currentTreehash[i][i2].wasInitialized() && !this.currentTreehash[i][i2].wasFinished()) {
                if (i3 != -1) {
                    if (this.currentTreehash[i][i2].getLowestNodeHeight() >= this.currentTreehash[i][i3].getLowestNodeHeight()) {
                    }
                }
                i3 = i2;
            }
            i2++;
        }
        return i3;
    }

    private int heightOfPhi(int i) {
        if (i == 0) {
            return -1;
        }
        int i2 = 1;
        int i3 = 0;
        while (i % i2 == 0) {
            i2 *= 2;
            i3++;
        }
        return i3 - 1;
    }

    private void nextKey(int i) {
        if (i == this.numLayer - 1) {
            int[] iArr = this.index;
            iArr[i] = iArr[i] + 1;
        }
        if (this.index[i] != this.numLeafs[i]) {
            updateKey(i);
        } else if (this.numLayer != 1) {
            nextTree(i);
            this.index[i] = 0;
        }
    }

    private void nextTree(int i) {
        if (i > 0) {
            int[] iArr = this.index;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
            int i3 = i;
            Object obj = 1;
            do {
                i3--;
                if (this.index[i3] < this.numLeafs[i3]) {
                    obj = null;
                }
                if (obj == null) {
                    break;
                }
            } while (i3 > 0);
            if (obj == null) {
                GMSSLeaf[] gMSSLeafArr;
                Vector[] vectorArr;
                this.gmssRandom.nextSeed(this.currentSeeds[i]);
                this.nextRootSig[i2].updateSign();
                if (i > 1) {
                    gMSSLeafArr = this.nextNextLeaf;
                    int i4 = i2 - 1;
                    gMSSLeafArr[i4] = gMSSLeafArr[i4].nextLeaf();
                }
                gMSSLeafArr = this.upperLeaf;
                gMSSLeafArr[i2] = gMSSLeafArr[i2].nextLeaf();
                if (this.minTreehash[i2] >= 0) {
                    gMSSLeafArr = this.upperTreehashLeaf;
                    gMSSLeafArr[i2] = gMSSLeafArr[i2].nextLeaf();
                    try {
                        this.currentTreehash[i2][this.minTreehash[i2]].update(this.gmssRandom, this.upperTreehashLeaf[i2].getLeaf());
                        this.currentTreehash[i2][this.minTreehash[i2]].wasFinished();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
                updateNextNextAuthRoot(i);
                this.currentRootSig[i2] = this.nextRootSig[i2].getSig();
                for (i3 = 0; i3 < this.heightOfTrees[i] - this.K[i]; i3++) {
                    Treehash[] treehashArr = this.currentTreehash[i];
                    Treehash[][] treehashArr2 = this.nextTreehash;
                    treehashArr[i3] = treehashArr2[i2][i3];
                    treehashArr2[i2][i3] = this.nextNextRoot[i2].getTreehash()[i3];
                }
                for (i3 = 0; i3 < this.heightOfTrees[i]; i3++) {
                    System.arraycopy(this.nextAuthPaths[i2][i3], 0, this.currentAuthPaths[i][i3], 0, this.mdLength);
                    System.arraycopy(this.nextNextRoot[i2].getAuthPath()[i3], 0, this.nextAuthPaths[i2][i3], 0, this.mdLength);
                }
                for (i3 = 0; i3 < this.K[i] - 1; i3++) {
                    vectorArr = this.currentRetain[i];
                    Vector[][] vectorArr2 = this.nextRetain;
                    vectorArr[i3] = vectorArr2[i2][i3];
                    vectorArr2[i2][i3] = this.nextNextRoot[i2].getRetain()[i3];
                }
                Vector[] vectorArr3 = this.currentStack;
                vectorArr = this.nextStack;
                vectorArr3[i] = vectorArr[i2];
                vectorArr[i2] = this.nextNextRoot[i2].getStack();
                this.nextRoot[i2] = this.nextNextRoot[i2].getRoot();
                i = this.mdLength;
                byte[] bArr = new byte[i];
                Object obj2 = new byte[i];
                System.arraycopy(this.currentSeeds[i2], 0, obj2, 0, i);
                this.gmssRandom.nextSeed(obj2);
                this.gmssRandom.nextSeed(obj2);
                this.nextRootSig[i2].initSign(this.gmssRandom.nextSeed(obj2), this.nextRoot[i2]);
                nextKey(i2);
            }
        }
    }

    private void updateKey(int i) {
        computeAuthPaths(i);
        if (i > 0) {
            GMSSLeaf[] gMSSLeafArr;
            int i2;
            if (i > 1) {
                gMSSLeafArr = this.nextNextLeaf;
                i2 = (i - 1) - 1;
                gMSSLeafArr[i2] = gMSSLeafArr[i2].nextLeaf();
            }
            gMSSLeafArr = this.upperLeaf;
            i2 = i - 1;
            gMSSLeafArr[i2] = gMSSLeafArr[i2].nextLeaf();
            double numLeafs = (double) (getNumLeafs(i) * 2);
            double d = (double) (this.heightOfTrees[i2] - this.K[i2]);
            Double.isNaN(numLeafs);
            Double.isNaN(d);
            int floor = (int) Math.floor(numLeafs / d);
            int[] iArr = this.index;
            if (iArr[i] % floor == 1) {
                if (iArr[i] > 1 && this.minTreehash[i2] >= 0) {
                    try {
                        this.currentTreehash[i2][this.minTreehash[i2]].update(this.gmssRandom, this.upperTreehashLeaf[i2].getLeaf());
                        this.currentTreehash[i2][this.minTreehash[i2]].wasFinished();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
                this.minTreehash[i2] = getMinTreehashIndex(i2);
                iArr = this.minTreehash;
                if (iArr[i2] >= 0) {
                    this.upperTreehashLeaf[i2] = new GMSSLeaf(this.digestProvider.get(), this.otsIndex[i2], floor, this.currentTreehash[i2][iArr[i2]].getSeedActive());
                    gMSSLeafArr = this.upperTreehashLeaf;
                    gMSSLeafArr[i2] = gMSSLeafArr[i2].nextLeaf();
                }
            } else if (this.minTreehash[i2] >= 0) {
                gMSSLeafArr = this.upperTreehashLeaf;
                gMSSLeafArr[i2] = gMSSLeafArr[i2].nextLeaf();
            }
            this.nextRootSig[i2].updateSign();
            if (this.index[i] == 1) {
                this.nextNextRoot[i2].initialize(new Vector());
            }
            updateNextNextAuthRoot(i);
        }
    }

    private void updateNextNextAuthRoot(int i) {
        byte[] bArr = new byte[this.mdLength];
        int i2 = i - 1;
        bArr = this.gmssRandom.nextSeed(this.nextNextSeeds[i2]);
        if (i == this.numLayer - 1) {
            this.nextNextRoot[i2].update(this.nextNextSeeds[i2], new WinternitzOTSignature(bArr, this.digestProvider.get(), this.otsIndex[i]).getPublicKey());
            return;
        }
        this.nextNextRoot[i2].update(this.nextNextSeeds[i2], this.nextNextLeaf[i2].getLeaf());
        this.nextNextLeaf[i2].initLeafCalc(this.nextNextSeeds[i2]);
    }

    public byte[][][] getCurrentAuthPaths() {
        return Arrays.clone(this.currentAuthPaths);
    }

    public byte[][] getCurrentSeeds() {
        return Arrays.clone(this.currentSeeds);
    }

    public int getIndex(int i) {
        return this.index[i];
    }

    public int[] getIndex() {
        return this.index;
    }

    public GMSSDigestProvider getName() {
        return this.digestProvider;
    }

    public int getNumLeafs(int i) {
        return this.numLeafs[i];
    }

    public byte[] getSubtreeRootSig(int i) {
        return this.currentRootSig[i];
    }

    public boolean isUsed() {
        return this.used;
    }

    public void markUsed() {
        this.used = true;
    }

    public GMSSPrivateKeyParameters nextKey() {
        GMSSPrivateKeyParameters gMSSPrivateKeyParameters = new GMSSPrivateKeyParameters(this);
        gMSSPrivateKeyParameters.nextKey(this.gmssPS.getNumOfLayers() - 1);
        return gMSSPrivateKeyParameters;
    }
}
