package master.flame.danmaku.danmaku.p515a.p516a;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import master.flame.danmaku.danmaku.p515a.AbstractC19844b;
import master.flame.danmaku.danmaku.p519c.C19864b;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: master.flame.danmaku.danmaku.a.a.b */
/* loaded from: classes.dex */
public class C19843b implements AbstractC19844b<JSONArray> {

    /* renamed from: d */
    private JSONArray f60618d;

    /* renamed from: e */
    private InputStream f60619e;

    public C19843b(String str) throws JSONException {
        m9153a(str);
    }

    public C19843b(InputStream inputStream) throws JSONException {
        m9154a(inputStream);
    }

    /* renamed from: a */
    private void m9154a(InputStream inputStream) throws JSONException {
        if (inputStream != null) {
            this.f60619e = inputStream;
            m9153a(C19864b.m9102a(this.f60619e));
            return;
        }
        throw new NullPointerException("input stream cannot be null!");
    }

    public C19843b(URL url) throws JSONException, IOException {
        this(url.openStream());
    }

    public C19843b(File file) throws FileNotFoundException, JSONException {
        m9154a(new FileInputStream(file));
    }

    public C19843b(Uri uri) throws IOException, JSONException {
        String scheme = uri.getScheme();
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            m9154a(new URL(uri.getPath()).openStream());
        } else if ("file".equalsIgnoreCase(scheme)) {
            m9154a(new FileInputStream(uri.getPath()));
        }
    }

    /* renamed from: a */
    private void m9153a(String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            this.f60618d = new JSONArray(str);
        }
    }

    /* renamed from: c */
    public JSONArray mo9151a() {
        return this.f60618d;
    }

    @Override // master.flame.danmaku.danmaku.p515a.AbstractC19844b
    /* renamed from: b */
    public void mo9150b() {
        C19864b.m9099c(this.f60619e);
        this.f60619e = null;
        this.f60618d = null;
    }
}
