package com.andrognito.patternlockview.utils;

import com.andrognito.patternlockview.PatternLockView;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class PatternLockUtils {
    private static final String MD5 = "MD5";
    private static final String SHA1 = "SHA-1";
    private static final String UTF8 = "UTF-8";

    private PatternLockUtils() {
        throw new AssertionError("You can not instantiate this class. Use its static utility methods instead");
    }

    public static String patternToString(PatternLockView patternLockView, List<PatternLockView.Dot> list) {
        if (list == null) {
            return "";
        }
        int size = list.size();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            PatternLockView.Dot dot = list.get(i);
            sb.append((dot.getRow() * patternLockView.getDotCount()) + dot.getColumn());
        }
        return sb.toString();
    }

    public static List<PatternLockView.Dot> stringToPattern(PatternLockView patternLockView, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < str.length(); i++) {
            int numericValue = Character.getNumericValue(str.charAt(i));
            arrayList.add(PatternLockView.Dot.m1765of(numericValue / patternLockView.getDotCount(), numericValue % patternLockView.getDotCount()));
        }
        return arrayList;
    }

    public static String patternToSha1(PatternLockView patternLockView, List<PatternLockView.Dot> list) {
        try {
            MessageDigest instance = MessageDigest.getInstance(SHA1);
            instance.update(patternToString(patternLockView, list).getBytes("UTF-8"));
            byte[] digest = instance.digest();
            BigInteger bigInteger = new BigInteger(1, digest);
            return String.format(null, "%0" + (digest.length * 2) + "x", bigInteger).toLowerCase();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String patternToMD5(PatternLockView patternLockView, List<PatternLockView.Dot> list) {
        try {
            MessageDigest instance = MessageDigest.getInstance(MD5);
            instance.update(patternToString(patternLockView, list).getBytes("UTF-8"));
            byte[] digest = instance.digest();
            BigInteger bigInteger = new BigInteger(1, digest);
            return String.format(null, "%0" + (digest.length * 2) + "x", bigInteger).toLowerCase();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static ArrayList<PatternLockView.Dot> generateRandomPattern(PatternLockView patternLockView, int i) throws IndexOutOfBoundsException {
        int i2 = i;
        if (patternLockView == null) {
            throw new IllegalArgumentException("PatternLockView can not be null.");
        } else if (i2 <= 0 || i2 > patternLockView.getDotCount()) {
            throw new IndexOutOfBoundsException("Size must be in range [1, " + patternLockView.getDotCount() + "]");
        } else {
            ArrayList<Integer> arrayList = new ArrayList();
            int randInt = RandomUtils.randInt(patternLockView.getDotCount());
            arrayList.add(Integer.valueOf(randInt));
            while (arrayList.size() < i2) {
                int dotCount = randInt / patternLockView.getDotCount();
                int dotCount2 = randInt % patternLockView.getDotCount();
                int max = Math.max(Math.max(dotCount, patternLockView.getDotCount() - dotCount), Math.max(dotCount2, patternLockView.getDotCount() - dotCount2));
                int i3 = 1;
                int i4 = 1;
                randInt = -1;
                while (i4 <= max) {
                    int i5 = dotCount - i4;
                    int i6 = dotCount2 - i4;
                    int i7 = dotCount + i4;
                    int i8 = dotCount2 + i4;
                    int[] randIntArray = RandomUtils.randIntArray(4);
                    int length = randIntArray.length;
                    int i9 = 0;
                    randInt = randInt;
                    int i10 = 0;
                    while (i10 < length) {
                        int i11 = randIntArray[i10];
                        if (i11 != 0) {
                            if (i11 != i3) {
                                if (i11 != 2) {
                                    if (i11 == 3 && i6 >= 0) {
                                        int[] randIntArray2 = RandomUtils.randIntArray(Math.max(i9, i5 + 1), Math.min(patternLockView.getDotCount(), i7));
                                        int length2 = randIntArray2.length;
                                        while (i9 < length2) {
                                            randInt = (randIntArray2[i9] * patternLockView.getDotCount()) + i6;
                                            if (!arrayList.contains(Integer.valueOf(randInt))) {
                                                break;
                                            }
                                            i9++;
                                            randInt = -1;
                                        }
                                    }
                                } else if (i7 < patternLockView.getDotCount()) {
                                    int[] randIntArray3 = RandomUtils.randIntArray(Math.max(0, i6), Math.min(patternLockView.getDotCount(), i8));
                                    int length3 = randIntArray3.length;
                                    int i12 = 0;
                                    while (i12 < length3) {
                                        randInt = (patternLockView.getDotCount() * i7) + randIntArray3[i12];
                                        if (!arrayList.contains(Integer.valueOf(randInt))) {
                                            break;
                                        }
                                        i12++;
                                        randInt = -1;
                                    }
                                }
                            } else if (i8 < patternLockView.getDotCount()) {
                                int[] randIntArray4 = RandomUtils.randIntArray(Math.max(0, i5 + 1), Math.min(patternLockView.getDotCount(), i7 + 1));
                                int length4 = randIntArray4.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= length4) {
                                        break;
                                    }
                                    int dotCount3 = (randIntArray4[i13] * patternLockView.getDotCount()) + i8;
                                    if (!arrayList.contains(Integer.valueOf(dotCount3))) {
                                        randInt = dotCount3;
                                        break;
                                    }
                                    i13++;
                                    randIntArray4 = randIntArray4;
                                    randInt = -1;
                                }
                            }
                        } else if (i5 >= 0) {
                            int[] randIntArray5 = RandomUtils.randIntArray(Math.max(0, i6), Math.min(patternLockView.getDotCount(), i8 + 1));
                            int length5 = randIntArray5.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length5) {
                                    break;
                                }
                                int dotCount4 = (patternLockView.getDotCount() * i5) + randIntArray5[i14];
                                if (!arrayList.contains(Integer.valueOf(dotCount4))) {
                                    randInt = dotCount4;
                                    break;
                                }
                                i14++;
                                randInt = -1;
                            }
                        }
                        if (randInt >= 0) {
                            break;
                        }
                        i10++;
                        i3 = 1;
                        i9 = 0;
                    }
                    if (randInt >= 0) {
                        break;
                    }
                    i4++;
                    i3 = 1;
                }
                arrayList.add(Integer.valueOf(randInt));
                i2 = i;
            }
            ArrayList<PatternLockView.Dot> arrayList2 = new ArrayList<>();
            for (Integer num : arrayList) {
                arrayList2.add(PatternLockView.Dot.m1766of(num.intValue()));
            }
            return arrayList2;
        }
    }
}
