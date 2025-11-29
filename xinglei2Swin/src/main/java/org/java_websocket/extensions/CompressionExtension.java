package org.java_websocket.extensions;

import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.framing.ControlFrame;
import org.java_websocket.framing.DataFrame;
import org.java_websocket.framing.Framedata;

public abstract class CompressionExtension extends DefaultExtension {
    public void isFrameValid(Framedata framedata) throws InvalidDataException {
        String str = " RSV3: ";
        String str2 = " RSV2: ";
        String str3 = "bad rsv RSV1: ";
        if (framedata instanceof DataFrame) {
            if (framedata.isRSV2() || framedata.isRSV3()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(framedata.isRSV1());
                stringBuilder.append(str2);
                stringBuilder.append(framedata.isRSV2());
                stringBuilder.append(str);
                stringBuilder.append(framedata.isRSV3());
                throw new InvalidFrameException(stringBuilder.toString());
            }
        }
        if (!(framedata instanceof ControlFrame)) {
            return;
        }
        if (framedata.isRSV1() || framedata.isRSV2() || framedata.isRSV3()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(framedata.isRSV1());
            stringBuilder.append(str2);
            stringBuilder.append(framedata.isRSV2());
            stringBuilder.append(str);
            stringBuilder.append(framedata.isRSV3());
            throw new InvalidFrameException(stringBuilder.toString());
        }
    }
}
