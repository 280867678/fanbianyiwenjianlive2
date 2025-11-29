package com.umeng.socialize.media;

import android.text.TextUtils;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.p414a.p415a.C16287a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;
import java.io.File;
import p477jc.chatinput.menu.Menu;

/* renamed from: com.umeng.socialize.media.d */
/* loaded from: classes5.dex */
public class C16379d {

    /* renamed from: a */
    private UMImage f51200a;

    /* renamed from: b */
    public final int f51201b = 24576;

    /* renamed from: c */
    public final int f51202c = 18432;

    /* renamed from: d */
    public final int f51203d = 491520;

    /* renamed from: e */
    public final String f51204e = "这里是标题";

    /* renamed from: f */
    public final String f51205f = "这里是描述";

    /* renamed from: g */
    private String f51206g;

    /* renamed from: h */
    private C16384i f51207h;

    /* renamed from: i */
    private C16382g f51208i;

    /* renamed from: j */
    private C16386k f51209j;

    /* renamed from: k */
    private C16383h f51210k;

    /* renamed from: l */
    private C16385j f51211l;

    /* renamed from: m */
    private File f51212m;

    /* renamed from: n */
    private AbstractC16378c f51213n;

    /* renamed from: o */
    private int f51214o;

    /* renamed from: p */
    private String f51215p;

    /* renamed from: q */
    private String f51216q;

    public C16379d(ShareContent shareContent) {
        this.f51206g = shareContent.mText;
        if (shareContent.mMedia != null && (shareContent.mMedia instanceof UMImage)) {
            this.f51200a = (UMImage) shareContent.mMedia;
            this.f51213n = this.f51200a;
        }
        if (shareContent.mMedia != null && (shareContent.mMedia instanceof C16386k)) {
            this.f51209j = (C16386k) shareContent.mMedia;
            this.f51213n = this.f51209j;
        }
        if (shareContent.mMedia != null && (shareContent.mMedia instanceof C16384i)) {
            this.f51207h = (C16384i) shareContent.mMedia;
            this.f51213n = this.f51207h;
        }
        if (shareContent.mMedia != null && (shareContent.mMedia instanceof C16382g)) {
            this.f51208i = (C16382g) shareContent.mMedia;
            this.f51213n = this.f51208i;
        }
        if (shareContent.mMedia != null && (shareContent.mMedia instanceof C16385j)) {
            this.f51211l = (C16385j) shareContent.mMedia;
            this.f51213n = this.f51211l;
        }
        if (shareContent.mMedia != null && (shareContent.mMedia instanceof C16383h)) {
            this.f51210k = (C16383h) shareContent.mMedia;
            this.f51213n = this.f51211l;
        }
        if (shareContent.file != null) {
            this.f51212m = shareContent.file;
        }
        this.f51216q = shareContent.subject;
        this.f51214o = shareContent.getShareType();
        this.f51215p = m23071a();
    }

    /* renamed from: a */
    private String m23071a() {
        int i = this.f51214o;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 8 ? i != 16 ? i != 32 ? i != 64 ? i != 128 ? "error" : "minapp" : Menu.TAG_EMOJI : "file" : "web" : "video" : "music" : "textandimage" : "image" : "text";
    }

    /* renamed from: g */
    public File m23054g() {
        return this.f51212m;
    }

    /* renamed from: h */
    public C16382g m23053h() {
        return this.f51208i;
    }

    /* renamed from: i */
    public AbstractC16378c m23052i() {
        return this.f51213n;
    }

    /* renamed from: j */
    public String m23051j() {
        return this.f51216q;
    }

    /* renamed from: k */
    public String m23050k() {
        return TextUtils.isEmpty(this.f51216q) ? "umengshare" : this.f51216q;
    }

    /* renamed from: l */
    public String m23049l() {
        return this.f51215p;
    }

    /* renamed from: m */
    public int m23048m() {
        return this.f51214o;
    }

    /* renamed from: n */
    public C16385j m23047n() {
        return this.f51211l;
    }

    /* renamed from: o */
    public C16383h m23046o() {
        return this.f51210k;
    }

    /* renamed from: b */
    public void m23062b(String str) {
        this.f51206g = str;
    }

    /* renamed from: p */
    public String m23045p() {
        return this.f51206g;
    }

    /* renamed from: a */
    public void m23070a(UMImage uMImage) {
        this.f51200a = uMImage;
    }

    /* renamed from: q */
    public UMImage m23044q() {
        return this.f51200a;
    }

    /* renamed from: a */
    public void m23067a(C16386k kVar) {
        this.f51209j = kVar;
    }

    /* renamed from: r */
    public C16386k m23043r() {
        return this.f51209j;
    }

    /* renamed from: a */
    public void m23068a(C16384i iVar) {
        this.f51207h = iVar;
    }

    /* renamed from: s */
    public C16384i m23042s() {
        return this.f51207h;
    }

    /* renamed from: a */
    public String m23069a(AbstractC16378c cVar) {
        if (TextUtils.isEmpty(cVar.m23072e())) {
            return "这里是标题";
        }
        String e = cVar.m23072e();
        return e.length() > 512 ? e.substring(0, 512) : e;
    }

    /* renamed from: b */
    public String m23064b(AbstractC16378c cVar) {
        if (TextUtils.isEmpty(cVar.m23078a())) {
            return "这里是描述";
        }
        String a = cVar.m23078a();
        return a.length() > 1024 ? a.substring(0, 1024) : a;
    }

    /* renamed from: a */
    public String m23066a(String str, int i) {
        return TextUtils.isEmpty(str) ? "这里是描述" : str.length() > i ? str.substring(0, i) : str;
    }

    /* renamed from: c */
    public String m23058c(String str) {
        return m23066a(str, 10240);
    }

    /* renamed from: c */
    public byte[] m23059c(AbstractC16378c cVar) {
        if (cVar.mo23018c() == null) {
            return null;
        }
        byte[] a = C16287a.m23316a(cVar.mo23018c(), 24576);
        if (a == null || a.length <= 0) {
            C16504c.m22575c(C16508g.f51776i);
        }
        return a;
    }

    /* renamed from: b */
    public String m23063b(C16386k kVar) {
        if (TextUtils.isEmpty(kVar.m23009i())) {
            return kVar.mo23075b();
        }
        return kVar.m23009i();
    }

    /* renamed from: b */
    public byte[] m23065b(UMImage uMImage) {
        if (uMImage.mo23018c() != null) {
            byte[] a = C16287a.m23316a(uMImage.mo23018c(), 18432);
            if (a == null || a.length <= 0) {
                C16504c.m22575c(C16508g.f51776i);
            }
            return a;
        }
        byte[] a2 = C16287a.m23316a(uMImage, 18432);
        if (a2 == null || a2.length <= 0) {
            C16504c.m22575c(C16508g.f51776i);
        }
        return a2;
    }

    /* renamed from: c */
    public byte[] m23060c(UMImage uMImage) {
        return uMImage.m23097l();
    }

    /* renamed from: d */
    public byte[] m23057d(UMImage uMImage) {
        if (m23056e(uMImage) <= 491520) {
            return m23060c(uMImage);
        }
        byte[] a = C16287a.m23316a(m23044q(), 491520);
        if (a != null && a.length > 0) {
            return a;
        }
        C16504c.m22575c(C16508g.f51776i);
        return null;
    }

    /* renamed from: e */
    public int m23056e(UMImage uMImage) {
        return C16287a.m23317a(uMImage);
    }

    /* renamed from: b */
    public String m23061b(String str, int i) {
        return (!TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    /* renamed from: f */
    public boolean m23055f(UMImage uMImage) {
        return uMImage.m23099j() != null;
    }
}
