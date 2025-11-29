package com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.loader;

import com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.IDataSource;
import java.io.InputStream;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.ILoader */
/* loaded from: classes11.dex */
public interface ILoader {
    IDataSource<?> getDataSource();

    void load(InputStream inputStream) throws IllegalDataException;

    void load(String str) throws IllegalDataException;
}
