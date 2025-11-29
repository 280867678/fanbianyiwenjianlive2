package com.google.zxing.p233d.p234a.p235a.p236a;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;
import kotlin.text.Typography;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.s */
/* loaded from: classes.dex */
public final class GeneralAppIdDecoder {

    /* renamed from: a */
    private final BitArray f23995a;

    /* renamed from: b */
    private final CurrentParsingState f23996b = new CurrentParsingState();

    /* renamed from: c */
    private final StringBuilder f23997c = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    public GeneralAppIdDecoder(BitArray aVar) {
        this.f23995a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m12954a(StringBuilder sb, int i) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            DecodedInformation a = m12956a(i, str);
            String a2 = FieldParser.m12961a(a.m12972a());
            if (a2 != null) {
                sb.append(a2);
            }
            if (a.m12971b()) {
                str = String.valueOf(a.m12970c());
            } else {
                str = null;
            }
            if (i == a.m12963g()) {
                return sb.toString();
            }
            i = a.m12963g();
        }
    }

    /* renamed from: a */
    private boolean m12958a(int i) {
        if (i + 7 > this.f23995a.m13137a()) {
            return i + 4 <= this.f23995a.m13137a();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f23995a.m13136a(i3);
            }
            if (this.f23995a.m13136a(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: b */
    private DecodedNumeric m12952b(int i) throws FormatException {
        int i2 = i + 7;
        if (i2 > this.f23995a.m13137a()) {
            int a = m12957a(i, 4);
            if (a == 0) {
                return new DecodedNumeric(this.f23995a.m13137a(), 10, 10);
            }
            return new DecodedNumeric(this.f23995a.m13137a(), a - 1, 10);
        }
        int a2 = m12957a(i, 7) - 8;
        return new DecodedNumeric(i2, a2 / 11, a2 % 11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m12957a(int i, int i2) {
        return m12955a(this.f23995a, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m12955a(BitArray aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.m13136a(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DecodedInformation m12956a(int i, String str) throws FormatException {
        this.f23997c.setLength(0);
        if (str != null) {
            this.f23997c.append(str);
        }
        this.f23996b.m12982a(i);
        DecodedInformation a = m12959a();
        if (a == null || !a.m12971b()) {
            return new DecodedInformation(this.f23996b.m12983a(), this.f23997c.toString());
        }
        return new DecodedInformation(this.f23996b.m12983a(), this.f23997c.toString(), a.m12970c());
    }

    /* renamed from: a */
    private DecodedInformation m12959a() throws FormatException {
        boolean z;
        BlockParsedResult lVar;
        do {
            int a = this.f23996b.m12983a();
            if (this.f23996b.m12981b()) {
                lVar = m12949d();
                z = lVar.m12984b();
            } else if (this.f23996b.m12978d()) {
                lVar = m12951c();
                z = lVar.m12984b();
            } else {
                lVar = m12953b();
                z = lVar.m12984b();
            }
            if (!(a != this.f23996b.m12983a()) && !z) {
                break;
            }
        } while (!z);
        return lVar.m12985a();
    }

    /* renamed from: b */
    private BlockParsedResult m12953b() throws FormatException {
        DecodedInformation oVar;
        while (m12958a(this.f23996b.m12983a())) {
            DecodedNumeric b = m12952b(this.f23996b.m12983a());
            this.f23996b.m12982a(b.m12963g());
            if (b.m12966d()) {
                if (b.m12965e()) {
                    oVar = new DecodedInformation(this.f23996b.m12983a(), this.f23997c.toString());
                } else {
                    oVar = new DecodedInformation(this.f23996b.m12983a(), this.f23997c.toString(), b.m12968b());
                }
                return new BlockParsedResult(oVar, true);
            }
            this.f23997c.append(b.m12969a());
            if (b.m12965e()) {
                return new BlockParsedResult(new DecodedInformation(this.f23996b.m12983a(), this.f23997c.toString()), true);
            }
            this.f23997c.append(b.m12968b());
        }
        if (m12943i(this.f23996b.m12983a())) {
            this.f23996b.m12976f();
            this.f23996b.m12980b(4);
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: c */
    private BlockParsedResult m12951c() throws FormatException {
        while (m12950c(this.f23996b.m12983a())) {
            DecodedChar d = m12948d(this.f23996b.m12983a());
            this.f23996b.m12982a(d.m12963g());
            if (d.m12973b()) {
                return new BlockParsedResult(new DecodedInformation(this.f23996b.m12983a(), this.f23997c.toString()), true);
            }
            this.f23997c.append(d.m12974a());
        }
        if (m12944h(this.f23996b.m12983a())) {
            this.f23996b.m12980b(3);
            this.f23996b.m12977e();
        } else if (m12945g(this.f23996b.m12983a())) {
            if (this.f23996b.m12983a() + 5 < this.f23995a.m13137a()) {
                this.f23996b.m12980b(5);
            } else {
                this.f23996b.m12982a(this.f23995a.m13137a());
            }
            this.f23996b.m12976f();
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: d */
    private BlockParsedResult m12949d() {
        while (m12947e(this.f23996b.m12983a())) {
            DecodedChar f = m12946f(this.f23996b.m12983a());
            this.f23996b.m12982a(f.m12963g());
            if (f.m12973b()) {
                return new BlockParsedResult(new DecodedInformation(this.f23996b.m12983a(), this.f23997c.toString()), true);
            }
            this.f23997c.append(f.m12974a());
        }
        if (m12944h(this.f23996b.m12983a())) {
            this.f23996b.m12980b(3);
            this.f23996b.m12977e();
        } else if (m12945g(this.f23996b.m12983a())) {
            if (this.f23996b.m12983a() + 5 < this.f23995a.m13137a()) {
                this.f23996b.m12980b(5);
            } else {
                this.f23996b.m12982a(this.f23995a.m13137a());
            }
            this.f23996b.m12975g();
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: c */
    private boolean m12950c(int i) {
        int a;
        if (i + 5 > this.f23995a.m13137a()) {
            return false;
        }
        int a2 = m12957a(i, 5);
        if (a2 >= 5 && a2 < 16) {
            return true;
        }
        if (i + 7 > this.f23995a.m13137a()) {
            return false;
        }
        int a3 = m12957a(i, 7);
        if (a3 < 64 || a3 >= 116) {
            return i + 8 <= this.f23995a.m13137a() && (a = m12957a(i, 8)) >= 232 && a < 253;
        }
        return true;
    }

    /* renamed from: d */
    private DecodedChar m12948d(int i) throws FormatException {
        char c;
        int a = m12957a(i, 5);
        if (a == 15) {
            return new DecodedChar(i + 5, Typography.dollar);
        }
        if (a >= 5 && a < 15) {
            return new DecodedChar(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m12957a(i, 7);
        if (a2 >= 64 && a2 < 90) {
            return new DecodedChar(i + 7, (char) (a2 + 1));
        }
        if (a2 >= 90 && a2 < 116) {
            return new DecodedChar(i + 7, (char) (a2 + 7));
        }
        switch (m12957a(i, 8)) {
            case 232:
                c = '!';
                break;
            case 233:
                c = Typography.quote;
                break;
            case 234:
                c = '%';
                break;
            case 235:
                c = Typography.amp;
                break;
            case 236:
                c = '\'';
                break;
            case 237:
                c = '(';
                break;
            case 238:
                c = ')';
                break;
            case 239:
                c = '*';
                break;
            case PsExtractor.f15103i /* 240 */:
                c = '+';
                break;
            case 241:
                c = ',';
                break;
            case 242:
                c = '-';
                break;
            case 243:
                c = '.';
                break;
            case IjkMediaMeta.f34439aQ /* 244 */:
                c = '/';
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = Typography.less;
                break;
            case 248:
                c = '=';
                break;
            case 249:
                c = Typography.greater;
                break;
            case ItemTouchHelper.AbstractC0891a.f6705b /* 250 */:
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

    /* renamed from: e */
    private boolean m12947e(int i) {
        int a;
        if (i + 5 > this.f23995a.m13137a()) {
            return false;
        }
        int a2 = m12957a(i, 5);
        if (a2 < 5 || a2 >= 16) {
            return i + 6 <= this.f23995a.m13137a() && (a = m12957a(i, 6)) >= 16 && a < 63;
        }
        return true;
    }

    /* renamed from: f */
    private DecodedChar m12946f(int i) {
        char c;
        int a = m12957a(i, 5);
        if (a == 15) {
            return new DecodedChar(i + 5, Typography.dollar);
        }
        if (a >= 5 && a < 15) {
            return new DecodedChar(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m12957a(i, 6);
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
                c = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: ".concat(String.valueOf(a2)));
        }
        return new DecodedChar(i + 6, c);
    }

    /* renamed from: g */
    private boolean m12945g(int i) {
        int i2;
        if (i + 1 > this.f23995a.m13137a()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f23995a.m13137a(); i3++) {
            if (i3 == 2) {
                if (!this.f23995a.m13136a(i + 2)) {
                    return false;
                }
            } else if (this.f23995a.m13136a(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    private boolean m12944h(int i) {
        int i2 = i + 3;
        if (i2 > this.f23995a.m13137a()) {
            return false;
        }
        while (i < i2) {
            if (this.f23995a.m13136a(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: i */
    private boolean m12943i(int i) {
        int i2;
        if (i + 1 > this.f23995a.m13137a()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f23995a.m13137a(); i3++) {
            if (this.f23995a.m13136a(i2)) {
                return false;
            }
        }
        return true;
    }
}
