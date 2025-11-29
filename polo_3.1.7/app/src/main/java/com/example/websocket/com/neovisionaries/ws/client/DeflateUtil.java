package com.example.websocket.com.neovisionaries.ws.client;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.InputDeviceCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;

/* loaded from: classes.dex */
public class DeflateUtil {
    public static int[] INDICES_FROM_CODE_LENGTH_ORDER = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    public static int codeLengthOrderToIndex(int i2) {
        return INDICES_FROM_CODE_LENGTH_ORDER[i2];
    }

    public static void readCodeLengths(ByteArray byteArray, int[] iArr, int[] iArr2, Huffman huffman) throws FormatException {
        int i2;
        int i3;
        int i4 = 0;
        while (i4 < iArr2.length) {
            int readSym = huffman.readSym(byteArray, iArr);
            if (readSym < 0 || readSym > 15) {
                switch (readSym) {
                    case 16:
                        i3 = iArr2[i4 - 1];
                        i2 = byteArray.readBits(iArr, 2) + 3;
                        break;
                    case 17:
                        i2 = byteArray.readBits(iArr, 3) + 3;
                        i3 = 0;
                        break;
                    case 18:
                        i2 = byteArray.readBits(iArr, 7) + 11;
                        i3 = 0;
                        break;
                    default:
                        throw new FormatException(String.format("[%s] Bad code length '%d' at the bit index '%d'.", DeflateUtil.class.getSimpleName(), Integer.valueOf(readSym), iArr));
                }
                for (int i5 = 0; i5 < i2; i5++) {
                    iArr2[i4 + i5] = i3;
                }
                i4 += i2 - 1;
            } else {
                iArr2[i4] = readSym;
            }
            i4++;
        }
    }

    public static int readDistance(ByteArray byteArray, int[] iArr, Huffman huffman) throws FormatException {
        int readSym = huffman.readSym(byteArray, iArr);
        int i2 = 12;
        int i3 = 13;
        switch (readSym) {
            case 0:
            case 1:
            case 2:
            case 3:
                return readSym + 1;
            case 4:
                i2 = 1;
                i3 = 5;
                break;
            case 5:
                i2 = 1;
                i3 = 7;
                break;
            case 6:
                i2 = 2;
                i3 = 9;
                break;
            case 7:
                i2 = 2;
                break;
            case 8:
                i3 = 17;
                i2 = 3;
                break;
            case 9:
                i3 = 25;
                i2 = 3;
                break;
            case 10:
                i3 = 33;
                i2 = 4;
                break;
            case 11:
                i3 = 49;
                i2 = 4;
                break;
            case 12:
                i3 = 65;
                i2 = 5;
                break;
            case 13:
                i3 = 97;
                i2 = 5;
                break;
            case 14:
                i3 = Constants.ERR_WATERMARK_READ;
                i2 = 6;
                break;
            case 15:
                i3 = Opcodes.INSTANCEOF;
                i2 = 6;
                break;
            case 16:
                i3 = InputDeviceCompat.SOURCE_KEYBOARD;
                i2 = 7;
                break;
            case 17:
                i3 = 385;
                i2 = 7;
                break;
            case 18:
                i3 = InputDeviceCompat.SOURCE_DPAD;
                i2 = 8;
                break;
            case 19:
                i3 = 769;
                i2 = 8;
                break;
            case 20:
                i3 = 1025;
                i2 = 9;
                break;
            case 21:
                i3 = 1537;
                i2 = 9;
                break;
            case 22:
                i3 = 2049;
                i2 = 10;
                break;
            case 23:
                i3 = 3073;
                i2 = 10;
                break;
            case 24:
                i3 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
                i2 = 11;
                break;
            case 25:
                i3 = 6145;
                i2 = 11;
                break;
            case 26:
                i3 = 8193;
                break;
            case 27:
                i3 = 12289;
                break;
            case 28:
                i2 = 13;
                i3 = 16385;
                break;
            case 29:
                i2 = 13;
                i3 = 24577;
                break;
            default:
                throw new FormatException(String.format("[%s] Bad distance code '%d' at the bit index '%d'.", DeflateUtil.class.getSimpleName(), Integer.valueOf(readSym), Integer.valueOf(iArr[0])));
        }
        return i3 + byteArray.readBits(iArr, i2);
    }

    public static void readDynamicTables(ByteArray byteArray, int[] iArr, Huffman[] huffmanArr) throws FormatException {
        int readBits = byteArray.readBits(iArr, 5) + InputDeviceCompat.SOURCE_KEYBOARD;
        int readBits2 = byteArray.readBits(iArr, 5) + 1;
        int readBits3 = byteArray.readBits(iArr, 4) + 4;
        int[] iArr2 = new int[19];
        for (int i2 = 0; i2 < readBits3; i2++) {
            iArr2[codeLengthOrderToIndex(i2)] = (byte) byteArray.readBits(iArr, 3);
        }
        Huffman huffman = new Huffman(iArr2);
        int[] iArr3 = new int[readBits];
        readCodeLengths(byteArray, iArr, iArr3, huffman);
        Huffman huffman2 = new Huffman(iArr3);
        int[] iArr4 = new int[readBits2];
        readCodeLengths(byteArray, iArr, iArr4, huffman);
        Huffman huffman3 = new Huffman(iArr4);
        huffmanArr[0] = huffman2;
        huffmanArr[1] = huffman3;
    }

    public static int readLength(ByteArray byteArray, int[] iArr, int i2) throws FormatException {
        int i3;
        int i4 = 5;
        switch (i2) {
            case InputDeviceCompat.SOURCE_KEYBOARD /* 257 */:
            case 258:
            case 259:
            case 260:
            case 261:
            case 262:
            case 263:
            case 264:
                return i2 - 254;
            case 265:
                i3 = 11;
                i4 = 1;
                break;
            case 266:
                i3 = 13;
                i4 = 1;
                break;
            case 267:
                i3 = 15;
                i4 = 1;
                break;
            case 268:
                i3 = 17;
                i4 = 1;
                break;
            case 269:
                i3 = 19;
                i4 = 2;
                break;
            case 270:
                i3 = 23;
                i4 = 2;
                break;
            case 271:
                i3 = 27;
                i4 = 2;
                break;
            case 272:
                i3 = 31;
                i4 = 2;
                break;
            case 273:
                i3 = 35;
                i4 = 3;
                break;
            case 274:
                i3 = 43;
                i4 = 3;
                break;
            case 275:
                i3 = 51;
                i4 = 3;
                break;
            case 276:
                i3 = 59;
                i4 = 3;
                break;
            case 277:
                i3 = 67;
                i4 = 4;
                break;
            case 278:
                i3 = 83;
                i4 = 4;
                break;
            case ConstantUtils.PK_TYPE_PK_PREPARE /* 279 */:
                i3 = 99;
                i4 = 4;
                break;
            case ConstantUtils.PK_TYPE_PK_PROCESSING /* 280 */:
                i3 = 115;
                i4 = 4;
                break;
            case ConstantUtils.PK_TYPE_PK_ENDING /* 281 */:
                i3 = 131;
                break;
            case 282:
                i3 = 163;
                break;
            case 283:
                i3 = 195;
                break;
            case 284:
                i3 = TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL;
                break;
            case 285:
                return 258;
            default:
                throw new FormatException(String.format("[%s] Bad literal/length code '%d' at the bit index '%d'.", DeflateUtil.class.getSimpleName(), Integer.valueOf(i2), Integer.valueOf(iArr[0])));
        }
        return i3 + byteArray.readBits(iArr, i4);
    }
}
