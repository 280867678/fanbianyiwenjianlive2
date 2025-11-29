package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f849k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public Object f851b;

    /* renamed from: j */
    public String f859j;

    /* renamed from: a */
    public int f850a = -1;

    /* renamed from: c */
    public byte[] f852c = null;

    /* renamed from: d */
    public Parcelable f853d = null;

    /* renamed from: e */
    public int f854e = 0;

    /* renamed from: f */
    public int f855f = 0;

    /* renamed from: g */
    public ColorStateList f856g = null;

    /* renamed from: h */
    public PorterDuff.Mode f857h = f849k;

    /* renamed from: i */
    public String f858i = null;

    /* renamed from: a */
    public int m12324a() {
        int i = this.f850a;
        if (i == -1) {
            int i2 = Build.VERSION.SDK_INT;
            Icon icon = (Icon) this.f851b;
            if (i2 >= 28) {
                return icon.getResId();
            }
            try {
                return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
            } catch (IllegalAccessException e) {
                Log.e("IconCompat", "Unable to get icon resource", e);
                return 0;
            } catch (NoSuchMethodException e2) {
                Log.e("IconCompat", "Unable to get icon resource", e2);
                return 0;
            } catch (InvocationTargetException e3) {
                Log.e("IconCompat", "Unable to get icon resource", e3);
                return 0;
            }
        } else if (i == 2) {
            return this.f854e;
        } else {
            throw new IllegalStateException("called getResId() on " + this);
        }
    }

    public String toString() {
        String str;
        if (this.f850a == -1) {
            return String.valueOf(this.f851b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f850a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f850a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f851b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f851b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f859j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m12324a())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f854e);
                if (this.f855f != 0) {
                    sb.append(" off=");
                    sb.append(this.f855f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f851b);
                break;
        }
        if (this.f856g != null) {
            sb.append(" tint=");
            sb.append(this.f856g);
        }
        if (this.f857h != f849k) {
            sb.append(" mode=");
            sb.append(this.f857h);
        }
        sb.append(")");
        return sb.toString();
    }
}
