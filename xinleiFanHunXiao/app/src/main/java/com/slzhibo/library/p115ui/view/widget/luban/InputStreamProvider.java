package com.slzhibo.library.p115ui.view.widget.luban;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.slzhibo.library.ui.view.widget.luban.InputStreamProvider */
/* loaded from: classes11.dex */
public interface InputStreamProvider {
    String getPath();

    InputStream open() throws IOException;
}
