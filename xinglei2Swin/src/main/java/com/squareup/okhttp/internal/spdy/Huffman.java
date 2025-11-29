package com.squareup.okhttp.internal.spdy;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.eclipse.jetty.http.HttpTokens;

class Huffman {
    private static final int[] CODES = new int[]{67108794, 67108795, 67108796, 67108797, 67108798, 67108799, 67108800, 67108801, 67108802, 67108803, 67108804, 67108805, 67108806, 67108807, 67108808, 67108809, 67108810, 67108811, 67108812, 67108813, 67108814, 67108815, 67108816, 67108817, 67108818, 67108819, 67108820, 67108821, 67108822, 67108823, 67108824, 67108825, 6, 8188, 496, 16380, 32764, 30, 100, 8189, 1018, 497, 1019, 1020, 101, 102, 31, 7, 0, 1, 2, 8, 32, 33, 34, 35, 36, 37, 38, ErrorCode.TPATCH_INSTALL_SUCCESS, 131068, 39, 32765, 1021, 32766, 103, ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, ErrorCode.TPATCH_FAIL, 104, ErrorCode.DECOUPLE_TPATCH_FAIL, 105, 106, 498, 240, 499, 500, 501, 107, 108, ErrorCode.TPATCH_BACKUP_NOT_VALID, ErrorCode.TPATCH_ENABLE_EXCEPTION, 502, 503, 109, 40, 243, 504, 505, 244, ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE, 507, 2044, 67108826, 2045, 16381, 110, 262142, 9, 111, 10, 41, 11, 112, 42, 43, 12, 245, 246, 44, 45, 46, 13, 47, ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB, 48, 49, 14, 113, 114, 115, 116, 117, 247, 131069, 4092, 131070, 4093, 67108827, 67108828, 67108829, 67108830, 67108831, 67108832, 67108833, 67108834, 67108835, 67108836, 67108837, 67108838, 67108839, 67108840, 67108841, 67108842, 67108843, 67108844, 67108845, 67108846, 67108847, 67108848, 67108849, 67108850, 67108851, 67108852, 67108853, 67108854, 67108855, 67108856, 67108857, 67108858, 67108859, 67108860, 67108861, 67108862, 67108863, 33554304, 33554305, 33554306, 33554307, 33554308, 33554309, 33554310, 33554311, 33554312, 33554313, 33554314, 33554315, 33554316, 33554317, 33554318, 33554319, 33554320, 33554321, 33554322, 33554323, 33554324, 33554325, 33554326, 33554327, 33554328, 33554329, 33554330, 33554331, 33554332, 33554333, 33554334, 33554335, 33554336, 33554337, 33554338, 33554339, 33554340, 33554341, 33554342, 33554343, 33554344, 33554345, 33554346, 33554347, 33554348, 33554349, 33554350, 33554351, 33554352, 33554353, 33554354, 33554355, 33554356, 33554357, 33554358, 33554359, 33554360, 33554361, 33554362, 33554363, 33554364, 33554365, 33554366, 33554367, 33554368, 33554369, 33554370, 33554371, 33554372, 33554373, 33554374, 33554375, 33554376, 33554377, 33554378, 33554379, 33554380, 33554381, 33554382, 33554383, 33554384, 33554385, 33554386, 33554387, 33554388, 33554389, 33554390, 33554391, 33554392, 33554393, 33554394, 33554395};
    private static final byte[] CODE_LENGTHS = new byte[]{(byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 5, HttpTokens.CARRIAGE_RETURN, (byte) 9, (byte) 14, (byte) 15, (byte) 6, (byte) 7, HttpTokens.CARRIAGE_RETURN, (byte) 10, (byte) 9, (byte) 10, (byte) 10, (byte) 7, (byte) 7, (byte) 6, (byte) 5, (byte) 4, (byte) 4, (byte) 4, (byte) 5, (byte) 6, (byte) 6, (byte) 6, (byte) 6, (byte) 6, (byte) 6, (byte) 6, (byte) 8, (byte) 17, (byte) 6, (byte) 15, (byte) 10, (byte) 15, (byte) 7, (byte) 8, (byte) 8, (byte) 7, (byte) 8, (byte) 7, (byte) 7, (byte) 9, (byte) 8, (byte) 9, (byte) 9, (byte) 9, (byte) 7, (byte) 7, (byte) 8, (byte) 8, (byte) 9, (byte) 9, (byte) 7, (byte) 6, (byte) 8, (byte) 9, (byte) 9, (byte) 8, (byte) 9, (byte) 9, (byte) 11, (byte) 26, (byte) 11, (byte) 14, (byte) 7, (byte) 18, (byte) 5, (byte) 7, (byte) 5, (byte) 6, (byte) 5, (byte) 7, (byte) 6, (byte) 6, (byte) 5, (byte) 8, (byte) 8, (byte) 6, (byte) 6, (byte) 6, (byte) 5, (byte) 6, (byte) 9, (byte) 6, (byte) 6, (byte) 5, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 7, (byte) 8, (byte) 17, (byte) 12, (byte) 17, (byte) 12, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 26, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25, (byte) 25};
    private static final Huffman INSTANCE = new Huffman();
    private final Node root = new Node();

    private static final class Node {
        private final Node[] children;
        private final int symbol;
        private final int terminalBits;

        Node() {
            this.children = new Node[256];
            this.symbol = 0;
            this.terminalBits = 0;
        }

        Node(int i, int i2) {
            this.children = null;
            this.symbol = i;
            i = i2 & 7;
            if (i == 0) {
                i = 8;
            }
            this.terminalBits = i;
        }
    }

    public static Huffman get() {
        return INSTANCE;
    }

    private Huffman() {
        buildTree();
    }

    void encode(byte[] bArr, OutputStream outputStream) throws IOException {
        long j = 0;
        int i = 0;
        for (byte b : bArr) {
            int i2 = b & 255;
            int i3 = CODES[i2];
            byte b2 = CODE_LENGTHS[i2];
            j = (j << b2) | ((long) i3);
            i += b2;
            while (i >= 8) {
                i -= 8;
                outputStream.write((int) (j >> i));
            }
        }
        if (i > 0) {
            outputStream.write((int) (((long) (255 >>> i)) | (j << (8 - i))));
        }
    }

    int encodedLength(byte[] bArr) {
        long j = 0;
        for (byte b : bArr) {
            j += (long) CODE_LENGTHS[b & 255];
        }
        return (int) ((j + 7) >> 3);
    }

    byte[] decode(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Node node = this.root;
        int i = 0;
        int i2 = 0;
        for (byte b : bArr) {
            i = (i << 8) | (b & 255);
            i2 += 8;
            while (i2 >= 8) {
                node = node.children[(i >>> (i2 - 8)) & 255];
                if (node.children == null) {
                    byteArrayOutputStream.write(node.symbol);
                    i2 -= node.terminalBits;
                    node = this.root;
                } else {
                    i2 -= 8;
                }
            }
        }
        while (i2 > 0) {
            bArr = node.children[(i << (8 - i2)) & 255];
            if (bArr.children != null) {
                break;
            } else if (bArr.terminalBits > i2) {
                break;
            } else {
                byteArrayOutputStream.write(bArr.symbol);
                i2 -= bArr.terminalBits;
                node = this.root;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void buildTree() {
        int i = 0;
        while (true) {
            byte[] bArr = CODE_LENGTHS;
            if (i < bArr.length) {
                addCode(i, CODES[i], bArr[i]);
                i++;
            } else {
                return;
            }
        }
    }

    private void addCode(int i, int i2, byte b) {
        int i3;
        Node node = new Node(i, b);
        i = this.root;
        while (b > (byte) 8) {
            b = (byte) (b - 8);
            i3 = (i2 >>> b) & 255;
            if (i.children != null) {
                if (i.children[i3] == null) {
                    i.children[i3] = new Node();
                }
                i = i.children[i3];
            } else {
                throw new IllegalStateException("invalid dictionary: prefix not unique");
            }
        }
        i3 = 8 - b;
        i2 = (i2 << i3) & 255;
        b = (byte) 1 << i3;
        for (i3 = i2; i3 < i2 + b; i3++) {
            i.children[i3] = node;
        }
    }
}
