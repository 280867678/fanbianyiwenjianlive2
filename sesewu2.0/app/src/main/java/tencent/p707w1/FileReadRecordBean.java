package tencent.p707w1;

import tencent.p583s1.outline;

/* renamed from: tencent.w1.e */
/* loaded from: classes.dex */
public class FileReadRecordBean {

    /* renamed from: a */
    public String f23173a;

    /* renamed from: b */
    public int f23174b;

    /* renamed from: c */
    public String f23175c;

    /* renamed from: d */
    public String f23176d;

    /* renamed from: e */
    public int f23177e;

    /* renamed from: f */
    public int f23178f;

    public String toString() {
        StringBuilder T = outline.m3646T("FileReadRecordBean{fileHashName='");
        outline.m3604r0(T, this.f23173a, '\'', ", id=");
        T.append(this.f23174b);
        T.append(", fileName='");
        outline.m3604r0(T, this.f23175c, '\'', ", filePath='");
        outline.m3604r0(T, this.f23176d, '\'', ", paragraphIndex='");
        T.append(this.f23177e);
        T.append('\'');
        T.append(", chartIndex='");
        T.append(this.f23178f);
        T.append('\'');
        T.append('}');
        return T.toString();
    }
}
