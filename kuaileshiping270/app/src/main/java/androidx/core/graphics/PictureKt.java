package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Picture;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1872sw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class PictureKt {
    public static final Picture record(Picture picture, int i, int i2, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(picture, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        Canvas beginRecording = picture.beginRecording(i, i2);
        C1907tw.OooO0Oo(beginRecording, "beginRecording(width, height)");
        try {
            wvVar.invoke(beginRecording);
            return picture;
        } finally {
            C1872sw.OooO0O0(1);
            picture.endRecording();
            C1872sw.OooO00o(1);
        }
    }
}
