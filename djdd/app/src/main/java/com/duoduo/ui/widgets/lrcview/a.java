package com.duoduo.ui.widgets.lrcview;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LrcEntry.java */
/* loaded from: classes.dex */
public class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private long f4701a;

    /* renamed from: b  reason: collision with root package name */
    private String f4702b;

    /* renamed from: c  reason: collision with root package name */
    private StaticLayout f4703c;

    /* renamed from: d  reason: collision with root package name */
    private float f4704d = Float.MIN_VALUE;

    private a(long j2, String str) {
        this.f4701a = j2;
        this.f4702b = str;
    }

    /* renamed from: ًََُُِِِِِّّْْْٖٕٟٟٜٜٖٖٜٚٛٝٗٙٔٓٚٞٗٛٝ٘ٚٙ٘  reason: not valid java name and contains not printable characters */
    private static String m3797(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13193));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30878));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57312));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌَُُّْْٜٟٕٟٖٞٝٗٓ٘ٗٝٞٞٔٞٞٚٙٛٔٓ٘٘٘ٞٝ  reason: not valid java name and contains not printable characters */
    private static int m3798(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2072438124);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(TextPaint textPaint, int i2) {
        this.f4703c = new StaticLayout(this.f4702b, textPaint, i2, Layout.Alignment.ALIGN_CENTER, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, false);
    }

    public float b() {
        return this.f4704d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StaticLayout c() {
        return this.f4703c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long d() {
        return this.f4701a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<a> b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(m3797("㏕磰").intern())) {
            List<a> a2 = a(str2);
            if (a2 != null && !a2.isEmpty()) {
                arrayList.addAll(a2);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        StaticLayout staticLayout = this.f4703c;
        if (staticLayout == null) {
            return 0;
        }
        return staticLayout.getHeight();
    }

    public void a(float f2) {
        this.f4704d = f2;
    }

    /* renamed from: a */
    public int compareTo(a aVar) {
        if (aVar == null) {
            return -1;
        }
        return (int) (this.f4701a - aVar.d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<a> a(File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), m3797("㏼磪\udf86ￒ㎱").intern()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                List<a> a2 = a(readLine);
                if (a2 != null && !a2.isEmpty()) {
                    arrayList.addAll(a2);
                }
            }
            bufferedReader.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static List<a> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = str.trim();
        Matcher matcher = Pattern.compile(m3797("㎡碶\udfbcﾤ㏕磺\udfbcﾛ㎳磂\udf84ﾣ㏭磂\udfceﾣ㏭磂\udf84ﾣ㏔碷\udfcbￖ㎡碰\udfcaￖ").intern()).matcher(trim);
        if (!matcher.matches()) {
            matcher = Pattern.compile(m3797("㎡碶\udfbcﾤ㏕磺\udfbcﾛ㎳磂\udf84ﾣ㏭磂\udfceﾣ㏭磂\udf84ﾣ㏭磂\udfbdￖ㎢碷\udfc8\uffd1㎣碷").intern()).matcher(trim);
            if (!matcher.matches()) {
                return null;
            }
        }
        String group = matcher.group(1);
        String group2 = matcher.group(3);
        ArrayList arrayList = new ArrayList();
        int i2 = 10;
        Matcher matcher2 = Pattern.compile(m3797("㏕磅\udfc8ﾣ㏭磂\udf84ￖ㎳碶\udfbcﾛ㏕磺\udfc9ﾣ㎧碶\udfbcﾛ㏕磺\udfc9ﾣ㏔").intern()).matcher(group);
        if (!matcher2.matches()) {
            matcher2 = Pattern.compile(m3797("㏕磅\udfc8ﾣ㏭磂\udf84ￖ㎳碶\udfbcﾛ㏕磺\udfc9ﾣ㎧碶\udfbcﾛ㏕磺\udfbcﾛ㎠磂\udfbd").intern()).matcher(group);
            i2 = 1;
        }
        while (matcher2.find()) {
            arrayList.add(new a((Long.parseLong(matcher2.group(1)) * t.T_MS_MINUTE) + (Long.parseLong(matcher2.group(2)) * 1000) + (Long.parseLong(matcher2.group(3)) * i2), group2));
        }
        return arrayList;
    }
}
