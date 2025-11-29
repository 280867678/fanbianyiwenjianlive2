package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.RestrictTo;
import android.widget.ImageView;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = ImageView.class, m72310b = "android:tint", m72309c = "setImageTintList"), @AbstractC0173g(m72311a = ImageView.class, m72310b = "android:tintMode", m72309c = "setImageTintMode")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.p */
/* loaded from: classes3.dex */
public class C0142p {
    @AbstractC0170d(m72314a = {"android:src"})
    /* renamed from: a */
    public static void m72337a(ImageView imageView, String str) {
        if (str == null) {
            imageView.setImageURI(null);
        } else {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    @AbstractC0170d(m72314a = {"android:src"})
    /* renamed from: a */
    public static void m72338a(ImageView imageView, Uri uri) {
        imageView.setImageURI(uri);
    }

    @AbstractC0170d(m72314a = {"android:src"})
    /* renamed from: a */
    public static void m72339a(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
    }
}
