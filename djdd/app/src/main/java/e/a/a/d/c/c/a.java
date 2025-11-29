package e.a.a.d.c.c;

import android.net.Uri;
import e.a.a.d.c.b;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* compiled from: AndroidFileSource.java */
/* loaded from: classes.dex */
public class a implements b<InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private InputStream f11347a;

    public a(String str) {
        a(new File(str));
    }

    public void a(File file) {
        try {
            this.f11347a = new BufferedInputStream(new FileInputStream(file));
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
    }

    public void b(Uri uri) {
        String scheme = uri.getScheme();
        if (b.SCHEME_HTTP_TAG.equalsIgnoreCase(scheme) || b.SCHEME_HTTPS_TAG.equalsIgnoreCase(scheme)) {
            a(uri);
        } else if (b.SCHEME_FILE_TAG.equalsIgnoreCase(scheme)) {
            a(new File(uri.getPath()));
        }
    }

    public a(Uri uri) {
        b(uri);
    }

    public void a(Uri uri) {
        try {
            URL url = new URL(uri.getPath());
            url.openConnection();
            this.f11347a = new BufferedInputStream(url.openStream());
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    public a(File file) {
        a(file);
    }

    public a(InputStream inputStream) {
        this.f11347a = inputStream;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.a.a.d.c.b
    public InputStream b() {
        return this.f11347a;
    }

    @Override // e.a.a.d.c.b
    public void a() {
        e.a.a.d.e.b.a(this.f11347a);
        this.f11347a = null;
    }
}
