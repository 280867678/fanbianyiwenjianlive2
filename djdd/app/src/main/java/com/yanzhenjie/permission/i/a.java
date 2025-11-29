package com.yanzhenjie.permission.i;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.VoicemailContract;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: AddVoicemailTest.java */
/* loaded from: classes.dex */
class a implements m {

    /* renamed from: a  reason: collision with root package name */
    private ContentResolver f6132a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context) {
        this.f6132a = context.getContentResolver();
    }

    /* renamed from: ًًٌٍٍَُِِِِِِّّٜٜٜٕٕٟٖٕٔٔٔٞٓٔٙٓٗٔٔٗٓٚ٘ٗٝ  reason: not valid java name and contains not printable characters */
    private static int m5422(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 647660861;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍََُِِّّْْْْْٕٖٟٟٜٖٜٜٜٜٖٝٞٞٓٗٚ٘ٗٓٓٔٞ  reason: not valid java name and contains not printable characters */
    private static String m5423(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 145));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49541));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43540));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        String intern = m5423("á쇠ꩦﾒø쇶ꩧﾖþ쇫").intern();
        try {
            Uri uri = VoicemailContract.Voicemails.CONTENT_URI;
            ContentValues contentValues = new ContentValues();
            contentValues.put(m5423("õ쇤ꩠﾚ").intern(), Long.valueOf(System.currentTimeMillis()));
            contentValues.put(m5423("ÿ쇰꩹ﾝô쇷").intern(), m5423(" ").intern());
            contentValues.put(m5423("õ쇰ꩦﾞå쇬ꩻﾑ").intern(), (Integer) 1);
            contentValues.put(m5423("â쇪ꩡﾍò쇠ꩋﾏð쇦\uaa7fﾞö쇠").intern(), intern);
            contentValues.put(m5423("â쇪ꩡﾍò쇠ꩋﾛð쇱ꩵ").intern(), intern);
            contentValues.put(m5423("ø쇶ꩋﾍô쇤ꩰ").intern(), (Integer) 0);
            return this.f6132a.delete(uri, m5423("Î쇬ꩰￂ®").intern(), new String[]{Long.toString(ContentUris.parseId(this.f6132a.insert(uri, contentValues)))}) > 0;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (!TextUtils.isEmpty(message)) {
                return !message.toLowerCase().contains(m5423("ð쇡ꩰﾠç쇪\uaa7dﾜô쇨ꩵﾖý").intern());
            }
            return false;
        }
    }
}
