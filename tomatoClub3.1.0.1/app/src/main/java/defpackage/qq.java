package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.zzhoujay.richtext.exceptions.ImageWrapperMultiSourceException;

/* compiled from: ImageWrapper.java */
/* renamed from: qq  reason: default package */
/* loaded from: classes2.dex */
class qq implements sp {
    private final wp a;
    private final Bitmap b;
    private final int c;
    private final int d;

    private qq(wp wpVar, Bitmap bitmap) {
        this.a = wpVar;
        this.b = bitmap;
        if (wpVar == null) {
            if (bitmap != null) {
                this.c = bitmap.getHeight();
                this.d = bitmap.getWidth();
                return;
            }
            throw new ImageWrapperMultiSourceException();
        } else if (bitmap == null) {
            this.c = wpVar.a();
            this.d = wpVar.b();
        } else {
            throw new ImageWrapperMultiSourceException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public wp b() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.a != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable a(Resources resources) {
        wp wpVar = this.a;
        if (wpVar != null) {
            return wpVar;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, this.b);
        bitmapDrawable.setBounds(0, 0, this.b.getWidth(), this.b.getHeight());
        return bitmapDrawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static qq a(wp wpVar) {
        return new qq(wpVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static qq a(Bitmap bitmap) {
        return new qq(null, bitmap);
    }
}
