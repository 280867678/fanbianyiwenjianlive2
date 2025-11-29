package e.j.b.s.b0.g.e;

import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.ConstantUtils;

/* compiled from: FieldParser.java */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f11205a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object[][] f11206b = {new Object[]{"00", 18}, new Object[]{"01", 14}, new Object[]{"02", 14}, new Object[]{"10", f11205a, 20}, new Object[]{"11", 6}, new Object[]{"12", 6}, new Object[]{"13", 6}, new Object[]{ConstantUtils.DEFAULT_CHARACTER_LIMIT, 6}, new Object[]{"17", 6}, new Object[]{"20", 2}, new Object[]{"21", f11205a, 20}, new Object[]{"22", f11205a, 29}, new Object[]{ConstantUtils.CAR_TIMES_30, f11205a, 8}, new Object[]{"37", f11205a, 8}, new Object[]{"90", f11205a, 30}, new Object[]{"91", f11205a, 30}, new Object[]{"92", f11205a, 30}, new Object[]{"93", f11205a, 30}, new Object[]{"94", f11205a, 30}, new Object[]{"95", f11205a, 30}, new Object[]{"96", f11205a, 30}, new Object[]{"97", f11205a, 30}, new Object[]{"98", f11205a, 30}, new Object[]{"99", f11205a, 30}};

    /* renamed from: c  reason: collision with root package name */
    public static final Object[][] f11207c = {new Object[]{"240", f11205a, 30}, new Object[]{"241", f11205a, 30}, new Object[]{"242", f11205a, 6}, new Object[]{"250", f11205a, 30}, new Object[]{"251", f11205a, 30}, new Object[]{"253", f11205a, 17}, new Object[]{"254", f11205a, 20}, new Object[]{"400", f11205a, 30}, new Object[]{"401", f11205a, 30}, new Object[]{"402", 17}, new Object[]{"403", f11205a, 30}, new Object[]{"410", 13}, new Object[]{"411", 13}, new Object[]{"412", 13}, new Object[]{"413", 13}, new Object[]{"414", 13}, new Object[]{"420", f11205a, 20}, new Object[]{"421", f11205a, 15}, new Object[]{"422", 3}, new Object[]{"423", f11205a, 15}, new Object[]{"424", 3}, new Object[]{"425", 3}, new Object[]{"426", 3}};

    /* renamed from: d  reason: collision with root package name */
    public static final Object[][] f11208d = {new Object[]{"310", 6}, new Object[]{"311", 6}, new Object[]{"312", 6}, new Object[]{"313", 6}, new Object[]{"314", 6}, new Object[]{"315", 6}, new Object[]{"316", 6}, new Object[]{"320", 6}, new Object[]{"321", 6}, new Object[]{"322", 6}, new Object[]{"323", 6}, new Object[]{"324", 6}, new Object[]{"325", 6}, new Object[]{"326", 6}, new Object[]{"327", 6}, new Object[]{"328", 6}, new Object[]{"329", 6}, new Object[]{"330", 6}, new Object[]{"331", 6}, new Object[]{"332", 6}, new Object[]{"333", 6}, new Object[]{"334", 6}, new Object[]{"335", 6}, new Object[]{"336", 6}, new Object[]{"340", 6}, new Object[]{"341", 6}, new Object[]{"342", 6}, new Object[]{"343", 6}, new Object[]{"344", 6}, new Object[]{"345", 6}, new Object[]{"346", 6}, new Object[]{"347", 6}, new Object[]{"348", 6}, new Object[]{"349", 6}, new Object[]{"350", 6}, new Object[]{"351", 6}, new Object[]{"352", 6}, new Object[]{"353", 6}, new Object[]{"354", 6}, new Object[]{"355", 6}, new Object[]{"356", 6}, new Object[]{"357", 6}, new Object[]{"360", 6}, new Object[]{"361", 6}, new Object[]{"362", 6}, new Object[]{"363", 6}, new Object[]{"364", 6}, new Object[]{"365", 6}, new Object[]{"366", 6}, new Object[]{"367", 6}, new Object[]{"368", 6}, new Object[]{"369", 6}, new Object[]{"390", f11205a, 15}, new Object[]{"391", f11205a, 18}, new Object[]{"392", f11205a, 15}, new Object[]{"393", f11205a, 18}, new Object[]{"703", f11205a, 30}};

    /* renamed from: e  reason: collision with root package name */
    public static final Object[][] f11209e = {new Object[]{"7001", 13}, new Object[]{"7002", f11205a, 30}, new Object[]{"7003", 10}, new Object[]{"8001", 14}, new Object[]{"8002", f11205a, 20}, new Object[]{"8003", f11205a, 30}, new Object[]{"8004", f11205a, 30}, new Object[]{"8005", 6}, new Object[]{"8006", 18}, new Object[]{"8007", f11205a, 30}, new Object[]{"8008", f11205a, 12}, new Object[]{"8018", 18}, new Object[]{"8020", f11205a, 25}, new Object[]{"8100", 6}, new Object[]{"8101", 10}, new Object[]{"8102", 2}, new Object[]{"8110", f11205a, 70}, new Object[]{"8200", f11205a, 70}};

    public static String a(String str) throws NotFoundException {
        Object[][] objArr;
        Object[][] objArr2;
        Object[][] objArr3;
        Object[][] objArr4;
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() >= 2) {
            String substring = str.substring(0, 2);
            for (Object[] objArr5 : f11206b) {
                if (objArr5[0].equals(substring)) {
                    if (objArr5[1] == f11205a) {
                        return b(2, ((Integer) objArr5[2]).intValue(), str);
                    } else {
                        return a(2, ((Integer) objArr5[1]).intValue(), str);
                    }
                }
            }
            if (str.length() >= 3) {
                String substring2 = str.substring(0, 3);
                for (Object[] objArr6 : f11207c) {
                    if (objArr6[0].equals(substring2)) {
                        if (objArr6[1] == f11205a) {
                            return b(3, ((Integer) objArr6[2]).intValue(), str);
                        } else {
                            return a(3, ((Integer) objArr6[1]).intValue(), str);
                        }
                    }
                }
                for (Object[] objArr7 : f11208d) {
                    if (objArr7[0].equals(substring2)) {
                        if (objArr7[1] == f11205a) {
                            return b(4, ((Integer) objArr7[2]).intValue(), str);
                        } else {
                            return a(4, ((Integer) objArr7[1]).intValue(), str);
                        }
                    }
                }
                if (str.length() >= 4) {
                    String substring3 = str.substring(0, 4);
                    for (Object[] objArr8 : f11209e) {
                        if (objArr8[0].equals(substring3)) {
                            if (objArr8[1] == f11205a) {
                                return b(4, ((Integer) objArr8[2]).intValue(), str);
                            } else {
                                return a(4, ((Integer) objArr8[1]).intValue(), str);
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

    public static String b(int i2, int i3, String str) throws NotFoundException {
        String substring = str.substring(0, i2);
        int i4 = i3 + i2;
        if (str.length() < i4) {
            i4 = str.length();
        }
        String substring2 = str.substring(i2, i4);
        String str2 = "(" + substring + ')' + substring2;
        String a2 = a(str.substring(i4));
        if (a2 == null) {
            return str2;
        }
        return str2 + a2;
    }

    public static String a(int i2, int i3, String str) throws NotFoundException {
        if (str.length() >= i2) {
            String substring = str.substring(0, i2);
            int i4 = i3 + i2;
            if (str.length() >= i4) {
                String substring2 = str.substring(i2, i4);
                String str2 = "(" + substring + ')' + substring2;
                String a2 = a(str.substring(i4));
                if (a2 == null) {
                    return str2;
                }
                return str2 + a2;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
