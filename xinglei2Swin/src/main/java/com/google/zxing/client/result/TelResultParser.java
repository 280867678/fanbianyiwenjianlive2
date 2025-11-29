package com.google.zxing.client.result;

import com.google.zxing.Result;
import com.tencent.smtt.sdk.WebView;

public final class TelResultParser extends ResultParser {
    public TelParsedResult parse(Result result) {
        result = ResultParser.getMassagedText(result);
        String str = WebView.SCHEME_TEL;
        String str2 = "TEL:";
        if (!result.startsWith(str) && !result.startsWith(str2)) {
            return null;
        }
        if (result.startsWith(str2)) {
            StringBuilder stringBuilder = new StringBuilder(str);
            stringBuilder.append(result.substring(4));
            str = stringBuilder.toString();
        } else {
            str = result;
        }
        int indexOf = result.indexOf(63, 4);
        return new TelParsedResult(indexOf < 0 ? result.substring(4) : result.substring(4, indexOf), str, null);
    }
}
