package com.yanzhenjie.permission.i;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.provider.CalendarContract;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.TimeZone;

/* compiled from: CalendarWriteTest.java */
/* loaded from: classes.dex */
class c implements m {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6134b = "PERMISSION";

    /* renamed from: c  reason: collision with root package name */
    private static final String f6135c = "permission@gmail.com";

    /* renamed from: a  reason: collision with root package name */
    private ContentResolver f6136a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        this.f6136a = context.getContentResolver();
    }

    /* renamed from: ًًٌٍُُُُِِّّْْٕٟٟٕٜٖٔٙٗٙٓ٘ٓٔٙٔٙٔٝٛٗٞ٘ٗ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m5426(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 595110682;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍََِْْٕٟٜٟٕٖٕٖٛٛٓٛٝ٘ٙٗٝٓٞٓٛٚٙ٘ٞ٘ٗٚٝٚٗ  reason: not valid java name and contains not printable characters */
    private static String m5427(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16307));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39517));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7899));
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
        String intern = m5427("㿿騒ẘﾾ㿿").intern();
        String intern2 = m5427("㿒騾Ẹﾐ㿆騳ắﾠ㿇騤ẫﾚ").intern();
        String intern3 = m5427("㿒騾Ẹﾐ㿆騳ắﾠ㿝騼Ặﾚ").intern();
        String intern4 = m5427("㿒騾Ẹﾐ㿆騳ắﾠ㿝騼Ặﾚ㾎驢").intern();
        String intern5 = m5427("㿃騸ẩﾒ㿚騮Ẩﾖ㿜騳ẛﾘ㿞騼Ẳﾓ㾝騾Ẵﾒ").intern();
        String intern6 = m5427("㿣騘ẉﾲ㿺騎Ẉﾶ㿼験").intern();
        try {
            TimeZone timeZone = TimeZone.getDefault();
            ContentValues contentValues = new ContentValues();
            contentValues.put(m5427("㿝騼Ặﾚ").intern(), intern6);
            contentValues.put(intern3, intern5);
            contentValues.put(intern2, intern);
            contentValues.put(m5427("㿐騼ặﾚ㿝騹Ẻﾍ㿬騹Ẳﾌ㿃騱Ẻﾆ㿽騼Ặﾚ").intern(), intern6);
            contentValues.put(m5427("㿅騴Ẩﾖ㿑騱Ế").intern(), (Integer) 1);
            contentValues.put(m5427("㿐騼ặﾚ㿝騹Ẻﾍ㿬騾Ẵﾓ㿜騯").intern(), (Integer) (-16776961));
            contentValues.put(m5427("㿐騼ặﾚ㿝騹Ẻﾍ㿬騼Ẹﾜ㿖騮Ẩﾠ㿟騸ậﾚ㿟").intern(), (Integer) 700);
            contentValues.put(m5427("㿀騤ẵﾜ㿬騸ậﾚ㿝騩Ẩ").intern(), (Integer) 1);
            contentValues.put(m5427("㿐騼ặﾚ㿝騹Ẻﾍ㿬騩Ẳﾒ㿖騧Ẵﾑ㿖").intern(), timeZone.getID());
            contentValues.put(m5427("㿜騪ẵﾚ㿁騜Ẹﾜ㿜騨ẵﾋ").intern(), intern6);
            contentValues.put(m5427("㿐騼ẵﾰ㿁騺Ẻﾑ㿚騧Ếﾍ㿡騸Ẩﾏ㿜騳ế").intern(), (Integer) 0);
            boolean z = ContentUris.parseId(this.f6136a.insert(CalendarContract.Calendars.CONTENT_URI.buildUpon().appendQueryParameter(m5427("㿐騼ặﾓ㿖騯Ẅﾖ㿀騂Ẩﾆ㿝騾Ẻﾛ㿒騭ắﾚ㿁").intern(), m5427("㿇騯Ắﾚ").intern()).appendQueryParameter(intern3, intern6).appendQueryParameter(intern2, intern).build(), contentValues)) > 0;
            this.f6136a.delete(CalendarContract.Calendars.CONTENT_URI.buildUpon().build(), intern4, new String[]{intern5});
            return z;
        } catch (Throwable th) {
            this.f6136a.delete(CalendarContract.Calendars.CONTENT_URI.buildUpon().build(), intern4, new String[]{intern5});
            throw th;
        }
    }
}
