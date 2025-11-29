package com.github.promeg.pinyinhelper;

import com.zzz.ipfssdk.callback.exception.CodeState;
import p114io.agora.rtc.internal.RtcEngineEvent;

public final class Pinyin {
    public static String toPinyin(char c) {
        if (!isChinese(c)) {
            return String.valueOf(c);
        }
        if (c == 12295) {
            return "LING";
        }
        return PinyinData.PINYIN_TABLE[getPinyinCode(c)];
    }

    public static boolean isChinese(char c) {
        return (19968 <= c && c <= 40869 && getPinyinCode(c) > 0) || 12295 == c;
    }

    private static int getPinyinCode(char c) {
        int i = c - 19968;
        if (i >= 0 && i < 7000) {
            return decodeIndex(PinyinCode1.PINYIN_CODE_PADDING, PinyinCode1.PINYIN_CODE, i);
        }
        if (7000 > i || i >= 14000) {
            return decodeIndex(PinyinCode3.PINYIN_CODE_PADDING, PinyinCode3.PINYIN_CODE, i - RtcEngineEvent.EvtType.EVT_RECAP_INDICATION);
        }
        return decodeIndex(PinyinCode2.PINYIN_CODE_PADDING, PinyinCode2.PINYIN_CODE, i - CodeState.CODES.CODE_URL_NOT_EXSITS);
    }

    private static short decodeIndex(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & 255);
        return (bArr[i / 8] & PinyinData.BIT_MASKS[i2]) != 0 ? (short) (s | 256) : s;
    }
}
