package tencent.p438nb;

import tencent.p407mb.HttpService;
import tencent.p583s1.outline;

/* renamed from: tencent.nb.a */
/* loaded from: classes.dex */
public class DownInfo {

    /* renamed from: a */
    public String f14754a;

    /* renamed from: b */
    public String f14755b;

    /* renamed from: c */
    public String f14756c;

    /* renamed from: d */
    public String f14757d;

    /* renamed from: e */
    public long f14758e;

    /* renamed from: f */
    public long f14759f;

    /* renamed from: g */
    public HttpService f14760g;

    /* renamed from: h */
    public String f14761h;

    /* renamed from: i */
    public DownState f14762i;

    /* renamed from: j */
    public String f14763j;

    public DownInfo(String str) {
        String str2 = "";
        this.f14754a = str2;
        this.f14756c = str;
        int indexOf = str.indexOf("://");
        if (indexOf != -1) {
            int i = indexOf + 3;
            str2 = str.substring(0, i);
            str = str.substring(i);
        }
        int indexOf2 = str.indexOf("/");
        this.f14757d = outline.m3662D(str2, indexOf2 != -1 ? str.substring(0, indexOf2 + 1) : str);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DownInfo{savePath='");
        outline.m3604r0(T, this.f14755b, '\'', ", url='");
        outline.m3604r0(T, this.f14756c, '\'', ", baseUrl='");
        outline.m3604r0(T, this.f14757d, '\'', ", countLength=");
        T.append(this.f14758e);
        T.append(", readLength=");
        T.append(this.f14759f);
        T.append(", service=");
        T.append(this.f14760g);
        T.append(", title='");
        T.append(this.f14761h);
        T.append('\'');
        T.append(", DEFAULT_TIMEOUT=");
        T.append(6);
        T.append(", state=");
        T.append(this.f14762i);
        T.append(", pakg='");
        T.append(this.f14763j);
        T.append('\'');
        T.append('}');
        return T.toString();
    }

    public DownInfo() {
        this.f14754a = "";
    }
}
