package android.support.p025v4.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* renamed from: android.support.v4.graphics.drawable.IconCompat */
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: h */
    static final PorterDuff.Mode f2104h = PorterDuff.Mode.SRC_IN;

    /* renamed from: a */
    public int f2105a;

    /* renamed from: b */
    Object f2106b;

    /* renamed from: c */
    public byte[] f2107c;

    /* renamed from: d */
    public Parcelable f2108d;

    /* renamed from: e */
    public int f2109e;

    /* renamed from: f */
    public int f2110f;

    /* renamed from: g */
    public ColorStateList f2111g = null;

    /* renamed from: i */
    PorterDuff.Mode f2112i = f2104h;

    /* renamed from: j */
    public String f2113j;

    /* renamed from: a */
    private static String m24207a(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            default:
                return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
    }

    /* renamed from: a */
    public String m24208a() {
        if (this.f2105a == -1 && Build.VERSION.SDK_INT >= 23) {
            return m24206a((Icon) this.f2106b);
        }
        if (this.f2105a == 2) {
            return ((String) this.f2106b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* renamed from: b */
    public int m24205b() {
        if (this.f2105a == -1 && Build.VERSION.SDK_INT >= 23) {
            return m24204b((Icon) this.f2106b);
        }
        if (this.f2105a == 2) {
            return this.f2109e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String toString() {
        if (this.f2105a == -1) {
            return String.valueOf(this.f2106b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m24207a(this.f2105a));
        switch (this.f2105a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2106b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f2106b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(m24208a());
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m24205b())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2109e);
                if (this.f2110f != 0) {
                    sb.append(" off=");
                    sb.append(this.f2110f);
                    break;
                }
                break;
            case 4:
                sb.append(" uri=");
                sb.append(this.f2106b);
                break;
        }
        if (this.f2111g != null) {
            sb.append(" tint=");
            sb.append(this.f2111g);
        }
        if (this.f2112i != f2104h) {
            sb.append(" mode=");
            sb.append(this.f2112i);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    /* renamed from: a */
    public void mo21690a(boolean z) {
        this.f2113j = this.f2112i.name();
        int i = this.f2105a;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    if (z) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ((Bitmap) this.f2106b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                        this.f2107c = byteArrayOutputStream.toByteArray();
                        return;
                    }
                    this.f2108d = (Parcelable) this.f2106b;
                    return;
                case 2:
                    this.f2107c = ((String) this.f2106b).getBytes(Charset.forName("UTF-16"));
                    return;
                case 3:
                    this.f2107c = (byte[]) this.f2106b;
                    return;
                case 4:
                    this.f2107c = this.f2106b.toString().getBytes(Charset.forName("UTF-16"));
                    return;
                default:
                    return;
            }
        } else if (!z) {
            this.f2108d = (Parcelable) this.f2106b;
        } else {
            throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    /* renamed from: c */
    public void mo21689c() {
        this.f2112i = PorterDuff.Mode.valueOf(this.f2113j);
        int i = this.f2105a;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    Parcelable parcelable = this.f2108d;
                    if (parcelable != null) {
                        this.f2106b = parcelable;
                        return;
                    }
                    byte[] bArr = this.f2107c;
                    this.f2106b = bArr;
                    this.f2105a = 3;
                    this.f2109e = 0;
                    this.f2110f = bArr.length;
                    return;
                case 2:
                case 4:
                    this.f2106b = new String(this.f2107c, Charset.forName("UTF-16"));
                    return;
                case 3:
                    this.f2106b = this.f2107c;
                    return;
                default:
                    return;
            }
        } else {
            Parcelable parcelable2 = this.f2108d;
            if (parcelable2 != null) {
                this.f2106b = parcelable2;
                return;
            }
            throw new IllegalArgumentException("Invalid icon");
        }
    }

    /* renamed from: a */
    private static String m24206a(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon package", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        }
    }

    /* renamed from: b */
    private static int m24204b(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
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
    }
}
