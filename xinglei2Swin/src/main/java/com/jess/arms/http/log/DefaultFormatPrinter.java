package com.jess.arms.http.log;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.utils.CharacterHandler;
import com.jess.arms.utils.LogUtils;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.Request;

public class DefaultFormatPrinter implements FormatPrinter {
    private static final String[] ARMS = new String[]{"-A-", "-R-", "-M-", "-S-"};
    private static final String BODY_TAG = "Body:";
    private static final String CENTER_LINE = "├ ";
    private static final String CORNER_BOTTOM = "└ ";
    private static final String CORNER_UP = "┌ ";
    private static final String DEFAULT_LINE = "│ ";
    private static final String DOUBLE_SEPARATOR;
    private static final String END_LINE = "   └───────────────────────────────────────────────────────────────────────────────────────";
    private static final String HEADERS_TAG = "Headers:";
    private static final String LINE_SEPARATOR = System.getProperty("line.separator");
    private static final String METHOD_TAG = "Method: @";
    private static final String N = "\n";
    private static final String[] OMITTED_REQUEST;
    private static final String[] OMITTED_RESPONSE;
    private static final String RECEIVED_TAG = "Received in: ";
    private static final String REQUEST_UP_LINE = "   ┌────── Request ────────────────────────────────────────────────────────────────────────";
    private static final String RESPONSE_UP_LINE = "   ┌────── Response ───────────────────────────────────────────────────────────────────────";
    private static final String STATUS_CODE_TAG = "Status Code: ";
    private static final String T = "\t";
    private static final String TAG = "ArmsHttpLog";
    private static final String URL_TAG = "URL: ";
    private static ThreadLocal<Integer> last = new DefaultFormatPrinter$1();

    private static String getTag(boolean z) {
        return z ? "ArmsHttpLog-Request" : "ArmsHttpLog-Response";
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(LINE_SEPARATOR);
        stringBuilder.append(LINE_SEPARATOR);
        DOUBLE_SEPARATOR = stringBuilder.toString();
        r1 = new String[2];
        r1[0] = LINE_SEPARATOR;
        r1[1] = "Omitted response body";
        OMITTED_RESPONSE = r1;
        OMITTED_REQUEST = new String[]{r2, "Omitted request body"};
    }

    private static boolean isEmpty(String str) {
        if (!(TextUtils.isEmpty(str) || "\n".equals(str) || T.equals(str))) {
            if (TextUtils.isEmpty(str.trim()) == null) {
                return null;
            }
        }
        return true;
    }

    public void printJsonRequest(@NonNull Request request, @NonNull String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(LINE_SEPARATOR);
        stringBuilder.append(BODY_TAG);
        stringBuilder.append(LINE_SEPARATOR);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        String tag = getTag(true);
        LogUtils.debugInfo(tag, REQUEST_UP_LINE);
        String[] strArr = new String[1];
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(URL_TAG);
        stringBuilder2.append(request.url());
        strArr[0] = stringBuilder2.toString();
        logLines(tag, strArr, false);
        logLines(tag, getRequest(request), true);
        logLines(tag, str.split(LINE_SEPARATOR), true);
        LogUtils.debugInfo(tag, END_LINE);
    }

    public void printFileRequest(@NonNull Request request) {
        String tag = getTag(true);
        LogUtils.debugInfo(tag, REQUEST_UP_LINE);
        String[] strArr = new String[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(URL_TAG);
        stringBuilder.append(request.url());
        strArr[0] = stringBuilder.toString();
        logLines(tag, strArr, false);
        logLines(tag, getRequest(request), true);
        logLines(tag, OMITTED_REQUEST, true);
        LogUtils.debugInfo(tag, END_LINE);
    }

    public void printJsonResponse(long j, boolean z, int i, @NonNull String str, @Nullable MediaType mediaType, @Nullable String str2, @NonNull List<String> list, @NonNull String str3, @NonNull String str4) {
        String jsonFormat = RequestInterceptor.isJson(mediaType) ? CharacterHandler.jsonFormat(str2) : RequestInterceptor.isXml(mediaType) ? CharacterHandler.xmlFormat(str2) : str2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(LINE_SEPARATOR);
        stringBuilder.append(BODY_TAG);
        stringBuilder.append(LINE_SEPARATOR);
        stringBuilder.append(jsonFormat);
        jsonFormat = stringBuilder.toString();
        String tag = getTag(false);
        String[] strArr = new String[2];
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(URL_TAG);
        stringBuilder2.append(str4);
        strArr[0] = stringBuilder2.toString();
        strArr[1] = "\n";
        LogUtils.debugInfo(tag, RESPONSE_UP_LINE);
        logLines(tag, strArr, true);
        logLines(tag, getResponse(str, j, i, z, list, str3), true);
        logLines(tag, jsonFormat.split(LINE_SEPARATOR), true);
        LogUtils.debugInfo(tag, END_LINE);
    }

    public void printFileResponse(long j, boolean z, int i, @NonNull String str, @NonNull List<String> list, @NonNull String str2, @NonNull String str3) {
        String tag = getTag(false);
        String[] strArr = new String[2];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(URL_TAG);
        stringBuilder.append(str3);
        strArr[0] = stringBuilder.toString();
        strArr[1] = "\n";
        LogUtils.debugInfo(tag, RESPONSE_UP_LINE);
        logLines(tag, strArr, true);
        logLines(tag, getResponse(str, j, i, z, list, str2), true);
        logLines(tag, OMITTED_RESPONSE, true);
        LogUtils.debugInfo(tag, END_LINE);
    }

    private static void logLines(String str, String[] strArr, boolean z) {
        for (String str2 : strArr) {
            int length = str2.length();
            int i = z ? 110 : length;
            int i2 = 0;
            while (i2 <= length / i) {
                int i3 = i2 * i;
                i2++;
                int i4 = i2 * i;
                if (i4 > str2.length()) {
                    i4 = str2.length();
                }
                String resolveTag = resolveTag(str);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(DEFAULT_LINE);
                stringBuilder.append(str2.substring(i3, i4));
                LogUtils.debugInfo(resolveTag, stringBuilder.toString());
            }
        }
    }

    private static String computeKey() {
        if (((Integer) last.get()).intValue() >= 4) {
            last.set(Integer.valueOf(0));
        }
        String str = ARMS[((Integer) last.get()).intValue()];
        ThreadLocal threadLocal = last;
        threadLocal.set(Integer.valueOf(((Integer) threadLocal.get()).intValue() + 1));
        return str;
    }

    private static String resolveTag(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(computeKey());
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    private static String[] getRequest(Request request) {
        String headers = request.headers().toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(METHOD_TAG);
        stringBuilder.append(request.method());
        stringBuilder.append(DOUBLE_SEPARATOR);
        if (isEmpty(headers) != null) {
            request = "";
        } else {
            request = new StringBuilder();
            request.append(HEADERS_TAG);
            request.append(LINE_SEPARATOR);
            request.append(dotHeaders(headers));
            request = request.toString();
        }
        stringBuilder.append(request);
        return stringBuilder.toString().split(LINE_SEPARATOR);
    }

    private static String[] getResponse(String str, long j, int i, boolean z, List<String> list, String str2) {
        list = slashSegments(list);
        StringBuilder stringBuilder = new StringBuilder();
        String str3 = " - ";
        String str4 = "";
        if (TextUtils.isEmpty(list)) {
            list = str4;
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(list);
            stringBuilder2.append(str3);
            list = stringBuilder2.toString();
        }
        stringBuilder.append(list);
        stringBuilder.append("is success : ");
        stringBuilder.append(z);
        stringBuilder.append(str3);
        stringBuilder.append(RECEIVED_TAG);
        stringBuilder.append(j);
        stringBuilder.append("ms");
        stringBuilder.append(DOUBLE_SEPARATOR);
        stringBuilder.append(STATUS_CODE_TAG);
        stringBuilder.append(i);
        stringBuilder.append(" / ");
        stringBuilder.append(str2);
        stringBuilder.append(DOUBLE_SEPARATOR);
        if (isEmpty(str) == null) {
            j = new StringBuilder();
            j.append(HEADERS_TAG);
            j.append(LINE_SEPARATOR);
            j.append(dotHeaders(str));
            str4 = j.toString();
        }
        stringBuilder.append(str4);
        return stringBuilder.toString().split(LINE_SEPARATOR);
    }

    private static String slashSegments(List<String> list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String str : list) {
            stringBuilder.append("/");
            stringBuilder.append(str);
        }
        return stringBuilder.toString();
    }

    private static String dotHeaders(String str) {
        str = str.split(LINE_SEPARATOR);
        StringBuilder stringBuilder = new StringBuilder();
        String str2 = "\n";
        int i = 0;
        if (str.length > 1) {
            while (i < str.length) {
                String str3 = i == 0 ? CORNER_UP : i == str.length - 1 ? CORNER_BOTTOM : CENTER_LINE;
                stringBuilder.append(str3);
                stringBuilder.append(str[i]);
                stringBuilder.append(str2);
                i++;
            }
        } else {
            int length = str.length;
            while (i < length) {
                String str4 = str[i];
                stringBuilder.append("─ ");
                stringBuilder.append(str4);
                stringBuilder.append(str2);
                i++;
            }
        }
        return stringBuilder.toString();
    }
}
