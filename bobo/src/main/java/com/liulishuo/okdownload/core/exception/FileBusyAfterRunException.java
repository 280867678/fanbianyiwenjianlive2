package com.liulishuo.okdownload.core.exception;

import java.io.IOException;

public class FileBusyAfterRunException extends IOException {
    public static final FileBusyAfterRunException SIGNAL = new FileBusyAfterRunException() {
        /* class com.liulishuo.okdownload.core.exception.FileBusyAfterRunException.AnonymousClass1 */
    };

    private FileBusyAfterRunException() {
        super("File busy after run");
    }
}
