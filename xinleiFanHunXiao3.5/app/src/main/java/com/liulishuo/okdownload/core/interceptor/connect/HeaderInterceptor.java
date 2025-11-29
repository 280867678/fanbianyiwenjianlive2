package com.liulishuo.okdownload.core.interceptor.connect;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.connection.DownloadConnection;
import com.liulishuo.okdownload.core.download.DownloadChain;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.interceptor.Interceptor;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.cli.HelpFormatter;
import org.fourthline.cling.model.types.BytesRange;

/* loaded from: classes7.dex */
public class HeaderInterceptor implements Interceptor.Connect {
    private static final String TAG = "HeaderInterceptor";

    @Override // com.liulishuo.okdownload.core.interceptor.Interceptor.Connect
    @NonNull
    public DownloadConnection.Connected interceptConnect(DownloadChain downloadChain) throws IOException {
        BlockInfo block;
        long j;
        BreakpointInfo info = downloadChain.getInfo();
        DownloadConnection connectionOrCreate = downloadChain.getConnectionOrCreate();
        DownloadTask task = downloadChain.getTask();
        Map<String, List<String>> headerMapFields = task.getHeaderMapFields();
        if (headerMapFields != null) {
            Util.addUserRequestHeaderField(headerMapFields, connectionOrCreate);
        }
        if (headerMapFields == null || !headerMapFields.containsKey("User-Agent")) {
            Util.addDefaultUserAgent(connectionOrCreate);
        }
        int blockIndex = downloadChain.getBlockIndex();
        if (info.getBlock(blockIndex) != null) {
            String str = (BytesRange.PREFIX + block.getRangeLeft() + HelpFormatter.DEFAULT_OPT_PREFIX) + block.getRangeRight();
            if (!isM3U8File(downloadChain.getTask().getUrl())) {
                connectionOrCreate.addHeader("Range", str);
            }
            Util.m1328d(TAG, "AssembleHeaderRange (" + task.getId() + ") block(" + blockIndex + ") downloadFrom(" + block.getRangeLeft() + ") currentOffset(" + block.getCurrentOffset() + ")");
            info.getEtag();
            if (!downloadChain.getCache().isInterrupt()) {
                OkDownload.with().callbackDispatcher().dispatch().connectStart(task, blockIndex, connectionOrCreate.getRequestProperties());
                DownloadConnection.Connected processConnect = downloadChain.processConnect();
                if (!downloadChain.getCache().isInterrupt()) {
                    Map<String, List<String>> responseHeaderFields = processConnect.getResponseHeaderFields();
                    if (responseHeaderFields == null) {
                        responseHeaderFields = new HashMap<>();
                    }
                    OkDownload.with().callbackDispatcher().dispatch().connectEnd(task, blockIndex, processConnect.getResponseCode(), responseHeaderFields);
                    OkDownload.with().downloadStrategy().resumeAvailableResponseCheck(processConnect, blockIndex, info).inspect();
                    String responseHeaderField = processConnect.getResponseHeaderField("Content-Length");
                    if (responseHeaderField == null || responseHeaderField.length() == 0) {
                        j = Util.parseContentLengthFromContentRange(processConnect.getResponseHeaderField("Content-Range"));
                    } else {
                        j = Util.parseContentLength(responseHeaderField);
                    }
                    downloadChain.setResponseContentLength(j);
                    return processConnect;
                }
                throw InterruptException.SIGNAL;
            }
            throw InterruptException.SIGNAL;
        }
        throw new IOException("No block-info found on " + blockIndex);
    }

    public static boolean isM3U8File(String str) {
        try {
            return new URL(str).getPath().toLowerCase().endsWith(".m3u8");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
