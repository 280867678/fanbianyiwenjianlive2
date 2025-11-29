package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.android;

import android.net.Uri;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.IDataSource;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.IOUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;

public class AndroidFileSource implements IDataSource<InputStream> {
    private InputStream inStream;

    public AndroidFileSource(String str) {
        fillStreamFromFile(new File(str));
    }

    public AndroidFileSource(Uri uri) {
        fillStreamFromUri(uri);
    }

    public AndroidFileSource(File file) {
        fillStreamFromFile(file);
    }

    public AndroidFileSource(InputStream inputStream) {
        this.inStream = inputStream;
    }

    public void fillStreamFromFile(File file) {
        try {
            this.inStream = new BufferedInputStream(new FileInputStream(file));
        } catch (File file2) {
            file2.printStackTrace();
        }
    }

    public void fillStreamFromUri(Uri uri) {
        String scheme = uri.getScheme();
        if (!"http".equalsIgnoreCase(scheme)) {
            if (!"https".equalsIgnoreCase(scheme)) {
                if ("file".equalsIgnoreCase(scheme)) {
                    fillStreamFromFile(new File(uri.getPath()));
                    return;
                }
                return;
            }
        }
        fillStreamFromHttpFile(uri);
    }

    public void fillStreamFromHttpFile(Uri uri) {
        try {
            URL url = new URL(uri.getPath());
            url.openConnection();
            this.inStream = new BufferedInputStream(url.openStream());
        } catch (Uri uri2) {
            uri2.printStackTrace();
        } catch (Uri uri22) {
            uri22.printStackTrace();
        }
    }

    public void release() {
        IOUtils.closeQuietly(this.inStream);
        this.inStream = null;
    }

    public InputStream data() {
        return this.inStream;
    }
}
