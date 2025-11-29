package com.p271e.p272a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.p271e.p272a.Picasso;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.l */
/* loaded from: classes.dex */
public class ImageViewAction extends Action<ImageView> {

    /* renamed from: m */
    AbstractC2977e f14681m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageViewAction(Picasso tVar, ImageView imageView, C2999w wVar, int i, int i2, int i3, Drawable drawable, String str, Object obj, AbstractC2977e eVar, boolean z) {
        super(tVar, imageView, wVar, i, i2, i3, drawable, str, obj, z);
        this.f14681m = eVar;
    }

    @Override // com.p271e.p272a.Action
    /* renamed from: a */
    public void mo10121a(Bitmap bitmap, Picasso.EnumC2994d dVar) {
        if (bitmap != null) {
            ImageView imageView = (ImageView) this.f14571c.get();
            if (imageView != null) {
                PicassoDrawable.m10082a(imageView, this.f14569a.f14716c, bitmap, dVar, this.f14572d, this.f14569a.f14724k);
                AbstractC2977e eVar = this.f14681m;
                if (eVar != null) {
                    eVar.m10156a();
                    return;
                }
                return;
            }
            return;
        }
        throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
    }

    @Override // com.p271e.p272a.Action
    /* renamed from: a */
    public void mo10122a() {
        ImageView imageView = (ImageView) this.f14571c.get();
        if (imageView != null) {
            if (this.f14575g != 0) {
                imageView.setImageResource(this.f14575g);
            } else if (this.f14576h != null) {
                imageView.setImageDrawable(this.f14576h);
            }
            AbstractC2977e eVar = this.f14681m;
            if (eVar != null) {
                eVar.m10155b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.p271e.p272a.Action
    /* renamed from: b */
    public void mo10120b() {
        super.mo10120b();
        if (this.f14681m != null) {
            this.f14681m = null;
        }
    }
}
