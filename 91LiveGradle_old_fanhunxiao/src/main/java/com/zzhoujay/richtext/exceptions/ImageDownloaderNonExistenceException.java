package com.zzhoujay.richtext.exceptions;

public class ImageDownloaderNonExistenceException extends RuntimeException {
    public ImageDownloaderNonExistenceException() {
        super("ImageDownloader 为空或未设置");
    }
}
