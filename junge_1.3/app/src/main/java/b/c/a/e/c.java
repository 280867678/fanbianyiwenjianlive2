package b.c.a.e;

import b.a.a.a.a;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f2634a;

    /* renamed from: c  reason: collision with root package name */
    public String f2636c;

    /* renamed from: e  reason: collision with root package name */
    public byte[] f2638e;

    /* renamed from: f  reason: collision with root package name */
    public String f2639f;

    /* renamed from: g  reason: collision with root package name */
    public int f2640g;
    public byte[] i;

    /* renamed from: b  reason: collision with root package name */
    public ByteArrayOutputStream f2635b = new ByteArrayOutputStream();

    /* renamed from: d  reason: collision with root package name */
    public ByteArrayOutputStream f2637d = new ByteArrayOutputStream();
    public final String h = c.class.getSimpleName();

    public String toString() {
        StringBuilder i = a.i("SaveHmacData{methodName='");
        i.append(this.f2634a);
        i.append('\'');
        i.append(", results=");
        i.append(this.f2635b);
        i.append(", callStack='");
        i.append(this.f2636c);
        i.append('\'');
        i.append(", param=");
        i.append(this.f2637d);
        i.append(", key=");
        i.append(Arrays.toString(this.f2638e));
        i.append(", keyType='");
        i.append(this.f2639f);
        i.append('\'');
        i.append(", type=");
        i.append(this.f2640g);
        i.append(", TAG='");
        i.append(this.h);
        i.append('\'');
        i.append(", iv=");
        i.append(Arrays.toString(this.i));
        i.append('}');
        return i.toString();
    }
}
