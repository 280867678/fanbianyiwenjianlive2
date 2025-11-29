package pl.droidsonroids.gif;

import a.b.a.g0;
import a.b.a.k0;
import a.b.a.p;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import pl.droidsonroids.gif.q;

/* compiled from: GifViewUtils.java */
/* loaded from: classes.dex */
final class k {

    /* renamed from: a  reason: collision with root package name */
    static final String f13198a = "http://schemas.android.com/apk/res/android";

    /* renamed from: b  reason: collision with root package name */
    static final List<String> f13199b = Arrays.asList("raw", "drawable", "mipmap");

    /* compiled from: GifViewUtils.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        final int f13200a;

        /* renamed from: b  reason: collision with root package name */
        final int f13201b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f13202c;

        a(int i2, int i3, boolean z) {
            this.f13200a = i2;
            this.f13201b = i3;
            this.f13202c = z;
        }
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(ImageView imageView, AttributeSet attributeSet, int i2, int i3) {
        if (attributeSet == null || imageView.isInEditMode()) {
            return new a(0, 0, false);
        }
        return new a(a(imageView, attributeSet, true), a(imageView, attributeSet, false), a((View) imageView, attributeSet, i2, i3));
    }

    private static int a(ImageView imageView, AttributeSet attributeSet, boolean z) {
        int attributeResourceValue = attributeSet.getAttributeResourceValue(f13198a, z ? "src" : "background", 0);
        if (attributeResourceValue > 0) {
            if (f13199b.contains(imageView.getResources().getResourceTypeName(attributeResourceValue)) && !a(imageView, z, attributeResourceValue)) {
                return attributeResourceValue;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(ImageView imageView, boolean z, int i2) {
        Resources resources = imageView.getResources();
        if (resources == null) {
            return false;
        }
        try {
            e eVar = new e(resources, i2);
            if (z) {
                imageView.setImageDrawable(eVar);
                return true;
            } else if (Build.VERSION.SDK_INT >= 16) {
                imageView.setBackground(eVar);
                return true;
            } else {
                imageView.setBackgroundDrawable(eVar);
                return true;
            }
        } catch (Resources.NotFoundException | IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(View view, AttributeSet attributeSet, int i2, int i3) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, q.b.GifView, i2, i3);
        boolean z = obtainStyledAttributes.getBoolean(q.b.GifView_freezesAnimation, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(ImageView imageView, Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            imageView.setImageDrawable(new e(imageView.getContext().getContentResolver(), uri));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float a(@g0 Resources resources, @p @k0 int i2) {
        TypedValue typedValue = new TypedValue();
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.density;
        if (i3 == 0) {
            i3 = 160;
        } else if (i3 == 65535) {
            i3 = 0;
        }
        int i4 = resources.getDisplayMetrics().densityDpi;
        if (i3 <= 0 || i4 <= 0) {
            return 1.0f;
        }
        return i4 / i3;
    }
}
