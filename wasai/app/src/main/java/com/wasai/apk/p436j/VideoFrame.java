package com.wasai.apk.p436j;

import com.wasai.apk.base.AppManager;
import com.wasai.apk.p427b.Constant;
import java.io.File;
import p465f.p466a.p467a.Luban;
import p465f.p466a.p467a.OnCompressListener;

/* renamed from: com.wasai.apk.j.x */
/* loaded from: classes2.dex */
public class VideoFrame implements OnCompressListener {

    /* renamed from: a */
    private String f23076a;

    /* renamed from: c */
    protected boolean f23077c;

    @Override // p465f.p466a.p467a.OnCompressListener
    /* renamed from: a */
    public void mo122a() {
    }

    public VideoFrame(String str) {
        this.f23076a = str;
    }

    /* renamed from: b */
    public final void m3800b() {
        m3802a(this);
    }

    /* renamed from: a */
    private void m3802a(OnCompressListener fVar) {
        String str = Constant.f21962a + "thumb_" + System.currentTimeMillis() + ".png";
        C6043h.m3861b(Constant.f21962a);
        C6041c.m3882c(VideoFileUtils.m3808a(this.f23076a), str);
        Luban.m147a(AppManager.m4489h()).m132a(str).m129b(Constant.f21962a).m133a(fVar).m137a();
    }

    /* renamed from: a */
    public void mo3801a(File file) {
        this.f23077c = file != null && file.exists();
    }

    @Override // p465f.p466a.p467a.OnCompressListener
    /* renamed from: a_ */
    public void mo120a_(File file) {
        m3799b(file);
    }

    @Override // p465f.p466a.p467a.OnCompressListener
    /* renamed from: a */
    public void mo121a(Throwable th) {
        m3799b(null);
    }

    /* renamed from: b */
    private void m3799b(File file) {
        mo3801a(file);
    }
}
