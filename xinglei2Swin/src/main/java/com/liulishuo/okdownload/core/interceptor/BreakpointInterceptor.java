package com.liulishuo.okdownload.core.interceptor;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.connection.DownloadConnection.Connected;
import com.liulishuo.okdownload.core.download.DownloadChain;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.RetryException;
import com.liulishuo.okdownload.core.file.MultiPointOutputStream;
import com.liulishuo.okdownload.core.interceptor.Interceptor.Connect;
import com.liulishuo.okdownload.core.interceptor.Interceptor.Fetch;
import java.io.IOException;
import java.util.regex.Pattern;

public class BreakpointInterceptor implements Connect, Fetch {
    private static final Pattern CONTENT_RANGE_RIGHT_VALUE = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");
    private static final String TAG = "BreakpointInterceptor";

    @NonNull
    public Connected interceptConnect(DownloadChain downloadChain) throws IOException {
        String str = "Update store failed!";
        Connected processConnect = downloadChain.processConnect();
        BreakpointInfo info = downloadChain.getInfo();
        if (downloadChain.getCache().isInterrupt()) {
            throw InterruptException.SIGNAL;
        }
        if (info.getBlockCount() == 1 && !info.isChunked()) {
            long exactContentLengthRangeFrom0 = getExactContentLengthRangeFrom0(processConnect);
            long totalLength = info.getTotalLength();
            if (exactContentLengthRangeFrom0 > 0 && exactContentLengthRangeFrom0 != totalLength) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SingleBlock special check: the response instance-length[");
                stringBuilder.append(exactContentLengthRangeFrom0);
                stringBuilder.append("] isn't equal to the instance length from trial-connection[");
                stringBuilder.append(totalLength);
                stringBuilder.append("]");
                String stringBuilder2 = stringBuilder.toString();
                String str2 = TAG;
                Util.d(str2, stringBuilder2);
                int i = 0;
                if (info.getBlock(0).getRangeLeft() != 0) {
                    i = 1;
                }
                BlockInfo blockInfo = new BlockInfo(0, exactContentLengthRangeFrom0);
                info.resetBlockInfos();
                info.addBlock(blockInfo);
                if (i == 0) {
                    OkDownload.with().callbackDispatcher().dispatch().downloadFromBeginning(downloadChain.getTask(), info, ResumeFailedCause.CONTENT_LENGTH_CHANGED);
                } else {
                    downloadChain = "Discard breakpoint because of on this special case, we have to download from beginning";
                    Util.w(str2, downloadChain);
                    throw new RetryException(downloadChain);
                }
            }
        }
        try {
            if (downloadChain.getDownloadStore().update(info) != null) {
                return processConnect;
            }
            throw new IOException(str);
        } catch (DownloadChain downloadChain2) {
            throw new IOException(str, downloadChain2);
        }
    }

    public long interceptFetch(DownloadChain downloadChain) throws IOException {
        long responseContentLength = downloadChain.getResponseContentLength();
        int blockIndex = downloadChain.getBlockIndex();
        Object obj = responseContentLength != -1 ? 1 : null;
        long j = 0;
        MultiPointOutputStream outputStream = downloadChain.getOutputStream();
        while (true) {
            try {
                long loopFetch = downloadChain.loopFetch();
                if (loopFetch == -1) {
                    break;
                }
                j += loopFetch;
            } finally {
                downloadChain.flushNoCallbackIncreaseBytes();
                if (downloadChain.getCache().isUserCanceled() == null) {
                    outputStream.done(blockIndex);
                }
            }
        }
        if (obj != null) {
            outputStream.inspectComplete(blockIndex);
            if (j != responseContentLength) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Fetch-length isn't equal to the response content-length, ");
                stringBuilder.append(j);
                stringBuilder.append("!= ");
                stringBuilder.append(responseContentLength);
                throw new IOException(stringBuilder.toString());
            }
        }
        return j;
    }

    @IntRange(from = -1)
    long getExactContentLengthRangeFrom0(@NonNull Connected connected) {
        long rangeRightFromContentRange;
        Object responseHeaderField = connected.getResponseHeaderField("Content-Range");
        if (!Util.isEmpty(responseHeaderField)) {
            rangeRightFromContentRange = getRangeRightFromContentRange(responseHeaderField);
            if (rangeRightFromContentRange > 0) {
                rangeRightFromContentRange++;
                if (rangeRightFromContentRange < 0) {
                    return rangeRightFromContentRange;
                }
                connected = connected.getResponseHeaderField("Content-Length");
                return Util.isEmpty(connected) ? Long.parseLong(connected) : rangeRightFromContentRange;
            }
        }
        rangeRightFromContentRange = -1;
        if (rangeRightFromContentRange < 0) {
            return rangeRightFromContentRange;
        }
        connected = connected.getResponseHeaderField("Content-Length");
        if (Util.isEmpty(connected)) {
        }
    }

    @IntRange(from = -1)
    static long getRangeRightFromContentRange(@NonNull String str) {
        str = CONTENT_RANGE_RIGHT_VALUE.matcher(str);
        return str.find() ? Long.parseLong(str.group(1)) : -1;
    }
}
