package e.t.a.h.f.h;

import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.h.d.c;

/* compiled from: NetImageSpan.java */
/* loaded from: classes2.dex */
public class b extends e.t.a.h.f.h.a {

    /* renamed from: d  reason: collision with root package name */
    public String f13088d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f13089e;

    /* compiled from: NetImageSpan.java */
    /* loaded from: classes2.dex */
    public class a implements c<Drawable> {
        public a() {
        }

        @Override // e.t.a.h.d.c
        public void onLoadFailed(@Nullable Drawable drawable) {
            if (b.this.a() != null) {
                b bVar = b.this;
                bVar.f13089e = ContextCompat.getDrawable(bVar.a(), R$drawable.fq_ic_live_msg_placeholder_prefix);
            }
        }

        @Override // e.t.a.h.d.c
        public void onLoadStarted(@Nullable Drawable drawable) {
        }

        public void a(Drawable drawable) {
            b.this.f13089e = drawable;
            b.this.f();
            b.this.d().postInvalidate();
        }
    }

    public b(View view) {
        super(view);
    }

    @Override // e.t.a.h.f.h.a
    public int b() {
        return R$drawable.fq_ic_live_msg_placeholder_prefix;
    }

    @Override // e.t.a.h.f.h.a
    public Drawable e() {
        this.f13088d = GlideUtils.formatDownUrl(this.f13088d);
        this.f13089e = GlideUtils.getLocalCacheFile2Drawable(this.f13088d);
        if (this.f13089e == null) {
            GlideUtils.downloadFile2Drawable(a(), this.f13088d, new a());
        }
        return this.f13089e;
    }

    public void a(String str) {
        this.f13088d = str;
    }
}
