package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.android;

import android.net.Uri;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.ILoader;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.IllegalDataException;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.android.JSONSource;
import java.io.InputStream;

public class AcFunDanmakuLoader implements ILoader {
    private static volatile AcFunDanmakuLoader instance;
    private JSONSource dataSource;

    private AcFunDanmakuLoader() {
    }

    public static ILoader instance() {
        if (instance == null) {
            synchronized (AcFunDanmakuLoader.class) {
                if (instance == null) {
                    instance = new AcFunDanmakuLoader();
                }
            }
        }
        return instance;
    }

    public JSONSource getDataSource() {
        return this.dataSource;
    }

    public void load(String str) throws IllegalDataException {
        try {
            this.dataSource = new JSONSource(Uri.parse(str));
        } catch (Throwable e) {
            throw new IllegalDataException(e);
        }
    }

    public void load(InputStream inputStream) throws IllegalDataException {
        try {
            this.dataSource = new JSONSource(inputStream);
        } catch (Throwable e) {
            throw new IllegalDataException(e);
        }
    }
}
