package com.p271e.p272a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.p271e.p272a.C2999w;
import com.p271e.p272a.Picasso;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.e.a.x */
/* loaded from: classes.dex */
public class RequestCreator {

    /* renamed from: a */
    private static final AtomicInteger f14798a = new AtomicInteger();

    /* renamed from: b */
    private final Picasso f14799b;

    /* renamed from: c */
    private final C2999w.C3001a f14800c;

    /* renamed from: d */
    private boolean f14801d;

    /* renamed from: e */
    private boolean f14802e;

    /* renamed from: f */
    private boolean f14803f;

    /* renamed from: g */
    private int f14804g;

    /* renamed from: h */
    private int f14805h;

    /* renamed from: i */
    private int f14806i;

    /* renamed from: j */
    private int f14807j;

    /* renamed from: k */
    private Drawable f14808k;

    /* renamed from: l */
    private Drawable f14809l;

    /* renamed from: m */
    private Object f14810m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestCreator(Picasso tVar, Uri uri, int i) {
        this.f14803f = true;
        if (!tVar.f14726m) {
            this.f14799b = tVar;
            this.f14800c = new C2999w.C3001a(uri, i, tVar.f14723j);
            return;
        }
        throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
    }

    RequestCreator() {
        this.f14803f = true;
        this.f14799b = null;
        this.f14800c = new C2999w.C3001a(null, 0, null);
    }

    /* renamed from: a */
    public RequestCreator m10060a(Drawable drawable) {
        if (!this.f14803f) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        } else if (this.f14804g == 0) {
            this.f14808k = drawable;
            return this;
        } else {
            throw new IllegalStateException("Placeholder image already set.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public RequestCreator m10063a() {
        this.f14802e = false;
        return this;
    }

    /* renamed from: a */
    public RequestCreator m10062a(int i, int i2) {
        this.f14800c.m10069a(i, i2);
        return this;
    }

    /* renamed from: b */
    public RequestCreator m10056b() {
        this.f14800c.m10066c();
        return this;
    }

    /* renamed from: c */
    public RequestCreator m10055c() {
        this.f14800c.m10065d();
        return this;
    }

    /* renamed from: a */
    public RequestCreator m10057a(Picasso.EnumC2995e eVar) {
        this.f14800c.m10068a(eVar);
        return this;
    }

    /* renamed from: a */
    public void m10059a(ImageView imageView) {
        m10058a(imageView, (AbstractC2977e) null);
    }

    /* renamed from: a */
    public void m10058a(ImageView imageView, AbstractC2977e eVar) {
        Bitmap a;
        long nanoTime = System.nanoTime();
        C2962ae.m10209a();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        } else if (!this.f14800c.m10070a()) {
            this.f14799b.m10097a(imageView);
            if (this.f14803f) {
                PicassoDrawable.m10081a(imageView, m10054d());
            }
        } else {
            if (this.f14802e) {
                if (!this.f14800c.m10067b()) {
                    int width = imageView.getWidth();
                    int height = imageView.getHeight();
                    if (width == 0 || height == 0) {
                        if (this.f14803f) {
                            PicassoDrawable.m10081a(imageView, m10054d());
                        }
                        this.f14799b.m10096a(imageView, new DeferredRequestCreator(this, imageView, eVar));
                        return;
                    }
                    this.f14800c.m10069a(width, height);
                } else {
                    throw new IllegalStateException("Fit cannot be used with resize.");
                }
            }
            C2999w a2 = m10061a(nanoTime);
            String a3 = C2962ae.m10200a(a2);
            if (!MemoryPolicy.m10108a(this.f14806i) || (a = this.f14799b.m10090a(a3)) == null) {
                if (this.f14803f) {
                    PicassoDrawable.m10081a(imageView, m10054d());
                }
                this.f14799b.m10095a((Action) new ImageViewAction(this.f14799b, imageView, a2, this.f14806i, this.f14807j, this.f14805h, this.f14809l, a3, this.f14810m, eVar, this.f14801d));
                return;
            }
            this.f14799b.m10097a(imageView);
            PicassoDrawable.m10082a(imageView, this.f14799b.f14716c, a, Picasso.EnumC2994d.MEMORY, this.f14801d, this.f14799b.f14724k);
            if (this.f14799b.f14725l) {
                String b = a2.m10076b();
                C2962ae.m10193a("Main", "completed", b, "from " + Picasso.EnumC2994d.MEMORY);
            }
            if (eVar != null) {
                eVar.m10156a();
            }
        }
    }

    /* renamed from: d */
    private Drawable m10054d() {
        if (this.f14804g != 0) {
            return this.f14799b.f14716c.getResources().getDrawable(this.f14804g);
        }
        return this.f14808k;
    }

    /* renamed from: a */
    private C2999w m10061a(long j) {
        int andIncrement = f14798a.getAndIncrement();
        C2999w e = this.f14800c.m10064e();
        e.f14765a = andIncrement;
        e.f14766b = j;
        boolean z = this.f14799b.f14725l;
        if (z) {
            C2962ae.m10193a("Main", "created", e.m10076b(), e.toString());
        }
        C2999w a = this.f14799b.m10092a(e);
        if (a != e) {
            a.f14765a = andIncrement;
            a.f14766b = j;
            if (z) {
                String a2 = a.m10077a();
                C2962ae.m10193a("Main", "changed", a2, "into " + a);
            }
        }
        return a;
    }
}
