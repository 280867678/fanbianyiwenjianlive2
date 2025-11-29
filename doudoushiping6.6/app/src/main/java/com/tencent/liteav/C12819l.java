package com.tencent.liteav;

import android.content.Context;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p365g.C12456c;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.screencapture.AbstractC12952c;
import com.tencent.liteav.screencapture.C12934a;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.l */
/* loaded from: classes5.dex */
public class C12819l implements AbstractC12892p, AbstractC12952c {

    /* renamed from: a */
    private static final String f44614a = "l";

    /* renamed from: b */
    private AbstractC12893q f44615b;

    /* renamed from: c */
    private C12934a f44616c;

    /* renamed from: e */
    private int f44618e;

    /* renamed from: f */
    private int f44619f;

    /* renamed from: g */
    private int f44620g;

    /* renamed from: h */
    private int f44621h;

    /* renamed from: i */
    private int f44622i;

    /* renamed from: d */
    private EGLContext f44617d = null;

    /* renamed from: j */
    private final Queue<Runnable> f44623j = new LinkedList();

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28052a(float f) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28051a(float f, float f2) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28047a(C12456c cVar) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public boolean mo28050a(int i) {
        return false;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: b */
    public void mo28042b(int i) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: b */
    public void mo28041b(boolean z) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: c */
    public void mo28039c(int i) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: c */
    public void mo28038c(boolean z) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: d */
    public void mo28036d(int i) {
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: d */
    public boolean mo28037d() {
        return true;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: d */
    public boolean mo28035d(boolean z) {
        return false;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: e */
    public int mo28034e() {
        return 0;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: e */
    public void mo28033e(boolean z) {
    }

    public C12819l(Context context, C12751h hVar) {
        this.f44616c = null;
        this.f44616c = new C12934a(context, hVar.f44280N);
        this.f44616c.m27807a((AbstractC12952c) this);
        boolean a = hVar.m28467a();
        this.f44618e = hVar.f44288h;
        if (hVar.f44281a > 1280 || hVar.f44282b > 1280) {
            this.f44619f = a ? Math.max(hVar.f44281a, hVar.f44282b) : Math.min(hVar.f44281a, hVar.f44282b);
            this.f44620g = a ? Math.min(hVar.f44281a, hVar.f44282b) : Math.max(hVar.f44281a, hVar.f44282b);
        } else {
            int i = 720;
            this.f44619f = a ? C10678bc.f36266a : 720;
            this.f44620g = !a ? C10678bc.f36266a : i;
        }
        this.f44621h = hVar.f44281a;
        this.f44622i = hVar.f44282b;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28053a() {
        this.f44616c.m27814a(this.f44619f, this.f44620g, this.f44618e);
        this.f44616c.m27804a(true);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28044a(boolean z) {
        this.f44616c.m27806a((Object) null);
        this.f44616c.m27804a(false);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: c */
    public void mo28040c() {
        this.f44616c.m27804a(false);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: b */
    public void mo28043b() {
        this.f44616c.m27804a(true);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: f */
    public EGLContext mo28032f() {
        return this.f44617d;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28046a(AbstractC12893q qVar) {
        this.f44615b = qVar;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28045a(Runnable runnable) {
        C12934a aVar = this.f44616c;
        if (aVar != null) {
            aVar.m27805a(runnable);
        }
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28048a(AbstractC12414a aVar) {
        C12934a aVar2 = this.f44616c;
        if (aVar2 != null) {
            aVar2.m27809a(aVar);
        }
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28049a(int i, int i2) {
        this.f44621h = i;
        this.f44622i = i2;
    }

    /* renamed from: a */
    private boolean m28290a(Queue<Runnable> queue) {
        synchronized (queue) {
            if (queue.isEmpty()) {
                return false;
            }
            Runnable poll = queue.poll();
            if (poll == null) {
                return false;
            }
            poll.run();
            return true;
        }
    }

    @Override // com.tencent.liteav.screencapture.AbstractC12952c
    /* renamed from: a */
    public void mo27759a(int i, EGLContext eGLContext) {
        if (i == 0) {
            this.f44617d = eGLContext;
            return;
        }
        this.f44617d = null;
        TXCLog.m29916e(f44614a, "Start screen capture failed");
    }

    @Override // com.tencent.liteav.screencapture.AbstractC12952c
    /* renamed from: a */
    public void mo27760a(int i, int i2, int i3, int i4, long j) {
        do {
        } while (m28290a(this.f44623j));
        if (i != 0) {
            TXCLog.m29916e(f44614a, "onScreenCaptureFrame failed");
        } else if (this.f44615b != null) {
            m28289f(i3 < i4);
            C12456c cVar = new C12456c();
            cVar.f42705d = i3;
            cVar.f42706e = i4;
            cVar.f42707f = this.f44621h;
            cVar.f42708g = this.f44622i;
            cVar.f42702a = i2;
            cVar.f42703b = 0;
            cVar.f42710i = 0;
            cVar.f42712k = C12462b.m29893a(cVar.f42705d, cVar.f42706e, this.f44621h, this.f44622i);
            this.f44615b.mo28030b(cVar);
        }
    }

    @Override // com.tencent.liteav.screencapture.AbstractC12952c
    /* renamed from: a */
    public void mo27758a(Object obj) {
        do {
        } while (m28290a(this.f44623j));
        AbstractC12893q qVar = this.f44615b;
        if (qVar != null) {
            qVar.mo28029r();
        }
    }

    /* renamed from: f */
    private void m28289f(boolean z) {
        if (z) {
            int i = this.f44621h;
            int i2 = this.f44622i;
            if (i > i2) {
                mo28049a(i2, i);
                return;
            }
            return;
        }
        int i3 = this.f44621h;
        int i4 = this.f44622i;
        if (i3 < i4) {
            mo28049a(i4, i3);
        }
    }
}
