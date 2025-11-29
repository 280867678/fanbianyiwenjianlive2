package android.support.p025v4.media;

import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v4.media.c */
/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    int f2320a = 0;

    /* renamed from: b */
    int f2321b = 0;

    /* renamed from: c */
    int f2322c = 0;

    /* renamed from: d */
    int f2323d = -1;

    /* renamed from: a */
    public int m24019a() {
        int i = this.f2323d;
        return i != -1 ? i : AudioAttributesCompat.m24130a(false, this.f2322c, this.f2320a);
    }

    /* renamed from: b */
    public int m24018b() {
        return this.f2321b;
    }

    /* renamed from: c */
    public int m24017c() {
        return this.f2320a;
    }

    /* renamed from: d */
    public int m24016d() {
        int i = this.f2322c;
        int a = m24019a();
        if (a == 6) {
            i |= 4;
        } else if (a == 7) {
            i |= 1;
        }
        return i & MessageInfo.MSG_STATUS_READ;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2321b), Integer.valueOf(this.f2322c), Integer.valueOf(this.f2320a), Integer.valueOf(this.f2323d)});
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase cVar = (AudioAttributesImplBase) obj;
        return this.f2321b == cVar.m24018b() && this.f2322c == cVar.m24016d() && this.f2320a == cVar.m24017c() && this.f2323d == cVar.f2323d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f2323d != -1) {
            sb.append(" stream=");
            sb.append(this.f2323d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m24131a(this.f2320a));
        sb.append(" content=");
        sb.append(this.f2321b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f2322c).toUpperCase());
        return sb.toString();
    }
}
