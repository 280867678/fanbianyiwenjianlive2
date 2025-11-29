package master.flame.danmaku.danmaku.p515a.p516a;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import master.flame.danmaku.danmaku.p515a.AbstractC19844b;
import master.flame.danmaku.danmaku.p519c.C19864b;

/* renamed from: master.flame.danmaku.danmaku.a.a.a */
/* loaded from: classes.dex */
public class C19842a implements AbstractC19844b<InputStream> {

    /* renamed from: d */
    private InputStream f60617d;

    public C19842a(String str) {
        m9158a(new File(str));
    }

    public C19842a(Uri uri) {
        m9159a(uri);
    }

    public C19842a(File file) {
        m9158a(file);
    }

    public C19842a(InputStream inputStream) {
        this.f60617d = inputStream;
    }

    /* renamed from: a */
    public void m9158a(File file) {
        try {
            this.f60617d = new BufferedInputStream(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m9159a(Uri uri) {
        String scheme = uri.getScheme();
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            m9156b(uri);
        } else if ("file".equalsIgnoreCase(scheme)) {
            m9158a(new File(uri.getPath()));
        }
    }

    /* renamed from: b */
    public void m9156b(Uri uri) {
        try {
            URL url = new URL(uri.getPath());
            url.openConnection();
            this.f60617d = new BufferedInputStream(url.openStream());
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // master.flame.danmaku.danmaku.p515a.AbstractC19844b
    /* renamed from: b */
    public void mo9150b() {
        C19864b.m9099c(this.f60617d);
        this.f60617d = null;
    }

    /* renamed from: c */
    public InputStream mo9151a() {
        return this.f60617d;
    }
}
