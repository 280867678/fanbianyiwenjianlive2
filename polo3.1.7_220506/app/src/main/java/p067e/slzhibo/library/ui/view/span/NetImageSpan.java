package p067e.slzhibo.library.ui.view.span;

import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.utils.GlideUtils;
import p067e.slzhibo.library.ui.interfaces.OnGlideDownloadCallback;

/* renamed from: e.t.a.h.f.h.b */
/* loaded from: classes2.dex */
public class NetImageSpan extends FDynamicDrawableSpan {

    /* renamed from: d */
    public String f18987d;

    /* renamed from: e */
    public Drawable f18988e;

    /* compiled from: NetImageSpan.java */
    /* renamed from: e.t.a.h.f.h.b$a */
    /* loaded from: classes2.dex */
    public class C5787a implements OnGlideDownloadCallback<Drawable> {
        public C5787a() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnGlideDownloadCallback
        public void onLoadFailed(@Nullable Drawable drawable) {
            if (NetImageSpan.this.m2956a() != null) {
                NetImageSpan bVar = NetImageSpan.this;
                bVar.f18988e = ContextCompat.getDrawable(bVar.m2956a(), R$drawable.fq_ic_live_msg_placeholder_prefix);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p325d.OnGlideDownloadCallback
        public void onLoadStarted(@Nullable Drawable drawable) {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo2946a(Drawable drawable) {
            NetImageSpan.this.f18988e = drawable;
            NetImageSpan.this.m2952f();
            NetImageSpan.this.m2953d().postInvalidate();
        }
    }

    public NetImageSpan(View view) {
        super(view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p342h.FDynamicDrawableSpan
    /* renamed from: b */
    public int mo2949b() {
        return R$drawable.fq_ic_live_msg_placeholder_prefix;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p342h.FDynamicDrawableSpan
    /* renamed from: e */
    public Drawable mo2948e() {
        this.f18987d = GlideUtils.formatDownUrl(this.f18987d);
        this.f18988e = GlideUtils.getLocalCacheFile2Drawable(this.f18987d);
        if (this.f18988e == null) {
            GlideUtils.downloadFile2Drawable(m2956a(), this.f18987d, new C5787a());
        }
        return this.f18988e;
    }

    /* renamed from: a */
    public void m2950a(String str) {
        this.f18987d = str;
    }
}
