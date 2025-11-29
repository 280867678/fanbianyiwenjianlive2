package com.google.zxing.datamatrix.encoder;

import androidx.core.view.InputDeviceCompat;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;

final class Base256Encoder implements Encoder {
    public int getEncodingMode() {
        return 5;
    }

    Base256Encoder() {
    }

    public void encode(EncoderContext encoderContext) {
        int lookAheadTest;
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        stringBuilder.append('\u0000');
        while (encoderContext.hasMoreCharacters()) {
            stringBuilder.append(encoderContext.getCurrentChar());
            encoderContext.pos++;
            lookAheadTest = HighLevelEncoder.lookAheadTest(encoderContext.getMessage(), encoderContext.pos, getEncodingMode());
            if (lookAheadTest != getEncodingMode()) {
                encoderContext.signalEncoderChange(lookAheadTest);
                break;
            }
        }
        lookAheadTest = stringBuilder.length() - 1;
        int codewordCount = (encoderContext.getCodewordCount() + lookAheadTest) + 1;
        encoderContext.updateSymbolInfo(codewordCount);
        Object obj = encoderContext.getSymbolInfo().getDataCapacity() - codewordCount > 0 ? 1 : null;
        if (encoderContext.hasMoreCharacters() || obj != null) {
            if (lookAheadTest <= 249) {
                stringBuilder.setCharAt(0, (char) lookAheadTest);
            } else if (lookAheadTest <= 1555) {
                stringBuilder.setCharAt(0, (char) ((lookAheadTest / 250) + 249));
                stringBuilder.insert(1, (char) (lookAheadTest % 250));
            } else {
                stringBuilder = new StringBuilder("Message length not in valid ranges: ");
                stringBuilder.append(lookAheadTest);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        lookAheadTest = stringBuilder.length();
        while (i < lookAheadTest) {
            encoderContext.writeCodeword(randomize255State(stringBuilder.charAt(i), encoderContext.getCodewordCount() + 1));
            i++;
        }
    }

    private static char randomize255State(char c, int i) {
        c += ((i * ErrorCode.NEEDDOWNLOAD_10) % 255) + 1;
        return c <= 'ÿ' ? (char) c : (char) (c + InputDeviceCompat.SOURCE_ANY);
    }
}
