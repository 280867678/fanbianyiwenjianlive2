package com.liulishuo.okdownload.core.download;

import java.io.IOException;

class DownloadCache$PreError extends DownloadCache {
    DownloadCache$PreError(IOException iOException) {
        super(null);
        setUnknownError(iOException);
    }
}
