package tencent.p680v5;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p583s1.outline;
import tencent.p679v4.MediaMetadata;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v5.m */
/* loaded from: classes.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new C5804a();

    /* renamed from: b */
    public final String f22330b;

    /* renamed from: c */
    public final String f22331c;

    /* compiled from: TextInformationFrame.java */
    /* renamed from: tencent.v5.m$a */
    /* loaded from: classes.dex */
    public class C5804a implements Parcelable.Creator<TextInformationFrame> {
        @Override // android.os.Parcelable.Creator
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public TextInformationFrame[] newArray(int i) {
            return new TextInformationFrame[i];
        }
    }

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.f22330b = str2;
        this.f22331c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame mVar = (TextInformationFrame) obj;
        return C6958m0.m628a(this.f22319a, mVar.f22319a) && C6958m0.m628a(this.f22330b, mVar.f22330b) && C6958m0.m628a(this.f22331c, mVar.f22331c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tencent.p525q5.Metadata.AbstractC4477b
    /* renamed from: f */
    public void mo2532f(MediaMetadata.C5728b bVar) {
        String str = this.f22319a;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 1;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 2;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 3;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 4;
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = 5;
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = 6;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 7;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = '\b';
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = '\t';
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = '\n';
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 11;
                    break;
                }
                break;
        }
        try {
            switch (c) {
                case 0:
                case 6:
                    bVar.f21805c = this.f22331c;
                    return;
                case 1:
                case '\b':
                    bVar.f21804b = this.f22331c;
                    return;
                case 2:
                case '\t':
                    bVar.f21806d = this.f22331c;
                    return;
                case 3:
                case '\n':
                    String[] R = C6958m0.m635R(this.f22331c, "/");
                    int parseInt = Integer.parseInt(R[0]);
                    Integer valueOf = R.length > 1 ? Integer.valueOf(Integer.parseInt(R[1])) : null;
                    bVar.f21815m = Integer.valueOf(parseInt);
                    bVar.f21816n = valueOf;
                    return;
                case 4:
                case 7:
                    bVar.f21803a = this.f22331c;
                    return;
                case 5:
                case 11:
                    bVar.f21819q = Integer.valueOf(Integer.parseInt(this.f22331c));
                    return;
                default:
                    return;
            }
        } catch (NumberFormatException unused) {
        }
    }

    public int hashCode() {
        int S = outline.m3647S(this.f22319a, 527, 31);
        String str = this.f22330b;
        int i = 0;
        int hashCode = (S + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f22331c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @Override // tencent.p680v5.Id3Frame
    public String toString() {
        String str = this.f22319a;
        String str2 = this.f22330b;
        String str3 = this.f22331c;
        StringBuilder R = outline.m3648R(outline.m3657I(str3, outline.m3657I(str2, outline.m3657I(str, 22))), str, ": description=", str2, ": value=");
        R.append(str3);
        return R.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f22319a);
        parcel.writeString(this.f22330b);
        parcel.writeString(this.f22331c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TextInformationFrame(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.readString()
            int r1 = tencent.p774y6.C6958m0.f26345a
            r2.<init>(r0)
            java.lang.String r0 = r3.readString()
            r2.f22330b = r0
            java.lang.String r3 = r3.readString()
            r2.f22331c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p680v5.TextInformationFrame.<init>(android.os.Parcel):void");
    }
}
