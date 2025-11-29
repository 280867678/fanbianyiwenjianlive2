package tencent.p584s2;

import android.graphics.drawable.Drawable;

/* renamed from: tencent.s2.c */
/* loaded from: classes.dex */
public final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
    public NonOwnedDrawableResource(Drawable drawable) {
        super(drawable);
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class<Drawable> mo3144b() {
        return this.f20106a.getClass();
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public void mo3143c() {
    }

    @Override // tencent.p305j2.Resource
    public int getSize() {
        return Math.max(1, this.f20106a.getIntrinsicHeight() * this.f20106a.getIntrinsicWidth() * 4);
    }
}
