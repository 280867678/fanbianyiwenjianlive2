package p067e.slzhibo.library.ui.view.widget.luban;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: e.t.a.h.f.k.t.c */
/* loaded from: classes2.dex */
public interface InputStreamProvider {
    String getPath();

    InputStream open() throws IOException;
}
