package com.google.zxing.oned.rss.expanded.decoders;

import com.fasterxml.jackson.core.C4781d;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;
import com.tencent.smtt.sdk.TbsListener;
import kotlin.text.C19749ac;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.r */
/* loaded from: classes4.dex */
public final class C7162r {

    /* renamed from: a */
    private final C7057a f23582a;

    /* renamed from: b */
    private final CurrentParsingState f23583b = new CurrentParsingState();

    /* renamed from: c */
    private final StringBuilder f23584c = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7162r(C7057a aVar) {
        this.f23582a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m46394a(StringBuilder sb, int i) throws NotFoundException, FormatException {
        String str;
        String str2 = null;
        while (true) {
            C7158n a = m46396a(i, str2);
            String a2 = C7161q.m46401a(a.m46411a());
            if (a2 != null) {
                sb.append(a2);
            }
            if (a.m46410b()) {
                str = String.valueOf(a.m46409c());
            } else {
                str = null;
            }
            if (i == a.m46403f()) {
                return sb.toString();
            }
            i = a.m46403f();
            str2 = str;
        }
    }

    /* renamed from: a */
    private boolean m46398a(int i) {
        if (i + 7 > this.f23582a.m46826a()) {
            return i + 4 <= this.f23582a.m46826a();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f23582a.m46825a(i3);
            }
            if (this.f23582a.m46825a(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: b */
    private C7159o m46392b(int i) throws FormatException {
        int i2 = i + 7;
        if (i2 > this.f23582a.m46826a()) {
            int a = m46397a(i, 4);
            if (a == 0) {
                return new C7159o(this.f23582a.m46826a(), 10, 10);
            }
            return new C7159o(this.f23582a.m46826a(), a - 1, 10);
        }
        int a2 = m46397a(i, 7) - 8;
        return new C7159o(i2, a2 / 11, a2 % 11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46397a(int i, int i2) {
        return m46395a(this.f23582a, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m46395a(C7057a aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.m46825a(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7158n m46396a(int i, String str) throws FormatException {
        this.f23584c.setLength(0);
        if (str != null) {
            this.f23584c.append(str);
        }
        this.f23583b.m46434a(i);
        C7158n a = m46399a();
        if (a == null || !a.m46410b()) {
            return new C7158n(this.f23583b.m46435a(), this.f23584c.toString());
        }
        return new C7158n(this.f23583b.m46435a(), this.f23584c.toString(), a.m46409c());
    }

    /* renamed from: a */
    private C7158n m46399a() throws FormatException {
        boolean z;
        C7156l lVar;
        do {
            int a = this.f23583b.m46435a();
            if (this.f23583b.m46433b()) {
                lVar = m46389d();
                z = lVar.m46414b();
            } else if (this.f23583b.m46430d()) {
                lVar = m46391c();
                z = lVar.m46414b();
            } else {
                lVar = m46393b();
                z = lVar.m46414b();
            }
            if (!(a != this.f23583b.m46435a()) && !z) {
                break;
            }
        } while (!z);
        return lVar.m46415a();
    }

    /* renamed from: b */
    private C7156l m46393b() throws FormatException {
        C7158n nVar;
        while (m46398a(this.f23583b.m46435a())) {
            C7159o b = m46392b(this.f23583b.m46435a());
            this.f23583b.m46434a(b.m46403f());
            if (b.m46405d()) {
                if (b.m46404e()) {
                    nVar = new C7158n(this.f23583b.m46435a(), this.f23584c.toString());
                } else {
                    nVar = new C7158n(this.f23583b.m46435a(), this.f23584c.toString(), b.m46407b());
                }
                return new C7156l(nVar, true);
            }
            this.f23584c.append(b.m46408a());
            if (b.m46404e()) {
                return new C7156l(new C7158n(this.f23583b.m46435a(), this.f23584c.toString()), true);
            }
            this.f23584c.append(b.m46407b());
        }
        if (m46383i(this.f23583b.m46435a())) {
            this.f23583b.m46428f();
            this.f23583b.m46432b(4);
        }
        return new C7156l(false);
    }

    /* renamed from: c */
    private C7156l m46391c() throws FormatException {
        while (m46390c(this.f23583b.m46435a())) {
            C7157m d = m46388d(this.f23583b.m46435a());
            this.f23583b.m46434a(d.m46403f());
            if (d.m46412b()) {
                return new C7156l(new C7158n(this.f23583b.m46435a(), this.f23584c.toString()), true);
            }
            this.f23584c.append(d.m46413a());
        }
        if (m46384h(this.f23583b.m46435a())) {
            this.f23583b.m46432b(3);
            this.f23583b.m46429e();
        } else if (m46385g(this.f23583b.m46435a())) {
            if (this.f23583b.m46435a() + 5 < this.f23582a.m46826a()) {
                this.f23583b.m46432b(5);
            } else {
                this.f23583b.m46434a(this.f23582a.m46826a());
            }
            this.f23583b.m46428f();
        }
        return new C7156l(false);
    }

    /* renamed from: d */
    private C7156l m46389d() {
        while (m46387e(this.f23583b.m46435a())) {
            C7157m f = m46386f(this.f23583b.m46435a());
            this.f23583b.m46434a(f.m46403f());
            if (f.m46412b()) {
                return new C7156l(new C7158n(this.f23583b.m46435a(), this.f23584c.toString()), true);
            }
            this.f23584c.append(f.m46413a());
        }
        if (m46384h(this.f23583b.m46435a())) {
            this.f23583b.m46432b(3);
            this.f23583b.m46429e();
        } else if (m46385g(this.f23583b.m46435a())) {
            if (this.f23583b.m46435a() + 5 < this.f23582a.m46826a()) {
                this.f23583b.m46432b(5);
            } else {
                this.f23583b.m46434a(this.f23582a.m46826a());
            }
            this.f23583b.m46427g();
        }
        return new C7156l(false);
    }

    /* renamed from: c */
    private boolean m46390c(int i) {
        int a;
        if (i + 5 > this.f23582a.m46826a()) {
            return false;
        }
        int a2 = m46397a(i, 5);
        if (a2 >= 5 && a2 < 16) {
            return true;
        }
        if (i + 7 > this.f23582a.m46826a()) {
            return false;
        }
        int a3 = m46397a(i, 7);
        if (a3 < 64 || a3 >= 116) {
            return i + 8 <= this.f23582a.m46826a() && (a = m46397a(i, 8)) >= 232 && a < 253;
        }
        return true;
    }

    /* renamed from: d */
    private C7157m m46388d(int i) throws FormatException {
        char c;
        int a = m46397a(i, 5);
        if (a == 15) {
            return new C7157m(i + 5, C19749ac.f60352b);
        }
        if (a >= 5 && a < 15) {
            return new C7157m(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m46397a(i, 7);
        if (a2 >= 64 && a2 < 90) {
            return new C7157m(i + 7, (char) (a2 + 1));
        }
        if (a2 >= 90 && a2 < 116) {
            return new C7157m(i + 7, (char) (a2 + 7));
        }
        switch (m46397a(i, 8)) {
            case TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK /* 232 */:
                c = '!';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS /* 233 */:
                c = C19749ac.f60351a;
                break;
            case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS /* 234 */:
                c = '%';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL /* 235 */:
                c = C19749ac.f60353c;
                break;
            case TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS /* 236 */:
                c = '\'';
                break;
            case TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS /* 237 */:
                c = '(';
                break;
            case TbsListener.ErrorCode.TPATCH_FAIL /* 238 */:
                c = ')';
                break;
            case TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL /* 239 */:
                c = '*';
                break;
            case 240:
                c = '+';
                break;
            case TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID /* 241 */:
                c = ',';
                break;
            case TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION /* 242 */:
                c = '-';
                break;
            case 243:
                c = '.';
                break;
            case 244:
                c = C4781d.f14060a;
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = C19749ac.f60354d;
                break;
            case 248:
                c = '=';
                break;
            case 249:
                c = C19749ac.f60355e;
                break;
            case 250:
                c = '?';
                break;
            case 251:
                c = '_';
                break;
            case 252:
                c = ' ';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        return new C7157m(i + 8, c);
    }

    /* renamed from: e */
    private boolean m46387e(int i) {
        int a;
        if (i + 5 > this.f23582a.m46826a()) {
            return false;
        }
        int a2 = m46397a(i, 5);
        if (a2 < 5 || a2 >= 16) {
            return i + 6 <= this.f23582a.m46826a() && (a = m46397a(i, 6)) >= 16 && a < 63;
        }
        return true;
    }

    /* renamed from: f */
    private C7157m m46386f(int i) {
        char c;
        int a = m46397a(i, 5);
        if (a == 15) {
            return new C7157m(i + 5, C19749ac.f60352b);
        }
        if (a >= 5 && a < 15) {
            return new C7157m(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m46397a(i, 6);
        if (a2 >= 32 && a2 < 58) {
            return new C7157m(i + 6, (char) (a2 + 33));
        }
        switch (a2) {
            case 58:
                c = '*';
                break;
            case 59:
                c = ',';
                break;
            case 60:
                c = '-';
                break;
            case 61:
                c = '.';
                break;
            case 62:
                c = C4781d.f14060a;
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(a2)));
        }
        return new C7157m(i + 6, c);
    }

    /* renamed from: g */
    private boolean m46385g(int i) {
        int i2;
        if (i + 1 > this.f23582a.m46826a()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f23582a.m46826a(); i3++) {
            if (i3 == 2) {
                if (!this.f23582a.m46825a(i + 2)) {
                    return false;
                }
            } else if (this.f23582a.m46825a(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    private boolean m46384h(int i) {
        int i2 = i + 3;
        if (i2 > this.f23582a.m46826a()) {
            return false;
        }
        while (i < i2) {
            if (this.f23582a.m46825a(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: i */
    private boolean m46383i(int i) {
        int i2;
        if (i + 1 > this.f23582a.m46826a()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f23582a.m46826a(); i3++) {
            if (this.f23582a.m46825a(i2)) {
                return false;
            }
        }
        return true;
    }
}
