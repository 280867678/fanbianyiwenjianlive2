package com.liulishuo.okdownload.core.interceptor.connect;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.connection.DownloadConnection;
import com.liulishuo.okdownload.core.connection.DownloadConnection.Connected;
import com.liulishuo.okdownload.core.download.DownloadChain;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.interceptor.Interceptor.Connect;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.cli.HelpFormatter;
import org.fourthline.cling.model.types.BytesRange;

public class HeaderInterceptor implements Connect {
    private static final String TAG = "HeaderInterceptor";

    @NonNull
    public Connected interceptConnect(DownloadChain downloadChain) throws IOException {
        BreakpointInfo info = downloadChain.getInfo();
        DownloadConnection connectionOrCreate = downloadChain.getConnectionOrCreate();
        DownloadTask task = downloadChain.getTask();
        Map headerMapFields = task.getHeaderMapFields();
        if (headerMapFields != null) {
            Util.addUserRequestHeaderField(headerMapFields, connectionOrCreate);
        }
        if (headerMapFields == null || !headerMapFields.containsKey("User-Agent")) {
            Util.addDefaultUserAgent(connectionOrCreate);
        }
        int blockIndex = downloadChain.getBlockIndex();
        BlockInfo block = info.getBlock(blockIndex);
        if (block != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(BytesRange.PREFIX);
            stringBuilder.append(block.getRangeLeft());
            stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(block.getRangeRight());
            connectionOrCreate.addHeader("Range", stringBuilder3.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("AssembleHeaderRange (");
            stringBuilder.append(task.getId());
            stringBuilder.append(") block(");
            stringBuilder.append(blockIndex);
            stringBuilder.append(") downloadFrom(");
            stringBuilder.append(block.getRangeLeft());
            stringBuilder.append(") currentOffset(");
            stringBuilder.append(block.getCurrentOffset());
            stringBuilder.append(")");
            Util.d(TAG, stringBuilder.toString());
            Object etag = info.getEtag();
            if (!Util.isEmpty(etag)) {
                connectionOrCreate.addHeader("If-Match", etag);
            }
            if (downloadChain.getCache().isInterrupt()) {
                throw InterruptException.SIGNAL;
            }
            OkDownload.with().callbackDispatcher().dispatch().connectStart(task, blockIndex, connectionOrCreate.getRequestProperties());
            Connected processConnect = downloadChain.processConnect();
            if (downloadChain.getCache().isInterrupt()) {
                throw InterruptException.SIGNAL;
            }
            long parseContentLength;
            Map responseHeaderFields = processConnect.getResponseHeaderFields();
            if (responseHeaderFields == null) {
                responseHeaderFields = new HashMap();
            }
            OkDownload.with().callbackDispatcher().dispatch().connectEnd(task, blockIndex, processConnect.getResponseCode(), responseHeaderFields);
            OkDownload.with().downloadStrategy().resumeAvailableResponseCheck(processConnect, blockIndex, info).inspect();
            String responseHeaderField = processConnect.getResponseHeaderField("Content-Length");
            if (responseHeaderField != null) {
                if (responseHeaderField.length() != 0) {
                    parseContentLength = Util.parseContentLength(responseHeaderField);
                    downloadChain.setResponseContentLength(parseContentLength);
                    return processConnect;
                }
            }
            parseContentLength = Util.parseContentLengthFromContentRange(processConnect.getResponseHeaderField("Content-Range"));
            downloadChain.setResponseContentLength(parseContentLength);
            return processConnect;
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("No block-info found on ");
        stringBuilder4.append(blockIndex);
        throw new IOException(stringBuilder4.toString());
    }
}
