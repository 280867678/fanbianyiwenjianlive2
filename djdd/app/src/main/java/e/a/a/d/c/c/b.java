package e.a.a.d.c.c;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: JSONSource.java */
/* loaded from: classes.dex */
public class b implements e.a.a.d.c.b<JSONArray> {

    /* renamed from: a  reason: collision with root package name */
    private JSONArray f11348a;

    /* renamed from: b  reason: collision with root package name */
    private InputStream f11349b;

    public b(String str) throws JSONException {
        a(str);
    }

    private void a(InputStream inputStream) throws JSONException {
        if (inputStream != null) {
            this.f11349b = inputStream;
            a(e.a.a.d.e.b.c(this.f11349b));
            return;
        }
        throw new NullPointerException("input stream cannot be null!");
    }

    @Override // e.a.a.d.c.b
    public JSONArray b() {
        return this.f11348a;
    }

    public b(InputStream inputStream) throws JSONException {
        a(inputStream);
    }

    public b(URL url) throws JSONException, IOException {
        this(url.openStream());
    }

    private void a(String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            this.f11348a = new JSONArray(str);
        }
    }

    public b(File file) throws FileNotFoundException, JSONException {
        a(new FileInputStream(file));
    }

    @Override // e.a.a.d.c.b
    public void a() {
        e.a.a.d.e.b.a(this.f11349b);
        this.f11349b = null;
        this.f11348a = null;
    }

    public b(Uri uri) throws IOException, JSONException {
        String scheme = uri.getScheme();
        if (e.a.a.d.c.b.SCHEME_HTTP_TAG.equalsIgnoreCase(scheme) || e.a.a.d.c.b.SCHEME_HTTPS_TAG.equalsIgnoreCase(scheme)) {
            a(new URL(uri.getPath()).openStream());
        } else if (e.a.a.d.c.b.SCHEME_FILE_TAG.equalsIgnoreCase(scheme)) {
            a(new FileInputStream(uri.getPath()));
        }
    }
}
