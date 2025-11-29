package e.j.b.s.b0.g.e;

import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.o.a;

/* compiled from: GeneralAppIdDecoder.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final a f11210a;

    /* renamed from: b  reason: collision with root package name */
    public final CurrentParsingState f11211b = new CurrentParsingState();

    /* renamed from: c  reason: collision with root package name */
    public final StringBuilder f11212c = new StringBuilder();

    public r(a aVar) {
        this.f11210a = aVar;
    }

    public String a(StringBuilder sb, int i2) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            n a2 = a(i2, str);
            String a3 = q.a(a2.b());
            if (a3 != null) {
                sb.append(a3);
            }
            if (a2.d()) {
                str = String.valueOf(a2.c());
            } else {
                str = null;
            }
            if (i2 == a2.a()) {
                return sb.toString();
            }
            i2 = a2.a();
        }
    }

    public final n b() throws FormatException {
        boolean z;
        l lVar;
        do {
            int a2 = this.f11211b.a();
            if (this.f11211b.b()) {
                lVar = a();
                z = lVar.b();
            } else if (this.f11211b.c()) {
                lVar = c();
                z = lVar.b();
            } else {
                lVar = d();
                z = lVar.b();
            }
            if (!(a2 != this.f11211b.a()) && !z) {
                break;
            }
        } while (!z);
        return lVar.a();
    }

    public final o c(int i2) throws FormatException {
        int i3 = i2 + 7;
        if (i3 > this.f11210a.c()) {
            int a2 = a(i2, 4);
            if (a2 == 0) {
                return new o(this.f11210a.c(), 10, 10);
            }
            return new o(this.f11210a.c(), a2 - 1, 10);
        }
        int a3 = a(i2, 7) - 8;
        return new o(i3, a3 / 11, a3 % 11);
    }

    public final l d() throws FormatException {
        n nVar;
        while (i(this.f11211b.a())) {
            o c2 = c(this.f11211b.a());
            this.f11211b.b(c2.a());
            if (c2.d()) {
                if (c2.e()) {
                    nVar = new n(this.f11211b.a(), this.f11212c.toString());
                } else {
                    nVar = new n(this.f11211b.a(), this.f11212c.toString(), c2.c());
                }
                return new l(nVar, true);
            }
            this.f11212c.append(c2.b());
            if (c2.e()) {
                return new l(new n(this.f11211b.a(), this.f11212c.toString()), true);
            }
            this.f11212c.append(c2.c());
        }
        if (f(this.f11211b.a())) {
            this.f11211b.d();
            this.f11211b.a(4);
        }
        return new l(false);
    }

    public final boolean e(int i2) {
        int i3;
        if (i2 + 1 > this.f11210a.c()) {
            return false;
        }
        for (int i4 = 0; i4 < 5 && (i3 = i4 + i2) < this.f11210a.c(); i4++) {
            if (i4 == 2) {
                if (!this.f11210a.b(i2 + 2)) {
                    return false;
                }
            } else if (this.f11210a.b(i3)) {
                return false;
            }
        }
        return true;
    }

    public final boolean f(int i2) {
        int i3;
        if (i2 + 1 > this.f11210a.c()) {
            return false;
        }
        for (int i4 = 0; i4 < 4 && (i3 = i4 + i2) < this.f11210a.c(); i4++) {
            if (this.f11210a.b(i3)) {
                return false;
            }
        }
        return true;
    }

    public final boolean g(int i2) {
        int a2;
        if (i2 + 5 > this.f11210a.c()) {
            return false;
        }
        int a3 = a(i2, 5);
        if (a3 < 5 || a3 >= 16) {
            return i2 + 6 <= this.f11210a.c() && (a2 = a(i2, 6)) >= 16 && a2 < 63;
        }
        return true;
    }

    public final boolean h(int i2) {
        int a2;
        if (i2 + 5 > this.f11210a.c()) {
            return false;
        }
        int a3 = a(i2, 5);
        if (a3 >= 5 && a3 < 16) {
            return true;
        }
        if (i2 + 7 > this.f11210a.c()) {
            return false;
        }
        int a4 = a(i2, 7);
        if (a4 < 64 || a4 >= 116) {
            return i2 + 8 <= this.f11210a.c() && (a2 = a(i2, 8)) >= 232 && a2 < 253;
        }
        return true;
    }

    public final boolean i(int i2) {
        if (i2 + 7 > this.f11210a.c()) {
            return i2 + 4 <= this.f11210a.c();
        }
        int i3 = i2;
        while (true) {
            int i4 = i2 + 3;
            if (i3 >= i4) {
                return this.f11210a.b(i4);
            }
            if (this.f11210a.b(i3)) {
                return true;
            }
            i3++;
        }
    }

    public int a(int i2, int i3) {
        return a(this.f11210a, i2, i3);
    }

    public final l c() throws FormatException {
        while (h(this.f11211b.a())) {
            m b2 = b(this.f11211b.a());
            this.f11211b.b(b2.a());
            if (b2.c()) {
                return new l(new n(this.f11211b.a(), this.f11212c.toString()), true);
            }
            this.f11212c.append(b2.b());
        }
        if (d(this.f11211b.a())) {
            this.f11211b.a(3);
            this.f11211b.f();
        } else if (e(this.f11211b.a())) {
            if (this.f11211b.a() + 5 < this.f11210a.c()) {
                this.f11211b.a(5);
            } else {
                this.f11211b.b(this.f11210a.c());
            }
            this.f11211b.d();
        }
        return new l(false);
    }

    public static int a(a aVar, int i2, int i3) {
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (aVar.b(i2 + i5)) {
                i4 |= 1 << ((i3 - i5) - 1);
            }
        }
        return i4;
    }

    public n a(int i2, String str) throws FormatException {
        this.f11212c.setLength(0);
        if (str != null) {
            this.f11212c.append(str);
        }
        this.f11211b.b(i2);
        n b2 = b();
        if (b2 == null || !b2.d()) {
            return new n(this.f11211b.a(), this.f11212c.toString());
        }
        return new n(this.f11211b.a(), this.f11212c.toString(), b2.c());
    }

    public final m b(int i2) throws FormatException {
        char c2;
        int a2 = a(i2, 5);
        if (a2 == 15) {
            return new m(i2 + 5, '$');
        }
        if (a2 >= 5 && a2 < 15) {
            return new m(i2 + 5, (char) ((a2 + 48) - 5));
        }
        int a3 = a(i2, 7);
        if (a3 >= 64 && a3 < 90) {
            return new m(i2 + 7, (char) (a3 + 1));
        }
        if (a3 >= 90 && a3 < 116) {
            return new m(i2 + 7, (char) (a3 + 7));
        }
        switch (a(i2, 8)) {
            case TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK /* 232 */:
                c2 = '!';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS /* 233 */:
                c2 = '\"';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS /* 234 */:
                c2 = '%';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL /* 235 */:
                c2 = '&';
                break;
            case TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS /* 236 */:
                c2 = '\'';
                break;
            case TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS /* 237 */:
                c2 = '(';
                break;
            case TbsListener.ErrorCode.TPATCH_FAIL /* 238 */:
                c2 = ')';
                break;
            case TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL /* 239 */:
                c2 = '*';
                break;
            case 240:
                c2 = '+';
                break;
            case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                c2 = ',';
                break;
            case TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION /* 242 */:
                c2 = '-';
                break;
            case 243:
                c2 = '.';
                break;
            case 244:
                c2 = IOUtils.DIR_SEPARATOR_UNIX;
                break;
            case 245:
                c2 = ':';
                break;
            case 246:
                c2 = ';';
                break;
            case 247:
                c2 = '<';
                break;
            case 248:
                c2 = '=';
                break;
            case GifHeaderParser.LABEL_GRAPHIC_CONTROL_EXTENSION /* 249 */:
                c2 = '>';
                break;
            case 250:
                c2 = '?';
                break;
            case 251:
                c2 = '_';
                break;
            case 252:
                c2 = ' ';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        return new m(i2 + 8, c2);
    }

    public final l a() {
        while (g(this.f11211b.a())) {
            m a2 = a(this.f11211b.a());
            this.f11211b.b(a2.a());
            if (a2.c()) {
                return new l(new n(this.f11211b.a(), this.f11212c.toString()), true);
            }
            this.f11212c.append(a2.b());
        }
        if (d(this.f11211b.a())) {
            this.f11211b.a(3);
            this.f11211b.f();
        } else if (e(this.f11211b.a())) {
            if (this.f11211b.a() + 5 < this.f11210a.c()) {
                this.f11211b.a(5);
            } else {
                this.f11211b.b(this.f11210a.c());
            }
            this.f11211b.e();
        }
        return new l(false);
    }

    public final boolean d(int i2) {
        int i3 = i2 + 3;
        if (i3 > this.f11210a.c()) {
            return false;
        }
        while (i2 < i3) {
            if (this.f11210a.b(i2)) {
                return false;
            }
            i2++;
        }
        return true;
    }

    public final m a(int i2) {
        char c2;
        int a2 = a(i2, 5);
        if (a2 == 15) {
            return new m(i2 + 5, '$');
        }
        if (a2 >= 5 && a2 < 15) {
            return new m(i2 + 5, (char) ((a2 + 48) - 5));
        }
        int a3 = a(i2, 6);
        if (a3 >= 32 && a3 < 58) {
            return new m(i2 + 6, (char) (a3 + 33));
        }
        switch (a3) {
            case 58:
                c2 = '*';
                break;
            case 59:
                c2 = ',';
                break;
            case 60:
                c2 = '-';
                break;
            case 61:
                c2 = '.';
                break;
            case 62:
                c2 = IOUtils.DIR_SEPARATOR_UNIX;
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(a3)));
        }
        return new m(i2 + 6, c2);
    }
}
