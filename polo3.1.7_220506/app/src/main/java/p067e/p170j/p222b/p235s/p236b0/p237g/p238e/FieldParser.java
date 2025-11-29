package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;

/* renamed from: e.j.b.s.b0.g.e.q */
/* loaded from: classes.dex */
public final class FieldParser {

    /* renamed from: a */
    public static final Object f16846a = new Object();

    /* renamed from: b */
    public static final Object[][] f16847b = {new Object[]{"00", 18}, new Object[]{"01", 14}, new Object[]{"02", 14}, new Object[]{"10", f16846a, 20}, new Object[]{"11", 6}, new Object[]{"12", 6}, new Object[]{"13", 6}, new Object[]{ConstantUtils.DEFAULT_CHARACTER_LIMIT, 6}, new Object[]{"17", 6}, new Object[]{"20", 2}, new Object[]{"21", f16846a, 20}, new Object[]{"22", f16846a, 29}, new Object[]{ConstantUtils.CAR_TIMES_30, f16846a, 8}, new Object[]{"37", f16846a, 8}, new Object[]{"90", f16846a, 30}, new Object[]{"91", f16846a, 30}, new Object[]{"92", f16846a, 30}, new Object[]{"93", f16846a, 30}, new Object[]{"94", f16846a, 30}, new Object[]{"95", f16846a, 30}, new Object[]{"96", f16846a, 30}, new Object[]{"97", f16846a, 30}, new Object[]{"98", f16846a, 30}, new Object[]{"99", f16846a, 30}};

    /* renamed from: c */
    public static final Object[][] f16848c = {new Object[]{"240", f16846a, 30}, new Object[]{"241", f16846a, 30}, new Object[]{"242", f16846a, 6}, new Object[]{"250", f16846a, 30}, new Object[]{"251", f16846a, 30}, new Object[]{"253", f16846a, 17}, new Object[]{"254", f16846a, 20}, new Object[]{"400", f16846a, 30}, new Object[]{"401", f16846a, 30}, new Object[]{"402", 17}, new Object[]{"403", f16846a, 30}, new Object[]{"410", 13}, new Object[]{"411", 13}, new Object[]{"412", 13}, new Object[]{"413", 13}, new Object[]{"414", 13}, new Object[]{"420", f16846a, 20}, new Object[]{"421", f16846a, 15}, new Object[]{"422", 3}, new Object[]{"423", f16846a, 15}, new Object[]{"424", 3}, new Object[]{"425", 3}, new Object[]{"426", 3}};

    /* renamed from: d */
    public static final Object[][] f16849d = {new Object[]{"310", 6}, new Object[]{"311", 6}, new Object[]{"312", 6}, new Object[]{"313", 6}, new Object[]{"314", 6}, new Object[]{"315", 6}, new Object[]{"316", 6}, new Object[]{"320", 6}, new Object[]{"321", 6}, new Object[]{"322", 6}, new Object[]{"323", 6}, new Object[]{"324", 6}, new Object[]{"325", 6}, new Object[]{"326", 6}, new Object[]{"327", 6}, new Object[]{"328", 6}, new Object[]{"329", 6}, new Object[]{"330", 6}, new Object[]{"331", 6}, new Object[]{"332", 6}, new Object[]{"333", 6}, new Object[]{"334", 6}, new Object[]{"335", 6}, new Object[]{"336", 6}, new Object[]{"340", 6}, new Object[]{"341", 6}, new Object[]{"342", 6}, new Object[]{"343", 6}, new Object[]{"344", 6}, new Object[]{"345", 6}, new Object[]{"346", 6}, new Object[]{"347", 6}, new Object[]{"348", 6}, new Object[]{"349", 6}, new Object[]{"350", 6}, new Object[]{"351", 6}, new Object[]{"352", 6}, new Object[]{"353", 6}, new Object[]{"354", 6}, new Object[]{"355", 6}, new Object[]{"356", 6}, new Object[]{"357", 6}, new Object[]{"360", 6}, new Object[]{"361", 6}, new Object[]{"362", 6}, new Object[]{"363", 6}, new Object[]{"364", 6}, new Object[]{"365", 6}, new Object[]{"366", 6}, new Object[]{"367", 6}, new Object[]{"368", 6}, new Object[]{"369", 6}, new Object[]{"390", f16846a, 15}, new Object[]{"391", f16846a, 18}, new Object[]{"392", f16846a, 15}, new Object[]{"393", f16846a, 18}, new Object[]{"703", f16846a, 30}};

    /* renamed from: e */
    public static final Object[][] f16850e = {new Object[]{"7001", 13}, new Object[]{"7002", f16846a, 30}, new Object[]{"7003", 10}, new Object[]{"8001", 14}, new Object[]{"8002", f16846a, 20}, new Object[]{"8003", f16846a, 30}, new Object[]{"8004", f16846a, 30}, new Object[]{"8005", 6}, new Object[]{"8006", 18}, new Object[]{"8007", f16846a, 30}, new Object[]{"8008", f16846a, 12}, new Object[]{"8018", 18}, new Object[]{"8020", f16846a, 25}, new Object[]{"8100", 6}, new Object[]{"8101", 10}, new Object[]{"8102", 2}, new Object[]{"8110", f16846a, 70}, new Object[]{"8200", f16846a, 70}};

    /* renamed from: a */
    public static String m5532a(String str) throws NotFoundException {
        Object[][] objArr;
        Object[][] objArr2;
        Object[][] objArr3;
        Object[][] objArr4;
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() >= 2) {
            String substring = str.substring(0, 2);
            for (Object[] objArr5 : f16847b) {
                if (objArr5[0].equals(substring)) {
                    if (objArr5[1] == f16846a) {
                        return m5531b(2, ((Integer) objArr5[2]).intValue(), str);
                    } else {
                        return m5533a(2, ((Integer) objArr5[1]).intValue(), str);
                    }
                }
            }
            if (str.length() >= 3) {
                String substring2 = str.substring(0, 3);
                for (Object[] objArr6 : f16848c) {
                    if (objArr6[0].equals(substring2)) {
                        if (objArr6[1] == f16846a) {
                            return m5531b(3, ((Integer) objArr6[2]).intValue(), str);
                        } else {
                            return m5533a(3, ((Integer) objArr6[1]).intValue(), str);
                        }
                    }
                }
                for (Object[] objArr7 : f16849d) {
                    if (objArr7[0].equals(substring2)) {
                        if (objArr7[1] == f16846a) {
                            return m5531b(4, ((Integer) objArr7[2]).intValue(), str);
                        } else {
                            return m5533a(4, ((Integer) objArr7[1]).intValue(), str);
                        }
                    }
                }
                if (str.length() >= 4) {
                    String substring3 = str.substring(0, 4);
                    for (Object[] objArr8 : f16850e) {
                        if (objArr8[0].equals(substring3)) {
                            if (objArr8[1] == f16846a) {
                                return m5531b(4, ((Integer) objArr8[2]).intValue(), str);
                            } else {
                                return m5533a(4, ((Integer) objArr8[1]).intValue(), str);
                            }
                        }
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    public static String m5531b(int i, int i2, String str) throws NotFoundException {
        String substring = str.substring(0, i);
        int i3 = i2 + i;
        if (str.length() < i3) {
            i3 = str.length();
        }
        String substring2 = str.substring(i, i3);
        String str2 = "(" + substring + ')' + substring2;
        String a = m5532a(str.substring(i3));
        if (a == null) {
            return str2;
        }
        return str2 + a;
    }

    /* renamed from: a */
    public static String m5533a(int i, int i2, String str) throws NotFoundException {
        if (str.length() >= i) {
            String substring = str.substring(0, i);
            int i3 = i2 + i;
            if (str.length() >= i3) {
                String substring2 = str.substring(i, i3);
                String str2 = "(" + substring + ')' + substring2;
                String a = m5532a(str.substring(i3));
                if (a == null) {
                    return str2;
                }
                return str2 + a;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
