package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.sdk.TbsListener;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.b0.g.e.r */
/* loaded from: classes.dex */
public final class GeneralAppIdDecoder {

    /* renamed from: a */
    public final BitArray f16851a;

    /* renamed from: b */
    public final CurrentParsingState f16852b = new CurrentParsingState();

    /* renamed from: c */
    public final StringBuilder f16853c = new StringBuilder();

    public GeneralAppIdDecoder(BitArray aVar) {
        this.f16851a = aVar;
    }

    /* renamed from: a */
    public String m5525a(StringBuilder sb, int i) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            DecodedInformation a = m5527a(i, str);
            String a2 = FieldParser.m5532a(a.m5541b());
            if (a2 != null) {
                sb.append(a2);
            }
            if (a.m5539d()) {
                str = String.valueOf(a.m5540c());
            } else {
                str = null;
            }
            if (i == a.m5534a()) {
                return sb.toString();
            }
            i = a.m5534a();
        }
    }

    /* renamed from: b */
    public final DecodedInformation m5524b() throws FormatException {
        boolean z;
        BlockParsedResult lVar;
        do {
            int a = this.f16852b.m18823a();
            if (this.f16852b.m18821b()) {
                lVar = m5530a();
                z = lVar.m5544b();
            } else if (this.f16852b.m18819c()) {
                lVar = m5522c();
                z = lVar.m5544b();
            } else {
                lVar = m5520d();
                z = lVar.m5544b();
            }
            if (!(a != this.f16852b.m18823a()) && !z) {
                break;
            }
        } while (!z);
        return lVar.m5545a();
    }

    /* renamed from: c */
    public final DecodedNumeric m5521c(int i) throws FormatException {
        int i2 = i + 7;
        if (i2 > this.f16851a.m5830c()) {
            int a = m5528a(i, 4);
            if (a == 0) {
                return new DecodedNumeric(this.f16851a.m5830c(), 10, 10);
            }
            return new DecodedNumeric(this.f16851a.m5830c(), a - 1, 10);
        }
        int a2 = m5528a(i, 7) - 8;
        return new DecodedNumeric(i2, a2 / 11, a2 % 11);
    }

    /* renamed from: d */
    public final BlockParsedResult m5520d() throws FormatException {
        DecodedInformation nVar;
        while (m5514i(this.f16852b.m18823a())) {
            DecodedNumeric c = m5521c(this.f16852b.m18823a());
            this.f16852b.m18820b(c.m5534a());
            if (c.m5536d()) {
                if (c.m5535e()) {
                    nVar = new DecodedInformation(this.f16852b.m18823a(), this.f16853c.toString());
                } else {
                    nVar = new DecodedInformation(this.f16852b.m18823a(), this.f16853c.toString(), c.m5537c());
                }
                return new BlockParsedResult(nVar, true);
            }
            this.f16853c.append(c.m5538b());
            if (c.m5535e()) {
                return new BlockParsedResult(new DecodedInformation(this.f16852b.m18823a(), this.f16853c.toString()), true);
            }
            this.f16853c.append(c.m5537c());
        }
        if (m5517f(this.f16852b.m18823a())) {
            this.f16852b.m18818d();
            this.f16852b.m18822a(4);
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: e */
    public final boolean m5518e(int i) {
        int i2;
        if (i + 1 > this.f16851a.m5830c()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f16851a.m5830c(); i3++) {
            if (i3 == 2) {
                if (!this.f16851a.m5833b(i + 2)) {
                    return false;
                }
            } else if (this.f16851a.m5833b(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final boolean m5517f(int i) {
        int i2;
        if (i + 1 > this.f16851a.m5830c()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f16851a.m5830c(); i3++) {
            if (this.f16851a.m5833b(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m5516g(int i) {
        int a;
        if (i + 5 > this.f16851a.m5830c()) {
            return false;
        }
        int a2 = m5528a(i, 5);
        if (a2 < 5 || a2 >= 16) {
            return i + 6 <= this.f16851a.m5830c() && (a = m5528a(i, 6)) >= 16 && a < 63;
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m5515h(int i) {
        int a;
        if (i + 5 > this.f16851a.m5830c()) {
            return false;
        }
        int a2 = m5528a(i, 5);
        if (a2 >= 5 && a2 < 16) {
            return true;
        }
        if (i + 7 > this.f16851a.m5830c()) {
            return false;
        }
        int a3 = m5528a(i, 7);
        if (a3 < 64 || a3 >= 116) {
            return i + 8 <= this.f16851a.m5830c() && (a = m5528a(i, 8)) >= 232 && a < 253;
        }
        return true;
    }

    /* renamed from: i */
    public final boolean m5514i(int i) {
        if (i + 7 > this.f16851a.m5830c()) {
            return i + 4 <= this.f16851a.m5830c();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f16851a.m5833b(i3);
            }
            if (this.f16851a.m5833b(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: a */
    public int m5528a(int i, int i2) {
        return m5526a(this.f16851a, i, i2);
    }

    /* renamed from: c */
    public final BlockParsedResult m5522c() throws FormatException {
        while (m5515h(this.f16852b.m18823a())) {
            DecodedChar b = m5523b(this.f16852b.m18823a());
            this.f16852b.m18820b(b.m5534a());
            if (b.m5542c()) {
                return new BlockParsedResult(new DecodedInformation(this.f16852b.m18823a(), this.f16853c.toString()), true);
            }
            this.f16853c.append(b.m5543b());
        }
        if (m5519d(this.f16852b.m18823a())) {
            this.f16852b.m18822a(3);
            this.f16852b.m18816f();
        } else if (m5518e(this.f16852b.m18823a())) {
            if (this.f16852b.m18823a() + 5 < this.f16851a.m5830c()) {
                this.f16852b.m18822a(5);
            } else {
                this.f16852b.m18820b(this.f16851a.m5830c());
            }
            this.f16852b.m18818d();
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: a */
    public static int m5526a(BitArray aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.m5833b(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* renamed from: a */
    public DecodedInformation m5527a(int i, String str) throws FormatException {
        this.f16853c.setLength(0);
        if (str != null) {
            this.f16853c.append(str);
        }
        this.f16852b.m18820b(i);
        DecodedInformation b = m5524b();
        if (b == null || !b.m5539d()) {
            return new DecodedInformation(this.f16852b.m18823a(), this.f16853c.toString());
        }
        return new DecodedInformation(this.f16852b.m18823a(), this.f16853c.toString(), b.m5540c());
    }

    /* renamed from: b */
    public final DecodedChar m5523b(int i) throws FormatException {
        char c;
        int a = m5528a(i, 5);
        if (a == 15) {
            return new DecodedChar(i + 5, '$');
        }
        if (a >= 5 && a < 15) {
            return new DecodedChar(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m5528a(i, 7);
        if (a2 >= 64 && a2 < 90) {
            return new DecodedChar(i + 7, (char) (a2 + 1));
        }
        if (a2 >= 90 && a2 < 116) {
            return new DecodedChar(i + 7, (char) (a2 + 7));
        }
        switch (m5528a(i, 8)) {
            case TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK /* 232 */:
                c = '!';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS /* 233 */:
                c = '\"';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS /* 234 */:
                c = '%';
                break;
            case TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL /* 235 */:
                c = '&';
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
                c = IOUtils.DIR_SEPARATOR_UNIX;
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = '<';
                break;
            case 248:
                c = '=';
                break;
            case GifHeaderParser.LABEL_GRAPHIC_CONTROL_EXTENSION /* 249 */:
                c = '>';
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
        return new DecodedChar(i + 8, c);
    }

    /* renamed from: a */
    public final BlockParsedResult m5530a() {
        while (m5516g(this.f16852b.m18823a())) {
            DecodedChar a = m5529a(this.f16852b.m18823a());
            this.f16852b.m18820b(a.m5534a());
            if (a.m5542c()) {
                return new BlockParsedResult(new DecodedInformation(this.f16852b.m18823a(), this.f16853c.toString()), true);
            }
            this.f16853c.append(a.m5543b());
        }
        if (m5519d(this.f16852b.m18823a())) {
            this.f16852b.m18822a(3);
            this.f16852b.m18816f();
        } else if (m5518e(this.f16852b.m18823a())) {
            if (this.f16852b.m18823a() + 5 < this.f16851a.m5830c()) {
                this.f16852b.m18822a(5);
            } else {
                this.f16852b.m18820b(this.f16851a.m5830c());
            }
            this.f16852b.m18817e();
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: d */
    public final boolean m5519d(int i) {
        int i2 = i + 3;
        if (i2 > this.f16851a.m5830c()) {
            return false;
        }
        while (i < i2) {
            if (this.f16851a.m5833b(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: a */
    public final DecodedChar m5529a(int i) {
        char c;
        int a = m5528a(i, 5);
        if (a == 15) {
            return new DecodedChar(i + 5, '$');
        }
        if (a >= 5 && a < 15) {
            return new DecodedChar(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m5528a(i, 6);
        if (a2 >= 32 && a2 < 58) {
            return new DecodedChar(i + 6, (char) (a2 + 33));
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
                c = IOUtils.DIR_SEPARATOR_UNIX;
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(a2)));
        }
        return new DecodedChar(i + 6, c);
    }
}
