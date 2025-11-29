package com.slzhibo.library.p095ui.view.widget.luban;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.slzhibo.library.ui.view.widget.luban.InputStreamProvider */
public interface InputStreamProvider {
    String getPath();

    InputStream open() throws IOException;
}
