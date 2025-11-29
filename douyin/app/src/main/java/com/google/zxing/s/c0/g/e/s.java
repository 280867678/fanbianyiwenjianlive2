package com.google.zxing.s.c0.g.e;

import androidx.recyclerview.widget.m;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.a;
import com.niming.weipa.model.RefreshEvent;
import kotlin.text.Typography;
import tv.danmaku.ijk.media.player.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GeneralAppIdDecoder.java */
/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    private final a f7604a;

    /* renamed from: b  reason: collision with root package name */
    private final m f7605b = new m();

    /* renamed from: c  reason: collision with root package name */
    private final StringBuilder f7606c = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(a aVar) {
        this.f7604a = aVar;
    }

    private o b() throws FormatException {
        boolean z;
        l lVar;
        do {
            int a2 = this.f7605b.a();
            if (this.f7605b.b()) {
                lVar = a();
                z = lVar.b();
            } else if (this.f7605b.c()) {
                lVar = c();
                z = lVar.b();
            } else {
                lVar = d();
                z = lVar.b();
            }
            if (!(a2 != this.f7605b.a()) && !z) {
                break;
            }
        } while (!z);
        return lVar.a();
    }

    private p c(int i) throws FormatException {
        int i2 = i + 7;
        if (i2 > this.f7604a.e()) {
            int a2 = a(i, 4);
            if (a2 == 0) {
                return new p(this.f7604a.e(), 10, 10);
            }
            return new p(this.f7604a.e(), a2 - 1, 10);
        }
        int a3 = a(i, 7) - 8;
        return new p(i2, a3 / 11, a3 % 11);
    }

    private l d() throws FormatException {
        o oVar;
        while (i(this.f7605b.a())) {
            p c2 = c(this.f7605b.a());
            this.f7605b.b(c2.a());
            if (c2.f()) {
                if (c2.g()) {
                    oVar = new o(this.f7605b.a(), this.f7606c.toString());
                } else {
                    oVar = new o(this.f7605b.a(), this.f7606c.toString(), c2.c());
                }
                return new l(oVar, true);
            }
            this.f7606c.append(c2.b());
            if (c2.g()) {
                return new l(new o(this.f7605b.a(), this.f7606c.toString()), true);
            }
            this.f7606c.append(c2.c());
        }
        if (f(this.f7605b.a())) {
            this.f7605b.e();
            this.f7605b.a(4);
        }
        return new l(false);
    }

    private boolean e(int i) {
        int i2;
        if (i + 1 > this.f7604a.e()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f7604a.e(); i3++) {
            if (i3 == 2) {
                if (!this.f7604a.b(i + 2)) {
                    return false;
                }
            } else if (this.f7604a.b(i2)) {
                return false;
            }
        }
        return true;
    }

    private boolean f(int i) {
        int i2;
        if (i + 1 > this.f7604a.e()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f7604a.e(); i3++) {
            if (this.f7604a.b(i2)) {
                return false;
            }
        }
        return true;
    }

    private boolean g(int i) {
        int a2;
        if (i + 5 > this.f7604a.e()) {
            return false;
        }
        int a3 = a(i, 5);
        if (a3 < 5 || a3 >= 16) {
            return i + 6 <= this.f7604a.e() && (a2 = a(i, 6)) >= 16 && a2 < 63;
        }
        return true;
    }

    private boolean h(int i) {
        int a2;
        if (i + 5 > this.f7604a.e()) {
            return false;
        }
        int a3 = a(i, 5);
        if (a3 >= 5 && a3 < 16) {
            return true;
        }
        if (i + 7 > this.f7604a.e()) {
            return false;
        }
        int a4 = a(i, 7);
        if (a4 < 64 || a4 >= 116) {
            return i + 8 <= this.f7604a.e() && (a2 = a(i, 8)) >= 232 && a2 < 253;
        }
        return true;
    }

    private boolean i(int i) {
        if (i + 7 > this.f7604a.e()) {
            return i + 4 <= this.f7604a.e();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f7604a.b(i3);
            }
            if (this.f7604a.b(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(StringBuilder sb, int i) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            o a2 = a(i, str);
            String a3 = r.a(a2.b());
            if (a3 != null) {
                sb.append(a3);
            }
            if (a2.d()) {
                str = String.valueOf(a2.c());
            } else {
                str = null;
            }
            if (i == a2.a()) {
                return sb.toString();
            }
            i = a2.a();
        }
    }

    private l c() throws FormatException {
        while (h(this.f7605b.a())) {
            n b2 = b(this.f7605b.a());
            this.f7605b.b(b2.a());
            if (b2.c()) {
                return new l(new o(this.f7605b.a(), this.f7606c.toString()), true);
            }
            this.f7606c.append(b2.b());
        }
        if (d(this.f7605b.a())) {
            this.f7605b.a(3);
            this.f7605b.g();
        } else if (e(this.f7605b.a())) {
            if (this.f7605b.a() + 5 < this.f7604a.e()) {
                this.f7605b.a(5);
            } else {
                this.f7605b.b(this.f7604a.e());
            }
            this.f7605b.e();
        }
        return new l(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i, int i2) {
        return a(this.f7604a, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(a aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.b(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o a(int i, String str) throws FormatException {
        this.f7606c.setLength(0);
        if (str != null) {
            this.f7606c.append(str);
        }
        this.f7605b.b(i);
        o b2 = b();
        if (b2 == null || !b2.d()) {
            return new o(this.f7605b.a(), this.f7606c.toString());
        }
        return new o(this.f7605b.a(), this.f7606c.toString(), b2.c());
    }

    private n b(int i) throws FormatException {
        char c2;
        int a2 = a(i, 5);
        if (a2 == 15) {
            return new n(i + 5, Typography.dollar);
        }
        if (a2 >= 5 && a2 < 15) {
            return new n(i + 5, (char) ((a2 + 48) - 5));
        }
        int a3 = a(i, 7);
        if (a3 >= 64 && a3 < 90) {
            return new n(i + 7, (char) (a3 + 1));
        }
        if (a3 >= 90 && a3 < 116) {
            return new n(i + 7, (char) (a3 + 7));
        }
        switch (a(i, 8)) {
            case 232:
                c2 = '!';
                break;
            case RefreshEvent.GET_USER_INFO_EVENT /* 233 */:
                c2 = Typography.quote;
                break;
            case 234:
                c2 = '%';
                break;
            case 235:
                c2 = Typography.amp;
                break;
            case 236:
                c2 = '\'';
                break;
            case 237:
                c2 = '(';
                break;
            case 238:
                c2 = ')';
                break;
            case 239:
                c2 = '*';
                break;
            case p.x /* 240 */:
                c2 = '+';
                break;
            case 241:
                c2 = ',';
                break;
            case 242:
                c2 = '-';
                break;
            case 243:
                c2 = '.';
                break;
            case i.Y0 /* 244 */:
                c2 = '/';
                break;
            case 245:
                c2 = ':';
                break;
            case 246:
                c2 = ';';
                break;
            case 247:
                c2 = Typography.less;
                break;
            case 248:
                c2 = '=';
                break;
            case 249:
                c2 = Typography.greater;
                break;
            case m.f.f1745c /* 250 */:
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
        return new n(i + 8, c2);
    }

    private l a() {
        while (g(this.f7605b.a())) {
            n a2 = a(this.f7605b.a());
            this.f7605b.b(a2.a());
            if (a2.c()) {
                return new l(new o(this.f7605b.a(), this.f7606c.toString()), true);
            }
            this.f7606c.append(a2.b());
        }
        if (d(this.f7605b.a())) {
            this.f7605b.a(3);
            this.f7605b.g();
        } else if (e(this.f7605b.a())) {
            if (this.f7605b.a() + 5 < this.f7604a.e()) {
                this.f7605b.a(5);
            } else {
                this.f7605b.b(this.f7604a.e());
            }
            this.f7605b.f();
        }
        return new l(false);
    }

    private boolean d(int i) {
        int i2 = i + 3;
        if (i2 > this.f7604a.e()) {
            return false;
        }
        while (i < i2) {
            if (this.f7604a.b(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    private n a(int i) {
        char c2;
        int a2 = a(i, 5);
        if (a2 == 15) {
            return new n(i + 5, Typography.dollar);
        }
        if (a2 >= 5 && a2 < 15) {
            return new n(i + 5, (char) ((a2 + 48) - 5));
        }
        int a3 = a(i, 6);
        if (a3 >= 32 && a3 < 58) {
            return new n(i + 6, (char) (a3 + 33));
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
                c2 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(a3)));
        }
        return new n(i + 6, c2);
    }
}
