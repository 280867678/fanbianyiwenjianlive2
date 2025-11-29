package com.google.zxing.p253d.p254a.p255a.p256a;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;
import com.niming.weipa.model.RefreshEvent;
import kotlin.text.Typography;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.d.a.a.a.s */
/* loaded from: classes2.dex */
public final class GeneralAppIdDecoder {

    /* renamed from: a */
    private final BitArray f26021a;

    /* renamed from: b */
    private final CurrentParsingState f26022b = new CurrentParsingState();

    /* renamed from: c */
    private final StringBuilder f26023c = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    public GeneralAppIdDecoder(BitArray aVar) {
        this.f26021a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m15539a(StringBuilder sb, int i) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            DecodedInformation a = m15541a(i, str);
            String a2 = FieldParser.m15546a(a.m15557a());
            if (a2 != null) {
                sb.append(a2);
            }
            if (a.m15556b()) {
                str = String.valueOf(a.m15555c());
            } else {
                str = null;
            }
            if (i == a.m15548g()) {
                return sb.toString();
            }
            i = a.m15548g();
        }
    }

    /* renamed from: a */
    private boolean m15543a(int i) {
        if (i + 7 > this.f26021a.m15722a()) {
            return i + 4 <= this.f26021a.m15722a();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 >= i3) {
                return this.f26021a.m15721a(i3);
            }
            if (this.f26021a.m15721a(i2)) {
                return true;
            }
            i2++;
        }
    }

    /* renamed from: b */
    private DecodedNumeric m15537b(int i) throws FormatException {
        int i2 = i + 7;
        if (i2 > this.f26021a.m15722a()) {
            int a = m15542a(i, 4);
            if (a == 0) {
                return new DecodedNumeric(this.f26021a.m15722a(), 10, 10);
            }
            return new DecodedNumeric(this.f26021a.m15722a(), a - 1, 10);
        }
        int a2 = m15542a(i, 7) - 8;
        return new DecodedNumeric(i2, a2 / 11, a2 % 11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15542a(int i, int i2) {
        return m15540a(this.f26021a, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m15540a(BitArray aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.m15721a(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public DecodedInformation m15541a(int i, String str) throws FormatException {
        this.f26023c.setLength(0);
        if (str != null) {
            this.f26023c.append(str);
        }
        this.f26022b.m15567a(i);
        DecodedInformation a = m15544a();
        if (a == null || !a.m15556b()) {
            return new DecodedInformation(this.f26022b.m15568a(), this.f26023c.toString());
        }
        return new DecodedInformation(this.f26022b.m15568a(), this.f26023c.toString(), a.m15555c());
    }

    /* renamed from: a */
    private DecodedInformation m15544a() throws FormatException {
        boolean z;
        BlockParsedResult lVar;
        do {
            int a = this.f26022b.m15568a();
            if (this.f26022b.m15566b()) {
                lVar = m15534d();
                z = lVar.m15569b();
            } else if (this.f26022b.m15563d()) {
                lVar = m15536c();
                z = lVar.m15569b();
            } else {
                lVar = m15538b();
                z = lVar.m15569b();
            }
            if (!(a != this.f26022b.m15568a()) && !z) {
                break;
            }
        } while (!z);
        return lVar.m15570a();
    }

    /* renamed from: b */
    private BlockParsedResult m15538b() throws FormatException {
        DecodedInformation oVar;
        while (m15543a(this.f26022b.m15568a())) {
            DecodedNumeric b = m15537b(this.f26022b.m15568a());
            this.f26022b.m15567a(b.m15548g());
            if (b.m15551d()) {
                if (b.m15550e()) {
                    oVar = new DecodedInformation(this.f26022b.m15568a(), this.f26023c.toString());
                } else {
                    oVar = new DecodedInformation(this.f26022b.m15568a(), this.f26023c.toString(), b.m15553b());
                }
                return new BlockParsedResult(oVar, true);
            }
            this.f26023c.append(b.m15554a());
            if (b.m15550e()) {
                return new BlockParsedResult(new DecodedInformation(this.f26022b.m15568a(), this.f26023c.toString()), true);
            }
            this.f26023c.append(b.m15553b());
        }
        if (m15528i(this.f26022b.m15568a())) {
            this.f26022b.m15561f();
            this.f26022b.m15565b(4);
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: c */
    private BlockParsedResult m15536c() throws FormatException {
        while (m15535c(this.f26022b.m15568a())) {
            DecodedChar d = m15533d(this.f26022b.m15568a());
            this.f26022b.m15567a(d.m15548g());
            if (d.m15558b()) {
                return new BlockParsedResult(new DecodedInformation(this.f26022b.m15568a(), this.f26023c.toString()), true);
            }
            this.f26023c.append(d.m15559a());
        }
        if (m15529h(this.f26022b.m15568a())) {
            this.f26022b.m15565b(3);
            this.f26022b.m15562e();
        } else if (m15530g(this.f26022b.m15568a())) {
            if (this.f26022b.m15568a() + 5 < this.f26021a.m15722a()) {
                this.f26022b.m15565b(5);
            } else {
                this.f26022b.m15567a(this.f26021a.m15722a());
            }
            this.f26022b.m15561f();
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: d */
    private BlockParsedResult m15534d() {
        while (m15532e(this.f26022b.m15568a())) {
            DecodedChar f = m15531f(this.f26022b.m15568a());
            this.f26022b.m15567a(f.m15548g());
            if (f.m15558b()) {
                return new BlockParsedResult(new DecodedInformation(this.f26022b.m15568a(), this.f26023c.toString()), true);
            }
            this.f26023c.append(f.m15559a());
        }
        if (m15529h(this.f26022b.m15568a())) {
            this.f26022b.m15565b(3);
            this.f26022b.m15562e();
        } else if (m15530g(this.f26022b.m15568a())) {
            if (this.f26022b.m15568a() + 5 < this.f26021a.m15722a()) {
                this.f26022b.m15565b(5);
            } else {
                this.f26022b.m15567a(this.f26021a.m15722a());
            }
            this.f26022b.m15560g();
        }
        return new BlockParsedResult(false);
    }

    /* renamed from: c */
    private boolean m15535c(int i) {
        int a;
        if (i + 5 > this.f26021a.m15722a()) {
            return false;
        }
        int a2 = m15542a(i, 5);
        if (a2 >= 5 && a2 < 16) {
            return true;
        }
        if (i + 7 > this.f26021a.m15722a()) {
            return false;
        }
        int a3 = m15542a(i, 7);
        if (a3 < 64 || a3 >= 116) {
            return i + 8 <= this.f26021a.m15722a() && (a = m15542a(i, 8)) >= 232 && a < 253;
        }
        return true;
    }

    /* renamed from: d */
    private DecodedChar m15533d(int i) throws FormatException {
        char c;
        int a = m15542a(i, 5);
        if (a == 15) {
            return new DecodedChar(i + 5, Typography.dollar);
        }
        if (a >= 5 && a < 15) {
            return new DecodedChar(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m15542a(i, 7);
        if (a2 >= 64 && a2 < 90) {
            return new DecodedChar(i + 7, (char) (a2 + 1));
        }
        if (a2 >= 90 && a2 < 116) {
            return new DecodedChar(i + 7, (char) (a2 + 7));
        }
        switch (m15542a(i, 8)) {
            case 232:
                c = '!';
                break;
            case RefreshEvent.GET_USER_INFO_EVENT /* 233 */:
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
            case PsExtractor.f17129i /* 240 */:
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
            case IjkMediaMeta.f37957aQ /* 244 */:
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
            case ItemTouchHelper.AbstractC1034a.f7994b /* 250 */:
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
    private boolean m15532e(int i) {
        int a;
        if (i + 5 > this.f26021a.m15722a()) {
            return false;
        }
        int a2 = m15542a(i, 5);
        if (a2 < 5 || a2 >= 16) {
            return i + 6 <= this.f26021a.m15722a() && (a = m15542a(i, 6)) >= 16 && a < 63;
        }
        return true;
    }

    /* renamed from: f */
    private DecodedChar m15531f(int i) {
        char c;
        int a = m15542a(i, 5);
        if (a == 15) {
            return new DecodedChar(i + 5, Typography.dollar);
        }
        if (a >= 5 && a < 15) {
            return new DecodedChar(i + 5, (char) ((a + 48) - 5));
        }
        int a2 = m15542a(i, 6);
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
    private boolean m15530g(int i) {
        int i2;
        if (i + 1 > this.f26021a.m15722a()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.f26021a.m15722a(); i3++) {
            if (i3 == 2) {
                if (!this.f26021a.m15721a(i + 2)) {
                    return false;
                }
            } else if (this.f26021a.m15721a(i2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    private boolean m15529h(int i) {
        int i2 = i + 3;
        if (i2 > this.f26021a.m15722a()) {
            return false;
        }
        while (i < i2) {
            if (this.f26021a.m15721a(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: i */
    private boolean m15528i(int i) {
        int i2;
        if (i + 1 > this.f26021a.m15722a()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.f26021a.m15722a(); i3++) {
            if (this.f26021a.m15721a(i2)) {
                return false;
            }
        }
        return true;
    }
}
